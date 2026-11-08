package com.Woshi68.TianjingFumie.block.blockentity;

import com.Woshi68.TianjingFumie.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class RadiationCoreBlockEntity extends BlockEntity {
    public int leftConvertRound;
    public static final int MAX_ROUND = 3;

    public RadiationCoreBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        leftConvertRound = MAX_ROUND;
    }

    public static void tick(Level level, BlockPos pos, BlockState state, RadiationCoreBlockEntity be) {
        if (level.isClientSide()) return;
        if (be.leftConvertRound <= 0) {
            for(int i = 0; i < 12; i++){
                double x = pos.getX() + 0.5 + (level.random.nextDouble() - 0.5) * 0.6;
                double y = pos.getY() + 0.5;
                double z = pos.getZ() + 0.5 + (level.random.nextDouble() - 0.5) * 0.6;
                level.addParticle(ParticleTypes.SMOKE, x, y, z, 0, 0.1, 0);
            }
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
            return;
        }
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        leftConvertRound = tag.getInt("left_round");
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt("left_round", leftConvertRound);
    }
}