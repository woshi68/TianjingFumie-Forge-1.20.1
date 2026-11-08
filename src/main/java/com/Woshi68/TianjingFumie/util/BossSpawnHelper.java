package com.Woshi68.TianjingFumie.util;

import com.Woshi68.TianjingFumie.entity.boss.DevourerBoss;
import com.Woshi68.TianjingFumie.entity.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class BossSpawnHelper {
    private static final int PLATFORM_HALF = 35;

    public static boolean trySpawnBoss(Player player) {
        int layer = PlayerSealData.getSealLayer(player);
        if (layer <= 0) return false;
        if (PlayerSealData.get(player).hasSpawnedDevourer(player)) return false;
        Level level = player.level();
        if (!(level instanceof ServerLevel serverLevel)) return false;
        if (DevourerBoss.hasLivingDevourer(serverLevel)) {
            PlayerSealData.get(player).setSpawnedDevourer(player, true);
            return false;
        }

        Vec3 playerPos = player.position();
        Vec3 spawnPos = playerPos.add(player.getViewVector(1F).scale(100));
        BlockPos target = BlockPos.containing(spawnPos);
        int platformY = Math.max(level.getMinBuildHeight(),
                Math.min(player.getBlockY(), level.getMaxBuildHeight() - 65));
        BlockPos center = new BlockPos(target.getX(), platformY, target.getZ());
        BlockState bedrock = Blocks.BEDROCK.defaultBlockState();
        int minChunkX = Math.floorDiv(center.getX() - PLATFORM_HALF, 16);
        int maxChunkX = Math.floorDiv(center.getX() + PLATFORM_HALF, 16);
        int minChunkZ = Math.floorDiv(center.getZ() - PLATFORM_HALF, 16);
        int maxChunkZ = Math.floorDiv(center.getZ() + PLATFORM_HALF, 16);
        for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
            for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
                serverLevel.getChunk(chunkX, chunkZ);
            }
        }

        for (int x = -PLATFORM_HALF; x <= PLATFORM_HALF; x++) {
            for (int z = -PLATFORM_HALF; z <= PLATFORM_HALF; z++) {
                BlockPos groundPos = center.offset(x, 0, z);
                for (int y = 1; y <= 64; y++) {
                    BlockPos clearPos = groundPos.above(y);
                    level.setBlock(clearPos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
                }
                level.setBlock(groundPos, bedrock, 3);
            }
        }

        DevourerBoss boss = ModEntities.DEVOURER_BOSS.get().create(level);
        if (boss == null) return false;
        boss.setPos(center.getX() + 0.5D, center.getY() + 1D, center.getZ() + 0.5D);
        boolean spawned = level.addFreshEntity(boss);
        if (spawned) {
            PlayerSealData.get(player).setSpawnedDevourer(player, true);
        }
        return spawned;
    }
}