package com.Woshi68.TianjingFumie.block;

import com.Woshi68.TianjingFumie.block.blockentity.RiteVaultBlockEntity;
import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class RiteVaultBlock extends Block implements EntityBlock {
    public static final BooleanProperty USED = BooleanProperty.create("used");

    public RiteVaultBlock(Properties props) {
        super(props);
        registerDefaultState(getStateDefinition().any().setValue(USED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(USED);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public RiteVaultBlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new RiteVaultBlockEntity(pos, state);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!(level instanceof ServerLevel sl)) return InteractionResult.SUCCESS;

        if (!(level.getBlockEntity(pos) instanceof RiteVaultBlockEntity be))
            return InteractionResult.PASS;

        if (be.used || state.getValue(USED)) {
            return InteractionResult.PASS;
        }

        ItemStack held = player.getItemInHand(hand);
        if (!held.is(ModItems.HEAVEN_REALM_CORE.get())) {
            player.sendSystemMessage(Component.translatable("hint.tianjingfumie.need_heaven_realm_core"));
            return InteractionResult.PASS;
        }
        if (!player.isCreative()) held.shrink(1);

        List<ItemStack> pool = List.of(
                new ItemStack(ModItems.BONE_CORRODED_CRYSTAL.get()),
                new ItemStack(ModItems.TAINTED_SCROLL.get()),
                new ItemStack(ModItems.MIRE_SEAL_FRAGMENT.get())
        );
        ItemStack drop = pool.get(sl.random.nextInt(pool.size()));

        Vec3 eject = pos.getCenter().add(0, 0.3, 0);
        net.minecraft.world.entity.item.ItemEntity itemEnt = new net.minecraft.world.entity.item.ItemEntity(sl,
                eject.x, eject.y, eject.z, drop);
        itemEnt.setDeltaMovement(new Vec3(
                (sl.random.nextFloat() - 0.5) * 0.15,
                0.22,
                (sl.random.nextFloat() - 0.5) * 0.15
        ));
        if (!sl.addFreshEntity(itemEnt)) {
            return InteractionResult.FAIL;
        }

        be.setUsed(true);

        sl.levelEvent(null, 3005, pos, 0);
        sl.sendParticles(net.minecraft.core.particles.ParticleTypes.PORTAL,
                pos.getX() + 0.5D, pos.getY() + 0.7D, pos.getZ() + 0.5D,
                36, 0.45D, 0.45D, 0.45D, 0.12D);
        sl.sendParticles(net.minecraft.core.particles.ParticleTypes.ENCHANT,
                pos.getX() + 0.5D, pos.getY() + 0.7D, pos.getZ() + 0.5D,
                24, 0.4D, 0.5D, 0.4D, 0.6D);
        sl.playSound(null, pos, SoundEvents.ENDER_CHEST_OPEN, SoundSource.BLOCKS, 0.8F, 0.8F);

        return InteractionResult.CONSUME;
    }

    @Override
    public boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    public int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        return state.getValue(USED) ? 0 : 1;
    }

}
