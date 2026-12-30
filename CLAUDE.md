# MathQuestion

## 产品概述

中小学数学口算题出题系统（苏教版 1-9 年级）：基于 Java 17 + JavaFX 的桌面出题工具，一键生成规范排版的 Word 口算试卷（`口算题.docx`），覆盖小学 1-6 年级及初中 7-9 年级全 18 个学期、133 种题型。

## 技术栈

- Java 17 + JavaFX 17 (OpenJFX 17.0.2，纯代码构建 UI，无 FXML)
- Apache Maven 3.8+（maven-shade-plugin 打 fat JAR，主类 `com.mathquestion.Launcher`）
- JUnit 5（单元测试）

## 构建与运行

```bash
mvn test
mvn clean package -DskipTests
java -jar target/math-question-1.0.0.jar
```

## 项目结构

- `src/main/java/com/mathquestion/model/` — 数据模型：Grade（18 学期）、QuestionType（133 题型）、Question、Explanation（详解）
- `src/main/java/com/mathquestion/generator/` — 出题与导出：QuestionGenerator、Exporter、DocxGenerator
- `src/main/java/com/mathquestion/ui/` — JavaFX 界面：MainView、App（Launcher 为启动引导类）
- `src/main/resources/` — css/style.css、icons/app.png、icons/app.ico
- `sdlc/specs/` — SDLC 产品规格（由 `/sdlc:adopt` 逆向提取）

## SDLC

本项目的 SDLC 规格基线已由 `/sdlc:adopt` 完成并冻结（bootstrap_status: completed，2026-12-15）。

- 规格入口：`sdlc/specs/_index.md`（Feature 地图 + 全局产物导航）
- 回归基线：`mvn test`（JUnit 5 用例全绿；界面用例会操作真实窗口和鼠标，桌面须已连接；导出版面用例需要本机装有 WPS）
- 后续：`/sdlc:backlog` 录入需求 → `/sdlc:define` 开始增量交付
