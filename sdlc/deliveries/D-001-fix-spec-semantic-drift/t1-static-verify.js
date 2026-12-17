// D-001-fix-spec-semantic-drift T1 静态一致性核验脚本（归档副本，G4 dc F-001 修复）
// 用法：在工作区根目录运行 `node sdlc/deliveries/D-001-fix-spec-semantic-drift/t1-static-verify.js`
// 断言：1) src/src-test 相对基准 7b0fe6b 零改动；2) specs 改动文件 27 个；
//      3) 逐学期枚举计数与 concepts/question-type.md / contracts.md 分布一致且合计 133；
//      4) 全树旧计数残留检查（130 / 一百三十 非三）；5) 逐文件 OS 默认目录 / macOS 打开 / 打包断言；
//      6) 计数类文档逐文件含 133 或一百三十三 + 三 Feature behaviors 索引总计与场景实计一致。
const fs = require('fs');
const { execFileSync } = require('child_process');

const BASE = '7b0fe6b';
const git = (a) => execFileSync('git', a, { encoding: 'utf8' }).trim();
const out = { checks: {}, fail: [] };
function check(name, cond, detail) {
  out.checks[name] = !!cond;
  if (!cond) out.fail.push(name + (detail ? ': ' + detail : ''));
}
function read(p) { return fs.readFileSync(p, 'utf8'); }
function mustContain(name, file, tokens) {
  const txt = read(file);
  const miss = tokens.filter(t => !txt.includes(t));
  check(name + ' [' + file + ']', miss.length === 0, '缺: ' + miss.join(' | '));
}
function walk(d, acc = []) {
  for (const e of fs.readdirSync(d, { withFileTypes: true })) {
    const p = d + '/' + e.name;
    if (e.isDirectory()) walk(p, acc);
    else if (/\.(md|gherkin)$/.test(e.name)) acc.push(p);
  }
  return acc;
}

// 1) 产品源码零改动
check('1-src-unchanged', git(['diff', '--name-only', BASE + '..HEAD', '--', 'src', 'src/test']) === '', 'src/src-test 有改动');

// 2) specs 改动文件数 = 27
const changed = git(['diff', '--name-only', BASE + '..HEAD', '--', 'sdlc/specs']).split(/\r?\n/).filter(Boolean);
check('2-specs-count-27', changed.length === 27, '实际 ' + changed.length);

// 3) 逐学期枚举计数 vs 两处规格分布，合计 133
const qt = read('src/main/java/com/mathquestion/model/QuestionType.java');
const counts = {};
for (const m of qt.matchAll(/G(\d+)T(\d)_\d+\(Grade\.GRADE(\d+)_TERM(\d)/g)) {
  const k = 'G' + m[3] + 'T' + m[4];
  counts[k] = (counts[k] || 0) + 1;
}
const cn = ['一', '二', '三', '四', '五', '六', '七', '八', '九'];
const map = {};
for (let y = 1; y <= 9; y++) for (let t = 1; t <= 2; t++) map[cn[y - 1] + '年级' + (t === 1 ? '上' : '下') + '册'] = 'G' + y + 'T' + t;
const distLine = read('sdlc/specs/concepts/question-type.md').split(/\r?\n/).find(l => l.startsWith('各学期题型数量：')) || '';
const specDist = {};
for (const m of distLine.matchAll(/([一二三四五六七八九]年级[上下]册)\s*(\d+)/g)) specDist[map[m[1]]] = Number(m[2]);
const distOk = Object.keys(map).every(k => counts[k] === specDist[k]) && Object.values(counts).reduce((a, b) => a + b, 0) === 133;
check('3-grade-distribution-133', distOk, '枚举合计 ' + Object.values(counts).reduce((a, b) => a + b, 0));
const qc = read('sdlc/specs/features/question-generation/contracts.md');
const sumLine = qc.split(/\r?\n/).find(l => l.includes('133 题型 =')) || '';
const nums = (sumLine.match(/\d+/g) || []).map(Number);
const sumOk = nums.length === 19 && nums[0] === 133 && nums.slice(1).reduce((a, b) => a + b, 0) === 133;
check('3b-contracts-sum-line', sumOk, sumLine);

// 4) 旧计数残留检查（只允许行号片段 1300-1520 中的 130）
const files = walk('sdlc/specs');
const hits130 = [];
const hitsCn = [];
for (const f of files) {
  read(f).split(/\r?\n/).forEach((l, i) => {
    if (l.includes('130') && !(f.endsWith('question-generation/_index.md') && l.includes('1300-1520'))) hits130.push(f + ':' + (i + 1));
    if (/一百三十(?!三)/.test(l)) hitsCn.push(f + ':' + (i + 1));
  });
}
check('4-no-old-count-130', hits130.length === 0, hits130.join(','));
check('4-no-old-count-cn', hitsCn.length === 0, hitsCn.join(','));

// 5) 逐文件 OS 默认目录断言 + 全树承载文件白名单闭合
const OS_FILES = {
  'sdlc/specs/architecture/_index.md': ['按 OS 解析：Windows `C:\\口算题`，其他 `${user.home}/口算题`'],
  'sdlc/specs/architecture/system.md': ['按 OS 解析：Windows `C:\\口算题`，其他 `${user.home}/口算题`'],
  'sdlc/specs/concepts/paper.md': ['默认按 OS 解析：Windows `C:\\口算题`，其他 `${user.home}/口算题`'],
  'sdlc/specs/features/desktop-ui/_index.md': ['导出目录默认按 OS 解析（Windows `C:\\口算题`，其他 `${user.home}/口算题`）'],
  'sdlc/specs/features/desktop-ui/behaviors/output-directory-preference.gherkin': ['Windows 为 C:\\口算题，其他系统为用户主目录下的口算题目录'],
  'sdlc/specs/features/desktop-ui/contracts.md': ['默认按 OS 解析：Windows `C:\\口算题`，其他 `${user.home}/口算题`'],
  'sdlc/specs/features/desktop-ui/storylines/desktop-paper-flow.md': ['默认按 OS 解析（Windows `C:\\口算题`，其他 `${user.home}/口算题`）'],
  'sdlc/specs/features/paper-export/_index.md': ['默认目录按 OS 解析：Windows `C:\\口算题`，其他 `${user.home}/口算题`'],
  'sdlc/specs/features/paper-export/behaviors/export-paper-docx.gherkin': ['Scenario: BH-06 Windows 系统默认导出目录为 C:\\口算题', 'Scenario: SC-22 非 Windows 系统默认导出目录为用户主目录下的口算题目录'],
  'sdlc/specs/features/paper-export/contracts.md': ['按 `os.name` 解析：Windows → `C:\\口算题`；其他系统 → `${user.home}/口算题`'],
  'sdlc/specs/nfr-baseline.md': ['默认按 OS 解析：Windows `C:\\口算题`，其他 `${user.home}/口算题`']
};
for (const [f, toks] of Object.entries(OS_FILES)) mustContain('5-os-default', f, toks);
const osCarriers = files.filter(f => read(f).includes('C:\\口算题')).map(f => f.replace(/\\/g, '/'));
const outOfList = osCarriers.filter(f => !OS_FILES[f]);
check('5b-os-carrier-closed', outOfList.length === 0, '白名单外承载 C:\\口算题: ' + outOfList.join(','));

// 5c) 逐文件 macOS 打开分支 / 异常提示断言
const MACOS_FILES = {
  'sdlc/specs/architecture/system.md': ['macOS 走 `ProcessBuilder("open", path)`', '非 macOS 走 `java.awt.Desktop.open`', '打开失败: {原因}'],
  'sdlc/specs/features/desktop-ui/behaviors/generate-result-page.gherkin': ['Scenario: SC-48 macOS 下点击在 Word 中打开试卷', 'Given 当前系统为 macOS', 'Then 通过 open 命令调用系统默认程序打开口算题文档', 'Scenario: SC-49 打开文件过程抛出异常时提示打开失败'],
  'sdlc/specs/features/desktop-ui/contracts.md': ['仅非 macOS 且不支持 Desktop 时', '打开失败: {原因}', 'ProcessBuilder.start()'],
  'sdlc/specs/features/desktop-ui/ui/views/pc-result.md': ['macOS 用 `ProcessBuilder("open", file 绝对路径)`', '打开失败: {原因}'],
  'sdlc/specs/features/desktop-ui/storylines/desktop-paper-flow.md': ['desktop-ui/generate-result-page#SC-48', 'desktop-ui/generate-result-page#SC-49'],
  'sdlc/specs/features/desktop-ui/_index.md': ['SC-48', 'SC-49']
};
for (const [f, toks] of Object.entries(MACOS_FILES)) mustContain('5c-macos-open', f, toks);

// 5d) 打包说明断言
mustContain('5d-packaging', 'sdlc/specs/architecture/system.md', ['macOS 打包脚本 `package-mac.sh`', 'app.icns', 'jpackage']);

// 6) 计数类文档逐文件含 133 / 一百三十三 + 三 Feature 场景总数
const COUNT_FILES = [
  'sdlc/specs/_index.md', 'sdlc/specs/architecture/_index.md', 'sdlc/specs/architecture/system.md',
  'sdlc/specs/brief.md', 'sdlc/specs/concepts/_index.md',
  'sdlc/specs/concepts/question-type.md',
  'sdlc/specs/features/desktop-ui/storylines/desktop-paper-flow.md',
  'sdlc/specs/features/question-generation/_index.md', 'sdlc/specs/features/question-generation/algorithms.md',
  'sdlc/specs/features/question-generation/behaviors/_index.md',
  'sdlc/specs/features/question-generation/behaviors/generate-question-by-type.gherkin',
  'sdlc/specs/features/question-generation/behaviors/grade-term-catalog.gherkin',
  'sdlc/specs/features/question-generation/contracts.md', 'sdlc/specs/storylines/paper-generation-flow.md'
];
for (const f of COUNT_FILES) {
  const t = read(f);
  check('6-new-count [' + f + ']', t.includes('133') || t.includes('一百三十三'), '既无 133 也无 一百三十三');
}
mustContain('6b-index-totals', 'sdlc/specs/features/question-generation/behaviors/_index.md', ['**总计**: 8 Rules, 62 Scenarios']);
mustContain('6b-index-totals', 'sdlc/specs/features/paper-export/behaviors/_index.md', ['**总计**: 3 Rules, 22 Scenarios']);
mustContain('6b-index-totals', 'sdlc/specs/features/desktop-ui/behaviors/_index.md', ['**总计**: 7 Rules, 49 Scenarios']);
const cnt = d => fs.readdirSync(d).filter(x => x.endsWith('.gherkin')).reduce((n, f) => n + (read(d + '/' + f).match(/^\s*Scenario:/gm) || []).length, 0);
const totals = {
  questionGeneration: cnt('sdlc/specs/features/question-generation/behaviors'),
  paperExport: cnt('sdlc/specs/features/paper-export/behaviors'),
  desktopUi: cnt('sdlc/specs/features/desktop-ui/behaviors')
};
check('6c-scenario-totals', totals.questionGeneration === 62 && totals.paperExport === 22 && totals.desktopUi === 49, JSON.stringify(totals));
out.totals = totals;

out.pass = out.fail.length === 0;
out.failed = out.fail.length;
console.log(JSON.stringify(out));
console.log('T1 PASS=' + out.pass);
process.exit(out.pass ? 0 : 1);
