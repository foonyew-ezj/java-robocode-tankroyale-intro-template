# 练习与参考 Bot

除了 Robocode 官方示例 Bot 之外，本模板另准备了几辆教学用 Bot。

## 运行 Bot

1. 确保本地服务器（Local Server）已经启动。

2. 右键点击 Bot 所在的文件夹，选择 **Open In > Open in Terminal**。

3. 在终端中运行以下命令。

   ```shell
   java -classpath ../lib/* JammedGunBot.java
   ```

   ```shell
   java -classpath ../lib/* BrokenWallBot.java
   ```

   ```shell
   java -classpath ../lib/* SampleBattleBot.java
   ```

## 故意写错的练习 Bot（供集体 Debug）

这些 Bot 都能正常编译、运行，但行为有**逻辑错误**。课堂上请集体阅读代码，找出问题并动手修复。

| Bot             | 症状                                   | 相关课次 |
| --------------- | -------------------------------------- | -------- |
| `JammedGunBot`  | 扫到敌人、炮塔也转过去了，却几乎不开火 | 第二课   |
| `BrokenWallBot` | 撞墙后卡在墙边反复摩擦，无法离开       | 第三课   |

> 每辆 Bot 的 `.java` 文件注释里只写了症状与排查方向，不直接给出答案。

## 参考 Bot

| Bot               | 用途                                                                    |
| ----------------- | ----------------------------------------------------------------------- |
| `SampleBattleBot` | 第四课的集大成参考：移动、瞄准、按距离开火、炮管热量与受击 / 撞墙反应。 |
