package com.Woshi68.TianjingFumie.block.blockentity;

import com.Woshi68.TianjingFumie.block.RadiationCoreBlock;
import com.Woshi68.TianjingFumie.block.RadiationPollutionSourceBlock;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.entity.ModBlockEntities;
import com.Woshi68.TianjingFumie.world.pollution.WorldPollutionData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class RadiationPollutionSourceBlockEntity extends BlockEntity {
    public int ritualTick;
    public static final int MAX_RITUAL_TICK = 80;
    public boolean isActivated;
    public int convertStoneTick;
    public static final int CONVERT_MAX_TICK = 400;
    public BlockPos corePos;

    public int dirtSpreadTick;
    public static final int DIRT_SPREAD_COOLDOWN = 40;

    public RadiationPollutionSourceBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.POLLUTION_SOURCE_BE.get(), pos, state);
        convertStoneTick = -9999;
        dirtSpreadTick = 0;
        isActivated = false;
        ritualTick = 0;
    }

    public static void tick(Level level, BlockPos pos, BlockState state, RadiationPollutionSourceBlockEntity be) {
        if (level.isClientSide()) return;
        ServerLevel serverLevel = (ServerLevel) level;

        boolean needActive = be.isActivated;
        boolean currentActive = state.getValue(RadiationPollutionSourceBlock.ACTIVE);
        if (needActive != currentActive) {
            level.setBlock(pos, state.setValue(RadiationPollutionSourceBlock.ACTIVE, needActive), 3);
        }

        if (be.isActivated && !be.hasValidCore()) {
            be.tryActivateNearbyCore(null);
        }
        if (!be.isActivated || be.corePos == null) return;
        state = level.getBlockState(pos);

        WorldPollutionData data = WorldPollutionData.get(level);
        if (data != null) {
            if (be.ritualTick % 20 == 0) {
                data.addPollution(100);
            }
        }
        be.ritualTick++;
        if (be.ritualTick >= MAX_RITUAL_TICK) {
            if (data != null) data.addPollution(20);
            be.ritualTick = 0;
        }

        if (be.convertStoneTick >= 0) {
            be.convertStoneTick++;
            if (be.convertStoneTick >= CONVERT_MAX_TICK) {
                boolean oreGenerated = false;
                for (int x = -1; x <= 1; x++) {
                    for (int z = -1; z <= 1; z++) {
                        if (x == 0 && z == 0) continue;
                        BlockPos targetPos = pos.offset(x, 0, z);
                        BlockState targetState = level.getBlockState(targetPos);
                        if (targetState.is(Blocks.STONE)
                                && level.setBlock(targetPos, ModBlocks.HEAVEN_REALM_FRAGMENT_ORE.get().defaultBlockState(), 3)) {
                            oreGenerated = true;
                        }
                    }
                }
                BlockEntity coreBe = level.getBlockEntity(be.corePos);
                if (coreBe instanceof RadiationCoreBlockEntity core) {
                    core.leftConvertRound--;
                    core.setChanged();
                }

                serverLevel.playSound(null, pos, SoundEvents.ARROW_HIT, SoundSource.BLOCKS, 1.0F, 0.9F);

                if (oreGenerated) {
                    for (ServerPlayer player : serverLevel.players()) {
                        if (player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) <= 15 * 15) {
                            player.sendSystemMessage(Component.literal("§6放射污染源已完成转化 天境碎片矿石已生成"));
                        }
                    }
                }

                be.convertStoneTick = 0;
            }
        }


        be.dirtSpreadTick++;
        if (be.dirtSpreadTick >= DIRT_SPREAD_COOLDOWN) {
            be.dirtSpreadTick = 0;
            int stage = state.getValue(RadiationPollutionSourceBlock.STAGE);
            int radius = 2 + stage;

            BlockPos.betweenClosed(
                    pos.offset(-radius, -1, -radius),
                    pos.offset(radius, 1, radius)
            ).forEach(scanPos -> {
                BlockState targetState = level.getBlockState(scanPos);
                Block targetBlock = targetState.getBlock();

                if(targetBlock == Blocks.GRASS_BLOCK){
                    level.setBlock(scanPos, Blocks.DIRT.defaultBlockState(),3);
                    serverLevel.sendParticles(ParticleTypes.SMOKE,
                            scanPos.getX()+0.5, scanPos.getY()+0.8, scanPos.getZ()+0.5,
                            2, 0, 0.08, 0, 0.01);
                    return;
                }

                boolean canCorrupt = targetBlock == Blocks.DIRT
                        || targetBlock == Blocks.COARSE_DIRT
                        || targetBlock == Blocks.FARMLAND;
                if (canCorrupt) {
                    level.setBlock(scanPos, ModBlocks.CORRUPT_DIRT.get().defaultBlockState(), 3);
                }
            });
        }

        float progress = (float) be.ritualTick / MAX_RITUAL_TICK;
        int targetStage;
        if (progress < 0.25) targetStage = 0;
        else if (progress < 0.50) targetStage = 1;
        else if (progress < 0.75) targetStage = 2;
        else targetStage = 3;

        if (state.getValue(RadiationPollutionSourceBlock.STAGE) != targetStage) {
            level.setBlock(pos, state.setValue(RadiationPollutionSourceBlock.STAGE, targetStage), 3);
        }
    }

    public boolean tryActivate() {
        return tryActivateNearbyCore(null);
    }

    public boolean tryActivate(BlockPos corePos) {
        if (this.level == null || this.level.isClientSide()
                || !(this.level.getBlockState(corePos).getBlock() instanceof RadiationCoreBlock)
                || !isWithinCoreRange(corePos)) {
            return false;
        }

        if (!corePos.equals(this.corePos)) {
            this.corePos = corePos.immutable();
            this.convertStoneTick = 0;
        }
        this.isActivated = true;
        updateActiveBlockState();
        setChanged();
        return true;
    }

    public boolean tryActivateNearbyCore(BlockPos excludedCorePos) {
        if (this.level == null || this.level.isClientSide()) return false;

        BlockPos nearestCore = null;
        double nearestDistance = Double.MAX_VALUE;
        int radius = RadiationCoreBlock.ACTIVE_RADIUS;
        for (BlockPos checkPos : BlockPos.betweenClosed(
                this.worldPosition.offset(-radius, -radius, -radius),
                this.worldPosition.offset(radius, radius, radius))) {
            if (checkPos.equals(excludedCorePos)
                    || !(this.level.getBlockState(checkPos).getBlock() instanceof RadiationCoreBlock)) {
                continue;
            }

            double distance = checkPos.distSqr(this.worldPosition);
            if (distance < nearestDistance) {
                nearestDistance = distance;
                nearestCore = checkPos.immutable();
            }
        }

        if (nearestCore != null) return tryActivate(nearestCore);

        this.isActivated = false;
        this.corePos = null;
        this.convertStoneTick = -9999;
        updateActiveBlockState();
        setChanged();
        return false;
    }

    private boolean hasValidCore() {
        return this.corePos != null
                && isWithinCoreRange(this.corePos)
                && this.level.getBlockState(this.corePos).getBlock() instanceof RadiationCoreBlock;
    }

    private boolean isWithinCoreRange(BlockPos pos) {
        int radius = RadiationCoreBlock.ACTIVE_RADIUS;
        return Math.abs(pos.getX() - this.worldPosition.getX()) <= radius
                && Math.abs(pos.getY() - this.worldPosition.getY()) <= radius
                && Math.abs(pos.getZ() - this.worldPosition.getZ()) <= radius;
    }

    private void updateActiveBlockState() {
        BlockState state = this.level.getBlockState(this.worldPosition);
        if (!state.hasProperty(RadiationPollutionSourceBlock.ACTIVE)) return;

        float progress = (float) this.ritualTick / MAX_RITUAL_TICK;
        int targetStage = progress < 0.25F ? 0 : progress < 0.50F ? 1 : progress < 0.75F ? 2 : 3;
        this.level.setBlock(this.worldPosition,
                state.setValue(RadiationPollutionSourceBlock.ACTIVE, this.isActivated)
                        .setValue(RadiationPollutionSourceBlock.STAGE, targetStage),
                3);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        ritualTick = tag.getInt("ritualTick");
        isActivated = tag.getBoolean("activated");
        convertStoneTick = tag.getInt("convertStoneTick");
        dirtSpreadTick = tag.getInt("dirtSpreadTick");
        if (tag.contains("core_x")) {
            corePos = new BlockPos(tag.getInt("core_x"), tag.getInt("core_y"), tag.getInt("core_z"));
        } else {
            corePos = null;
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt("ritualTick", ritualTick);
        tag.putBoolean("activated", isActivated);
        tag.putInt("convertStoneTick", convertStoneTick);
        tag.putInt("dirtSpreadTick", dirtSpreadTick);
        if (corePos != null) {
            tag.putInt("core_x", corePos.getX());
            tag.putInt("core_y", corePos.getY());
            tag.putInt("core_z", corePos.getZ());
        }
    }
}