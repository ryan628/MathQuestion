// desktop-ui 的 UI 层验收包装：真实调用 mvn 跑 TestFX 界面测试类（需要交互式桌面）。
// 本项目是 JavaFX 桌面应用，没有浏览器，UI 层 = TestFX 驱动真实窗口；此文件把 TC 编号与 Java 测试类对应并可重复执行。
// 用法：node tests/browser/desktop-ui/desktop-ui-mvn.js
const { spawnSync } = require('child_process');
const cases = [
  // TC-UI-FUNCTIONAL-001
  ['TC-UI-FUNCTIONAL-001', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-FUNCTIONAL-002
  ['TC-UI-FUNCTIONAL-002', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-FUNCTIONAL-003
  ['TC-UI-FUNCTIONAL-003', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-FUNCTIONAL-004
  ['TC-UI-FUNCTIONAL-004', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-FUNCTIONAL-005
  ['TC-UI-FUNCTIONAL-005', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-FUNCTIONAL-006
  ['TC-UI-FUNCTIONAL-006', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-FUNCTIONAL-007
  ['TC-UI-FUNCTIONAL-007', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-FUNCTIONAL-008
  ['TC-UI-FUNCTIONAL-008', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-FUNCTIONAL-009
  ['TC-UI-FUNCTIONAL-009', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-FUNCTIONAL-010
  ['TC-UI-FUNCTIONAL-010', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-FUNCTIONAL-011
  ['TC-UI-FUNCTIONAL-011', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-FUNCTIONAL-012
  ['TC-UI-FUNCTIONAL-012', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-BOUNDARY-001
  ['TC-UI-BOUNDARY-001', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-IDEMPOTENT-001
  ['TC-UI-IDEMPOTENT-001', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
  // TC-UI-EXCEPTION-001
  ['TC-UI-EXCEPTION-001', 'com.mathquestion.ui.MainViewMixedModeUiTest'],
];
const classes = [...new Set(cases.map(c => c[1]))];
let failed = 0;
for (const cls of classes) {
  try {
    const r = spawnSync('mvn', ['-o', 'test', '-Dtest=' + cls], { stdio: 'inherit', shell: true });
    console.log('[' + cls + '] 退出码=' + r.status);
    if (r.status !== 0) failed++;
  } catch (e) {
    console.error('调用 mvn 失败:', e);
    failed++;
  }
}
console.log('覆盖 TC ' + cases.length + ' 条，失败类数=' + failed);
process.exit(failed === 0 ? 0 : 1);
