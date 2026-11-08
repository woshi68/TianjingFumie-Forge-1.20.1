package com.Woshi68.TianjingFumie.world.event;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.entity.boss.DevourerBoss;
import com.Woshi68.TianjingFumie.entity.ModEntities;
import com.Woshi68.TianjingFumie.util.PlayerSealData;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


@Mod.EventBusSubscriber(modid = TianjingFumieMod.MOD_ID)
public class SealUnlockSpawnBossEvent {
    private static final int PLATFORM_RADIUS = 12;
    private static final int MIN_SPAWN_DIST = 20;
    private static final int MAX_SPAWN_DIST = 100;

    @SubscribeEvent
    public static void onDimChange(PlayerEvent.PlayerChangedDimensionEvent event) {
        Player player = event.getEntity();
        checkAndSpawnBoss(player);
    }

    public static void checkAndSpawnBoss(Player player) {
        Level level = player.level();
        if (level.isClientSide()) return;
        if (!level.dimension().equals(Level.OVERWORLD)) return;

        boolean firstUnlocked = PlayerSealData.get(player).isFirstSealUnlocked(player);
        boolean alreadySpawn = PlayerSealData.get(player).hasSpawnedDevourer(player);
        if (!firstUnlocked || alreadySpawn) {
            return;
        }
        if (level instanceof net.minecraft.server.level.ServerLevel serverLevel
                && DevourerBoss.hasLivingDevourer(serverLevel)) {
            PlayerSealData.get(player).setSpawnedDevourer(player, true);
            return;
        }

        BlockPos playerPos = player.blockPosition();
        BlockPos spawnPos = findValidSpawnPos(level, playerPos);
        if (spawnPos == null) return;

        buildIndestructiblePlatform(level, spawnPos);

        DevourerBoss boss = ModEntities.DEVOURER_BOSS.get().create(level);
        if (boss != null) {
            boss.setPos(spawnPos.getX() + 0.5, spawnPos.getY() + 1, spawnPos.getZ() + 0.5);
            level.addFreshEntity(boss);
        }

        PlayerSealData sealData = PlayerSealData.get(player);
        sealData.setSpawnedDevourer(player, true);
        sealData.syncToPlayer(player);
    }

    private static BlockPos findValidSpawnPos(Level level, BlockPos playerPos) {
        for (int r = MIN_SPAWN_DIST; r <= MAX_SPAWN_DIST; r += 8) {
            for (int angle = 0; angle < 360; angle += 30) {
                double rad = Math.toRadians(angle);
                int x = playerPos.getX() + (int) (Math.cos(rad) * r);
                int z = playerPos.getZ() + (int) (Math.sin(rad) * r);
                BlockPos ground = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, new BlockPos(x, 64, z));
                BlockPos check = ground.above();
                if (level.getBlockState(check).isAir() && level.getBlockState(check.above()).isAir()) {
                    return ground;
                }
            }
        }
        return null;
    }

    private static void buildIndestructiblePlatform(Level level, BlockPos center) {
        for (int dx = -PLATFORM_RADIUS; dx <= PLATFORM_RADIUS; dx++) {
            for (int dz = -PLATFORM_RADIUS; dz <= PLATFORM_RADIUS; dz++) {
                BlockPos floor = center.offset(dx, 0, dz);
                level.setBlock(floor, ModBlocks.CORRUPT_CLOUD_BLOCK.get().defaultBlockState(), 3);
                if (Math.abs(dx) == PLATFORM_RADIUS || Math.abs(dz) == PLATFORM_RADIUS) {
                    level.setBlock(floor.above(), ModBlocks.CORRUPT_CLOUD_BLOCK.get().defaultBlockState(), 3);
                }
            }
        }
    }
}