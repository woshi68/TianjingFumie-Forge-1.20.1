package com.Woshi68.TianjingFumie.block.blockentity;

import com.Woshi68.TianjingFumie.block.RiteVaultBlock;
import com.Woshi68.TianjingFumie.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class RiteVaultBlockEntity extends BlockEntity {
    private static final String TAG_USED = "used";
    public boolean used;

    public RiteVaultBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public RiteVaultBlockEntity(BlockPos pos, BlockState state) {
        this(ModBlockEntities.RITE_VAULT_BE.get(), pos, state);
    }

    public void setUsed(boolean val) {
        used = val;
        setChanged();
        if (level != null && !level.isClientSide && level.getBlockState(worldPosition).hasProperty(RiteVaultBlock.USED)) {
            level.setBlock(worldPosition, level.getBlockState(worldPosition).setValue(RiteVaultBlock.USED, val),
                    net.minecraft.world.level.block.Block.UPDATE_ALL);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putBoolean(TAG_USED, used);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        used = tag.getBoolean(TAG_USED);
    }
}
