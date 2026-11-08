package com.Woshi68.TianjingFumie.entity.goal;

import com.Woshi68.TianjingFumie.entity.BossMinionHelper;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class BossLeashGoal extends Goal {
    private static final double MAX_DISTANCE_SQR = 144.0D;
    private static final double RETURN_DISTANCE_SQR = 64.0D;
    private final Mob minion;

    public BossLeashGoal(Mob minion) {
        this.minion = minion;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (!BossMinionHelper.hasBossOwner(this.minion)) {
            return false;
        }
        Mob boss = BossMinionHelper.getBossOwner(this.minion);
        return boss == null || this.minion.distanceToSqr(boss) > MAX_DISTANCE_SQR;
    }

    @Override
    public boolean canContinueToUse() {
        if (!BossMinionHelper.hasBossOwner(this.minion)) {
            return false;
        }
        Mob boss = BossMinionHelper.getBossOwner(this.minion);
        return boss == null || this.minion.distanceToSqr(boss) > RETURN_DISTANCE_SQR;
    }

    @Override
    public void start() {
        this.minion.setTarget(null);
        this.minion.getNavigation().stop();
    }

    @Override
    public void tick() {
        this.minion.setTarget(null);
        Mob boss = BossMinionHelper.getBossOwner(this.minion);
        if (boss == null) {
            this.minion.getNavigation().stop();
            return;
        }
        this.minion.getNavigation().moveTo(boss, 1.1D);
    }

    @Override
    public void stop() {
        this.minion.getNavigation().stop();
    }
}
