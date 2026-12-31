// 把 surefire 报告里「一个用例名合写多个 TC 编号」的结果逐条展开，供对账脚本按编号核对。
// 例：「TC-API-FUNCTIONAL-001 003 BOUNDARY-002 标题/功能/分片」展开成 3 条，通过、失败、跳过原样照搬，不改结果。
// 名字里没有 TC 编号的用例不输出（原始报告另行归档）。
// 用法（仓库根目录）：node tests/reports/split-tc-cases.js <输出目录> <报告.xml> [<报告.xml> ...]
const fs = require('fs');
const path = require('path');

const FULL_ID = /^TC-(API|UI)-([A-Z]+)-(\d+[a-z]?)$/;
const KIND_ID = /^([A-Z]+)-(\d+[a-z]?)$/;
const NUM_ID = /^\d{3}[a-z]?$/;

/** 把一段用例名拆成 [编号列表, 标题]；开头不是完整编号时返回空列表。 */
function parseSegment(segment) {
  const words = segment.trim().split(/\s+/);
  const ids = [];
  let layer = null;
  let kind = null;
  let i = 0;
  for (; i < words.length; i++) {
    let m = words[i].match(FULL_ID);
    if (m) {
      layer = m[1];
      kind = m[2];
      ids.push(words[i]);
      continue;
    }
    if (!layer) break;
    m = words[i].match(KIND_ID);
    if (m) {
      kind = m[1];
      ids.push('TC-' + layer + '-' + kind + '-' + m[2]);
    } else if (NUM_ID.test(words[i])) {
      ids.push('TC-' + layer + '-' + kind + '-' + words[i]);
    } else {
      break;
    }
  }
  return { ids, title: words.slice(i).join(' ') };
}

function attr(attrs, name) {
  const m = attrs.match(new RegExp('\\b' + name + '="([^"]*)"'));
  return m ? m[1] : '';
}

/** 展开一份报告，返回新的 xml；没有带编号的用例时返回 null。 */
function splitReport(xml) {
  const out = [];
  const count = { tests: 0, failures: 0, errors: 0, skipped: 0 };
  for (const m of xml.matchAll(/<testcase\b((?:"[^"]*"|[^">])*?)(?:\/>|>([\s\S]*?)<\/testcase>)/g)) {
    const body = m[2] || '';
    const result = (body.match(/<(failure|error|skipped)\b/) || [])[1];
    for (const segment of attr(m[1], 'name').split('；')) {
      const { ids, title } = parseSegment(segment);
      for (const id of ids) {
        count.tests++;
        if (result === 'failure') count.failures++;
        if (result === 'error') count.errors++;
        if (result === 'skipped') count.skipped++;
        out.push('  <testcase name="' + id + ' ' + title + '" classname="' + attr(m[1], 'classname') +
          '" time="' + attr(m[1], 'time') + '">' + (result ? '<' + result + '/>' : '') + '</testcase>');
      }
    }
  }
  if (!out.length) return null;
  const suite = attr((xml.match(/<testsuite\b((?:"[^"]*"|[^">])*)>/) || [])[1] || '', 'name');
  return '<?xml version="1.0" encoding="UTF-8"?>\n<testsuite name="' + suite + '" tests="' + count.tests +
    '" failures="' + count.failures + '" errors="' + count.errors + '" skipped="' + count.skipped + '">\n' +
    out.join('\n') + '\n</testsuite>\n';
}

function main() {
  const [outDir, ...files] = process.argv.slice(2);
  if (!outDir || !files.length) {
    console.error('用法: node tests/reports/split-tc-cases.js <输出目录> <报告.xml> [...]');
    return 1;
  }
  let failed = 0;
  for (const file of files) {
    try {
      const xml = splitReport(fs.readFileSync(file, 'utf8'));
      if (!xml) {
        console.log('没有带编号的用例，略过: ' + file);
        continue;
      }
      fs.mkdirSync(outDir, { recursive: true });
      const target = path.join(outDir, path.basename(file).replace(/^TEST-/, 'TEST-split-'));
      fs.writeFileSync(target, xml, 'utf8');
      console.log('已展开: ' + target);
    } catch (e) {
      console.error('展开失败: ' + file, e);
      failed++;
    }
  }
  return failed ? 1 : 0;
}

if (require.main === module) process.exitCode = main();
module.exports = { splitReport, parseSegment };
