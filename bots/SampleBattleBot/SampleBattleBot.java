package SampleBattleBot;

import dev.robocode.tankroyale.botapi.*;
import dev.robocode.tankroyale.botapi.events.*;

// ------------------------------------------------------------------
// SampleBattleBot （第四课"集大成"参考 Bot）
// ------------------------------------------------------------------
// 把移动、扫描瞄准、按距离开火、炮管热量判断，以及受击与撞墙反应，
// 整合成一辆完整、可解释的坦克。
// 这不是唯一答案，而是一个可读、可继续改进的起点。
// ------------------------------------------------------------------
public class SampleBattleBot extends Bot {

    public static void main(String[] args) {
        new SampleBattleBot().start();
    }

    // 主循环：随机转向 + 前进，同时不断转炮塔扫描
    @Override
    public void run() {
        while (isRunning()) {
            if (Math.random() < 0.5) {
                turnLeft(30);
            } else {
                turnRight(30);
            }
            forward(120);
            turnGunLeft(360);
        }
    }

    // 扫描到敌人：瞄准 → 按距离与能量定火力 → 炮管冷却好了才开火
    @Override
    public void onScannedBot(ScannedBotEvent e) {
        turnGunLeft(gunBearingTo(e.getX(), e.getY()));

        double distance = distanceTo(e.getX(), e.getY());
        double firepower = getEnergy() < 20 ? 1 : (distance < 250 ? 3 : 1);
        if (getGunHeat() == 0) {
            fire(firepower);
        }
    }

    // 被子弹击中：转到与子弹垂直的方向，向侧面闪避
    @Override
    public void onHitByBullet(HitByBulletEvent e) {
        double bearing = calcBearing(e.getBullet().getDirection());
        turnRight(90 - bearing);
        forward(100);
    }

    // 撞墙：先后退再转向，避免卡在墙边
    @Override
    public void onHitWall(HitWallEvent e) {
        back(80);
        turnRight(90);
    }
}
