package com.Woshi68.TianjingFumie.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

import java.util.List;

public final class BossSummonHelper {
    private static final double PLAYER_RANGE = 32.0D;
    private static final double SUMMON_RANGE = 40.0D;
    private static final String FACTION_TAG = "tianjing_corrupt";
    private static final String BOSS_TAG = "tianjing_boss";
    private static final String ELITE_TAG = "tianjing_elite";

    private BossSummonHelper() {
    }

    public static int getNearbyPlayerCount(Mob boss) {
        return boss.level().getEntitiesOfClass(Player.class,
                boss.getBoundingBox().inflate(PLAYER_RANGE),
                player -> player.isAlive() && !player.isSpectator()).size();
    }

    public static int getMinionBatchSize(Mob boss, int requested) {
        int players = getNearbyPlayerCount(boss);
        if (players == 0) {
            return 0;
        }

        int cap = Math.min(8, players * 2 + 2);
        int current = countNearbyAdds(boss);
        return Math.max(0, Math.min(Math.min(requested, players + 1), cap - current));
    }

    public static boolean canSummonElite(Mob boss) {
        int players = getNearbyPlayerCount(boss);
        if (players == 0) {
            return false;
        }

        int eliteCap = players >= 3 ? 2 : 1;
        int addCap = Math.min(8, players * 2 + 2);
        return countNearbyTagged(boss, ELITE_TAG) < eliteCap
                && countNearbyAdds(boss) < addCap;
    }

    public static void playSummonEffect(ServerLevel level, Mob summoned) {
        double x = summoned.getX();
        double y = summoned.getY() + summoned.getBbHeight() * 0.5D;
        double z = summoned.getZ();
        level.sendParticles(ParticleTypes.PORTAL, x, y, z, 24, 0.45D, 0.65D, 0.45D, 0.35D);
        level.sendParticles(ParticleTypes.SOUL, x, y, z, 10, 0.35D, 0.55D, 0.35D, 0.04D);
    }

    private static int countNearbyTagged(Mob boss, String tag) {
        AABB range = boss.getBoundingBox().inflate(SUMMON_RANGE);
        return boss.level().getEntities(boss, range, entity ->
                entity.isAlive() && entity.getTags().contains(tag)).size();
    }

    private static int countNearbyAdds(Mob boss) {
        AABB range = boss.getBoundingBox().inflate(SUMMON_RANGE);
        List<Entity> adds = boss.level().getEntities(boss, range, entity ->
                entity.isAlive()
                        && entity.getTags().contains(FACTION_TAG)
                        && !entity.getTags().contains(BOSS_TAG));
        return adds.size();
    }
}
