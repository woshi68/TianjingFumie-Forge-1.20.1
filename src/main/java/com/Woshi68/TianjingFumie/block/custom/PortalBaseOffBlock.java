package com.Woshi68.TianjingFumie.block.custom;

import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import java.util.Collections;
import java.util.List;

public class PortalBaseOffBlock extends Block {
    public PortalBaseOffBlock(BlockBehaviour.Properties props) {
        super(props);
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        return Collections.singletonList(new ItemStack(this));
    }
    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack heldItem = player.getItemInHand(hand);
        if (heldItem.getItem() == ModItems.HEAVEN_REALM_CORE.get()) {
            if (!level.isClientSide()) {
            }
            level.playSound(
                    null,
                    pos,
                    SoundEvents.END_PORTAL_SPAWN,
                    SoundSource.BLOCKS,
                    1.0F,
                    1.0F
            );
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}