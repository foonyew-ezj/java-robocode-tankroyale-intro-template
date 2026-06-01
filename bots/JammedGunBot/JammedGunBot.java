package JammedGunBot;

import dev.robocode.tankroyale.botapi.*;
import dev.robocode.tankroyale.botapi.events.*;

// ------------------------------------------------------------------
// JammedGunBot （故意写错的练习 Bot · 第二课坦克诊疗室用）
// ------------------------------------------------------------------
// 症状：明明扫到了敌人，炮塔也转过去了，却几乎从不开火。
// 提示：再读一次"炮管热量 (Gun Heat)"那一页，下面这个 if 条件对吗？
// （这是逻辑错误，不是编译错误：代码能跑，但打不出子弹。）
// ------------------------------------------------------------------
public class JammedGunBot extends Bot {

    public static void main(String[] args) {
        new JammedGunBot().start();
    }

    @Override
    public void run() {
        while (isRunning()) {
            forward(100);
            turnGunLeft(360);
            back(100);
            turnGunLeft(360);
        }
    }

    @Override
    public void onScannedBot(ScannedBotEvent e) {
        turnGunLeft(gunBearingTo(e.getX(), e.getY()));

        // BUG: 条件写反了。只有炮管"还烫"(热量 > 0) 时才尝试开火，
        // 而热量 > 0 时根本无法发射，于是子弹永远打不出去。
        if (getGunHeat() > 0) {
            fire(2);
        }
    }
}
