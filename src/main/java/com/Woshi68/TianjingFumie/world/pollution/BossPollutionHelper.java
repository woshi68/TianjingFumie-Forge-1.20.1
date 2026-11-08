package com.Woshi68.TianjingFumie.world.pollution;

import net.minecraft.world.entity.Mob;

public final class BossPollutionHelper {
    private BossPollutionHelper() {
    }

    public static void tickOutOfCombat(Mob boss, int pollutionPerSecond) {
        if (boss.level().isClientSide || boss.tickCount % 20 != 0 || boss.getTarget() != null) {
            return;
        }

        WorldPollutionData data = WorldPollutionData.get(boss.level());
        if (data != null) {
            data.addPollution(pollutionPerSecond);
        }
    }
}
