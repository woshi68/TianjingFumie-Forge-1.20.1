package com.Woshi68.TianjingFumie.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;

import java.util.UUID;

public final class BossMinionHelper {
    private static final String BOSS_OWNER_TAG = "TianjingBossOwner";

    private BossMinionHelper() {
    }

    public static void bindToBoss(Mob minion, Mob boss) {
        minion.getPersistentData().putUUID(BOSS_OWNER_TAG, boss.getUUID());
    }

    public static boolean hasBossOwner(Mob minion) {
        return minion.getPersistentData().hasUUID(BOSS_OWNER_TAG);
    }

    public static Mob getBossOwner(Mob minion) {
        if (!(minion.level() instanceof ServerLevel serverLevel)) {
            return null;
        }

        CompoundTag data = minion.getPersistentData();
        if (!data.hasUUID(BOSS_OWNER_TAG)) {
            return null;
        }

        UUID ownerId = data.getUUID(BOSS_OWNER_TAG);
        Entity entity = serverLevel.getEntity(ownerId);
        if (entity instanceof Mob boss) {
            if (!boss.isAlive()) {
                data.remove(BOSS_OWNER_TAG);
                return null;
            }
            return boss;
        }
        return null;
    }
}
