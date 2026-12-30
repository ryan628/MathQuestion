// desktop-ui/choose-answer-explanation 的 UI 层验收包装：真实调用 mvn 跑 TestFX 界面测试（需要交互式桌面）。
// 本项目是 JavaFX 桌面应用，没有浏览器，UI 层 = TestFX 驱动真实窗口；此文件把 TC 编号与 Java 测试方法对应并可重复执行。
// 用法（仓库根目录）：node tests/browser/desktop-ui/choose-answer-explanation-mvn.js
const { spawnSync } = require('child_process');
const ui = 'com.mathquestion.ui.MainViewExplanationUiTest';
const cases = [
  ['TC-UI-FUNCTIONAL-001', ui + '#explanationCheckboxFollowsRules'],
  ['TC-UI-FUNCTIONAL-002', ui + '#explanationCheckboxFollowsRules'],
  ['TC-UI-FUNCTIONAL-003', ui + '#mixedGradeExplanation'],
  ['TC-UI-FUNCTIONAL-004', ui + '#uncheckingAnswerClearsExplanation'],
  ['TC-UI-FUNCTIONAL-005', ui + '#recheckingAnswerKeepsExplanationOff'],
  ['TC-UI-FUNCTIONAL-006', ui + '#choiceIsRemembered'],
  ['TC-UI-FUNCTIONAL-007', ui + '#choiceIsRemembered'],
  ['TC-UI-FUNCTIONAL-008', ui + '#choiceIsNotSaved'],
  ['TC-UI-FUNCTIONAL-009', ui + '#grade4IgnoresAndGrade5Restores'],
  ['TC-UI-FUNCTIONAL-010', ui + '#grade4IgnoresAndGrade5Restores'],
  ['TC-UI-FUNCTIONAL-011', ui + '#previewHasNoNumberOrExplanation'],
  ['TC-UI-FUNCTIONAL-012', ui + '#regenerateKeepsExplanation'],
  ['TC-UI-FUNCTIONAL-013', ui + '#withoutExplanation'],
  ['TC-UI-BOUNDARY-001', ui + '#disabledExplanationIgnoresClicks'],
  ['TC-UI-BOUNDARY-002', ui + '#grade4NeverSupports'],
  ['TC-UI-BOUNDARY-003', ui + '#everyGradeMixed'],
  ['TC-UI-BOUNDARY-004', ui + '#uncheckingAnswerInGrade4Clears'],
  ['TC-UI-IDEMPOTENT-001', ui + '#recheckingAnswerKeepsExplanationOff'],
  ['TC-UI-EXCEPTION-001', ui + '#wrongCountKeepsChoices'],
];
const methods = [...new Set(cases.map(c => c[1]))];
let failed = 0;
for (const method of methods) {
  try {
    const r = spawnSync('mvn', ['-o', 'test', '-Dtest=' + method], { stdio: 'inherit', shell: true });
    console.log('[' + method + '] 退出码=' + r.status);
    if (r.status !== 0) failed++;
  } catch (e) {
    console.error('调用 mvn 失败:', e);
    failed++;
  }
}
console.log('覆盖 TC ' + new Set(cases.map(c => c[0])).size + ' 条，失败方法数=' + failed);
process.exit(failed === 0 ? 0 : 1);
