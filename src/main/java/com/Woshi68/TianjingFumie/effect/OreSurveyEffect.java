package com.Woshi68.TianjingFumie.effect;

import com.Woshi68.TianjingFumie.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class OreSurveyEffect extends MobEffect {

    private static final int SCAN_INTERVAL = 80;
    private static final int PARTICLE_INTERVAL = 20;
    private static final double RADIUS_SQR = 8.0D * 8.0D;

    private static final Map<Block, Vector3f> ORE_COLOR_MAP = new HashMap<>();

    static {
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.DIAMOND_ORE, new Vector3f(0.3F, 0.8F, 0.95F));
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.DEEPSLATE_DIAMOND_ORE, new Vector3f(0.3F, 0.8F, 0.95F));
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.GOLD_ORE, new Vector3f(1.0F, 0.85F, 0.2F));
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.DEEPSLATE_GOLD_ORE, new Vector3f(1.0F, 0.85F, 0.2F));
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.IRON_ORE, new Vector3f(0.85F, 0.6F, 0.35F));
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.DEEPSLATE_IRON_ORE, new Vector3f(0.85F, 0.6F, 0.35F));
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.ANCIENT_DEBRIS, new Vector3f(0.22F, 0.22F, 0.22F));
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.REDSTONE_ORE, new Vector3f(0.9F, 0.2F, 0.2F));
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.DEEPSLATE_REDSTONE_ORE, new Vector3f(0.9F, 0.2F, 0.2F));
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.LAPIS_ORE, new Vector3f(0.1F, 0.25F, 0.75F));
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.DEEPSLATE_LAPIS_ORE, new Vector3f(0.1F, 0.25F, 0.75F));
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.EMERALD_ORE, new Vector3f(0.1F, 0.85F, 0.35F));
        ORE_COLOR_MAP.put(net.minecraft.world.level.block.Blocks.DEEPSLATE_EMERALD_ORE, new Vector3f(0.1F, 0.85F, 0.35F));
    }

    private static final Map<CacheKey, ScanCache> SCAN_CACHE = new HashMap<>();
    private static final Map<UUID, SurveyState> PLAYER_SURVEYS = new HashMap<>();

    public OreSurveyEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xD6A53B);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (!(entity instanceof ServerPlayer player)) {
            return;
        }
        if (player.tickCount % PARTICLE_INTERVAL != 0) {
            return;
        }
        tickSurvey(player);
    }

    private static void tickSurvey(ServerPlayer player) {
        ResourceKey<Level> dimension = player.level().dimension();
        SurveyState survey = PLAYER_SURVEYS.get(player.getUUID());

        boolean needsScan = survey == null
                || !survey.dimension().equals(dimension)
                || player.tickCount % SCAN_INTERVAL == 0;

        if (needsScan) {
            List<BlockPos> ores = getOrScan((ServerLevel) player.level(), player.blockPosition());
            survey = new SurveyState(dimension, ores);
            PLAYER_SURVEYS.put(player.getUUID(), survey);
        }

        ServerLevel level = (ServerLevel) player.level();
        Vec3 playerEye = player.getEyePosition();

        for (BlockPos pos : survey.ores()) {
            double distSq = player.distanceToSqr(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D);
            if (distSq > RADIUS_SQR) {
                continue;
            }

            BlockState state = level.getBlockState(pos);
            if (!state.is(ModTags.SCAN_ORES)) {
                continue;
            }

            double dist = Math.sqrt(distSq);
            int particleCount;
            if(dist < 2D){
                particleCount = 1;
            }else if(dist <5D){
                particleCount = 3;
            }else{
                particleCount = 6;
            }

            renderRing(level, playerEye, pos, state, particleCount);
        }
    }

    private static List<BlockPos> getOrScan(ServerLevel level, BlockPos center) {
        CacheKey key = new CacheKey(level.dimension(), center.getX(), center.getY(), center.getZ());
        long now = level.getGameTime();
        ScanCache cached = SCAN_CACHE.get(key);

        if (cached != null && now - cached.createdAt() < SCAN_INTERVAL) {
            return cached.ores();
        }

        List<BlockPos> ores = new ArrayList<>();
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        int r = 12;

        for (int x = -r; x <= r; x++) {
            for (int y = -r; y <= r; y++) {
                for (int z = -r; z <= r; z++) {
                    long distSq = (long) x * x + (long) y * y + (long) z * z;
                    if (distSq > RADIUS_SQR) {
                        continue;
                    }
                    cursor.set(center.getX() + x, center.getY() + y, center.getZ() + z);
                    if (level.getBlockState(cursor).is(ModTags.SCAN_ORES)) {
                        ores.add(cursor.immutable());
                    }
                }
            }
        }

        SCAN_CACHE.put(key, new ScanCache(now, List.copyOf(ores)));
        SCAN_CACHE.entrySet().removeIf(entry ->
                now - entry.getValue().createdAt() >= SCAN_INTERVAL * 2L);

        return ores;
    }

    private static void renderRing(ServerLevel level, Vec3 playerEye, BlockPos orePos, BlockState oreState, int count) {
        Vec3 oreCenter = Vec3.atCenterOf(orePos);

        ClipContext ctx = new ClipContext(
                playerEye,
                oreCenter,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                null
        );
        BlockHitResult hit = level.clip(ctx);

        Vec3 spawnPos;
        if (hit.getType() == BlockHitResult.Type.BLOCK) {
            Direction dir = hit.getDirection();
            spawnPos = hit.getLocation().add(dir.getStepX() * 0.02, dir.getStepY() * 0.02, dir.getStepZ() * 0.02);
        } else {
            spawnPos = oreCenter.add(0, 0.05, 0);
        }

        Vector3f color = ORE_COLOR_MAP.getOrDefault(oreState.getBlock(), new Vector3f(1, 1, 1));
        DustParticleOptions dust = new DustParticleOptions(color, 1.2F);
        double ringRadius = 0.42D;

        for (int i = 0; i < count; i++) {
            double angle = Math.PI * 2.0D * i / count;
            double ox = Math.cos(angle) * ringRadius;
            double oz = Math.sin(angle) * ringRadius;

            level.sendParticles(
                    dust,
                    spawnPos.x + ox,
                    spawnPos.y,
                    spawnPos.z + oz,
                    1,
                    0.0D, 0.0D, 0.0D,
                    0.0D
            );
        }
    }

    public static void clearSurvey(UUID playerId) {
        PLAYER_SURVEYS.remove(playerId);
    }

    @Mod.EventBusSubscriber
    public static class SurveyCleanupEvents {

        @SubscribeEvent
        public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
            if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide) {
                return;
            }
            if (!event.player.hasEffect(ModEffects.ORE_SURVEY.get())) {
                clearSurvey(event.player.getUUID());
            }
        }

        @SubscribeEvent
        public static void onPlayerLeave(PlayerEvent.PlayerLoggedOutEvent event) {
            clearSurvey(event.getEntity().getUUID());
        }
    }

    private record CacheKey(ResourceKey<Level> dim, int x, int y, int z) {}
    private record ScanCache(long createdAt, List<BlockPos> ores) {}
    private record SurveyState(ResourceKey<Level> dimension, List<BlockPos> ores) {}
}
