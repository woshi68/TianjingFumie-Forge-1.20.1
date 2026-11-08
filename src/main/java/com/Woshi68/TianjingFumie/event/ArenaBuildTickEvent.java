package com.Woshi68.TianjingFumie.event;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.TicketType;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Iterator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Mod.EventBusSubscriber(modid = TianjingFumieMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ArenaBuildTickEvent {
    public static final Map<ResourceKey<Level>, LinkedHashMap<BlockPos, BlockState>> BUILD_QUEUE = new java.util.HashMap<>();
    public static final Map<ResourceKey<Level>, Runnable> ON_BUILD_COMPLETE = new HashMap<>();
    private static final Map<ResourceKey<Level>, ArenaClearTask> CLEAR_QUEUE = new HashMap<>();
    private static final Map<ResourceKey<Level>, List<ScheduledAction>> SCHEDULED_ACTIONS = new HashMap<>();
    private static final Map<ResourceKey<Level>, BlockPos> ARENA_BUILD_CENTERS = new HashMap<>();
    private static final Map<ResourceKey<Level>, ChunkPos> ARENA_TICKETS = new HashMap<>();

    private static final int PER_TICK_BUILD = 2048;
    private static final int PER_TICK_CLEAR = 4096;

    @SubscribeEvent
    public static void serverTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        List<Runnable> dueActions = new ArrayList<>();
        Iterator<Map.Entry<ResourceKey<Level>, List<ScheduledAction>>> actionIt =
                SCHEDULED_ACTIONS.entrySet().iterator();
        while (actionIt.hasNext()) {
            Map.Entry<ResourceKey<Level>, List<ScheduledAction>> entry = actionIt.next();
            if (event.getServer().getLevel(entry.getKey()) == null) continue;

            Iterator<ScheduledAction> scheduledIt = entry.getValue().iterator();
            while (scheduledIt.hasNext()) {
                ScheduledAction action = scheduledIt.next();
                if (--action.ticksRemaining <= 0) {
                    dueActions.add(action.action);
                    scheduledIt.remove();
                }
            }
            if (entry.getValue().isEmpty()) {
                actionIt.remove();
            }
        }
        dueActions.forEach(Runnable::run);

        Iterator<Map.Entry<ResourceKey<Level>, ArenaClearTask>> clearIt =
                CLEAR_QUEUE.entrySet().iterator();
        while (clearIt.hasNext()) {
            Map.Entry<ResourceKey<Level>, ArenaClearTask> entry = clearIt.next();
            ServerLevel level = event.getServer().getLevel(entry.getKey());
            if (level == null) continue;
            ArenaClearTask task = entry.getValue();
            int cleared = 0;
            while (cleared < PER_TICK_CLEAR && !task.isComplete()) {
                BlockPos pos = task.next();
                if (!level.getBlockState(pos).isAir()) {
                    level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
                }
                cleared++;
            }
            if (task.isComplete()) clearIt.remove();
        }

        Iterator<Map.Entry<ResourceKey<Level>, LinkedHashMap<BlockPos, BlockState>>> queueIt =
                BUILD_QUEUE.entrySet().iterator();

        while (queueIt.hasNext()) {
            Map.Entry<ResourceKey<Level>, LinkedHashMap<BlockPos, BlockState>> entry = queueIt.next();
            ResourceKey<Level> dimKey = entry.getKey();
            Level level = event.getServer().getLevel(dimKey);
            LinkedHashMap<BlockPos, BlockState> blocks = entry.getValue();

            if (level == null || blocks.isEmpty()) continue;
            if (CLEAR_QUEUE.containsKey(dimKey)) continue;
            if (level instanceof net.minecraft.server.level.ServerLevel serverLevel
                    && serverLevel.getGameTime() % 6 == 0) {
                emitArenaBuildParticles(serverLevel, ARENA_BUILD_CENTERS.get(dimKey));
            }

            int buildCount = Math.min(PER_TICK_BUILD, blocks.size());
            Iterator<Map.Entry<BlockPos, BlockState>> blockIterator = blocks.entrySet().iterator();
            for (int i = 0; i < buildCount; i++) {
                Map.Entry<BlockPos, BlockState> block = blockIterator.next();
                BlockPos pos = block.getKey();
                BlockState old = level.getBlockState(pos);
                if (old.isAir()) {
                    level.setBlock(pos, block.getValue(), 3);
                }
                blockIterator.remove();
            }

            if (blocks.isEmpty()) {
                queueIt.remove();
                ARENA_BUILD_CENTERS.remove(dimKey);
                Runnable spawnBoss = ON_BUILD_COMPLETE.remove(dimKey);
                if (spawnBoss != null) {
                    spawnBoss.run();
                }
                ChunkPos ticket = ARENA_TICKETS.remove(dimKey);
                if (ticket != null && level instanceof ServerLevel serverLevel) {
                    serverLevel.getChunkSource().removeRegionTicket(
                            TicketType.FORCED, ticket, 4, ticket);
                }
            }
        }
    }

    public static void queueArenaClear(ServerLevel level, BlockPos center, int radius,
                                       int minY, int maxY) {
        ChunkPos centerChunk = new ChunkPos(center);
        level.getChunkSource().addRegionTicket(TicketType.FORCED, centerChunk, 4, centerChunk);
        ARENA_TICKETS.put(level.dimension(), centerChunk);
        CLEAR_QUEUE.put(level.dimension(), new ArenaClearTask(center, radius, minY, maxY));
    }

    public static void queueArenaBuild(Level level, Map<BlockPos, BlockState> arenaBlocks) {
        BUILD_QUEUE.computeIfAbsent(level.dimension(), k -> new LinkedHashMap<>()).putAll(arenaBlocks);
    }

    public static void queueArenaBuild(Level level, Map<BlockPos, BlockState> arenaBlocks, Runnable onComplete) {
        queueArenaBuild(level, arenaBlocks);
        ON_BUILD_COMPLETE.merge(level.dimension(), onComplete, (existing, next) -> () -> {
            existing.run();
            next.run();
        });
    }

    public static void queueArenaBuild(Level level, Map<BlockPos, BlockState> arenaBlocks,
                                       BlockPos center, Runnable onComplete) {
        ARENA_BUILD_CENTERS.put(level.dimension(), center.immutable());
        queueArenaBuild(level, arenaBlocks, onComplete);
    }

    public static void schedule(Level level, int delayTicks, Runnable action) {
        SCHEDULED_ACTIONS.computeIfAbsent(level.dimension(), key -> new ArrayList<>())
                .add(new ScheduledAction(Math.max(1, delayTicks), action));
    }

    private static void emitArenaBuildParticles(net.minecraft.server.level.ServerLevel level, BlockPos center) {
        if (center == null) return;
        double radius = 52.0D + (level.getGameTime() % 48) * 0.08D;
        for (int i = 0; i < 16; i++) {
            double angle = Math.PI * 2.0D * i / 16.0D + level.getGameTime() * 0.025D;
            double x = center.getX() + 0.5D + Math.cos(angle) * radius;
            double z = center.getZ() + 0.5D + Math.sin(angle) * radius;
            level.sendParticles(net.minecraft.core.particles.ParticleTypes.REVERSE_PORTAL,
                    x, center.getY() + 1.2D, z, 1, 0.08D, 0.12D, 0.08D, 0.02D);
        }
        level.sendParticles(net.minecraft.core.particles.ParticleTypes.SOUL,
                center.getX() + 0.5D, center.getY() + 2.0D, center.getZ() + 0.5D,
                8, 1.5D, 0.2D, 1.5D, 0.04D);
    }

    private static class ScheduledAction {
        private int ticksRemaining;
        private final Runnable action;

        private ScheduledAction(int ticksRemaining, Runnable action) {
            this.ticksRemaining = ticksRemaining;
            this.action = action;
        }
    }

    private static class ArenaClearTask {
        private final int centerX;
        private final int centerZ;
        private final int radius;
        private final int minY;
        private final int maxY;
        private int x;
        private int z;
        private int y;

        private ArenaClearTask(BlockPos center, int radius, int minY, int maxY) {
            this.centerX = center.getX();
            this.centerZ = center.getZ();
            this.radius = radius;
            this.minY = minY;
            this.maxY = maxY;
            this.x = -radius;
            this.z = -radius;
            this.y = minY;
            skipOutsideCircle();
        }

        private boolean isComplete() {
            return x > radius;
        }

        private BlockPos next() {
            BlockPos pos = new BlockPos(centerX + x, y, centerZ + z);
            y++;
            if (y > maxY) {
                y = minY;
                z++;
                if (z > radius) {
                    z = -radius;
                    x++;
                }
                skipOutsideCircle();
            }
            return pos;
        }

        private void skipOutsideCircle() {
            while (x <= radius && x * x + z * z > radius * radius) {
                z++;
                if (z > radius) {
                    z = -radius;
                    x++;
                }
            }
        }
    }
}