package BrokenWallBot;

import dev.robocode.tankroyale.botapi.*;
import dev.robocode.tankroyale.botapi.events.*;

// ------------------------------------------------------------------
// BrokenWallBot （故意写错的练习 Bot · 第三课集体 Debug 用）
// ------------------------------------------------------------------
// 症状：撞墙之后没有真正离开墙壁，坦克会卡在墙边反复摩擦。
// 提示：再看一次 onHitWall(...)，它真的让坦克"退开"墙了吗？
// （这是逻辑错误，不是编译错误：代码能跑，但行为不对。）
// ------------------------------------------------------------------
public class BrokenWallBot extends Bot {

    public static void main(String[] args) {
        new BrokenWallBot().start();
    }

    @Override
    public void run() {
        while (isRunning()) {
            forward(300);
            turnGunLeft(360);
        }
    }

    @Override
    public void onScannedBot(ScannedBotEvent e) {
        if (getGunHeat() == 0) {
            fire(2);
        }
    }

    // BUG: 撞墙后只转了很小的角度，也没有后退，
    // 所以坦克会继续朝墙的方向前进，一直卡在墙边。
    @Override
    public void onHitWall(HitWallEvent e) {
        turnLeft(10);
    }
}
