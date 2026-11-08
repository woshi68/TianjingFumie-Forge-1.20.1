package com.Woshi68.TianjingFumie.block;

import com.Woshi68.TianjingFumie.block.blockentity.RadiationCoreBlockEntity;
import com.Woshi68.TianjingFumie.block.blockentity.RadiationPollutionSourceBlockEntity;
import com.Woshi68.TianjingFumie.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class RadiationCoreBlock extends Block implements EntityBlock {
    public static final int ACTIVE_RADIUS = 6;
    public RadiationCoreBlock(Properties props) {
        super(props);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new RadiationCoreBlockEntity(ModBlockEntities.RADIATION_CORE_BE.get(), pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        BlockEntityType<RadiationCoreBlockEntity> coreType = ModBlockEntities.RADIATION_CORE_BE.get();
        if (type == coreType) {
            return (tickLevel, pos, blockState, blockEntity) -> {
                if (blockEntity instanceof RadiationCoreBlockEntity core) {
                    RadiationCoreBlockEntity.tick(tickLevel, pos, blockState, core);
                }
            };
        }
        return null;
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (level.isClientSide()) return;
        int r = ACTIVE_RADIUS;
        BlockPos.betweenClosed(pos.offset(-r, -r, -r), pos.offset(r, r, r)).forEach(checkPos -> {
            BlockEntity tile = level.getBlockEntity(checkPos);
            if (tile instanceof RadiationPollutionSourceBlockEntity sourceBe) {
                sourceBe.tryActivate(pos);
            }
        });
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        super.onRemove(state, level, pos, newState, movedByPiston);
        if (level.isClientSide()) return;
        if (state.is(newState.getBlock())) return;
        int r = ACTIVE_RADIUS;
        BlockPos.betweenClosed(pos.offset(-r, -r, -r), pos.offset(r, r, r)).forEach(checkPos -> {
            BlockEntity tile = level.getBlockEntity(checkPos);
            if (tile instanceof RadiationPollutionSourceBlockEntity sourceBe
                    && pos.equals(sourceBe.corePos)) {
                sourceBe.tryActivateNearbyCore(pos);
            }
        });
    }
}