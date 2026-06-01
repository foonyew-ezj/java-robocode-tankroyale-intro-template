# 趣味 Java 编程启蒙班仓库模板

本仓库是「趣味 Java 编程启蒙班」的学生代码模板，包含 Robocode Tank Royale 的官方示例 Bot
与课程专用的练习 / 参考 Bot。在 GitHub 点 “Use this template” 从本模板创建属于你自己的仓库后，即可 clone
到本机开始编写你的坦克。

## 环境要求

- JDK（Java Development Kit）25 或以上，建议使用 [Eclipse Temurin](https://adoptium.net/temurin/releases/)。
- [IntelliJ IDEA](https://www.jetbrains.com/idea/)：编辑、运行与调试 Java 代码。

## 目录结构

- `bots/` — 所有 Bot，每辆一个子目录（`<名称>/<名称>.java` + `<名称>.json`）。
  - `MyFirstBot/` — 你的起点，从这里开始修改。
  - 官方示例：`Walls`、`Fire`、`TrackFire`、`Corners`、`SpinBot` 等。
  - 课程练习与参考 Bot：见 [`bots/debug-exercises.md`](bots/debug-exercises.md)。

## 参考资料

1. [Robocode Tank Royale Docs](https://robocode.dev/)
2. [The Book of Robocode](https://book.robocode.dev/)
3. [Robocode Tank Royale Bot API](https://robocode.dev/api/java/index.html)
