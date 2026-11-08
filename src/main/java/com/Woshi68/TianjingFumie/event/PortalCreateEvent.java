package com.Woshi68.TianjingFumie.event;
import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.item.ModItems;
import com.Woshi68.TianjingFumie.util.PlayerSealData;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TianjingFumieMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class PortalCreateEvent {
    private static class FrameData {
        BlockPos basePos;
        BlockPos portal1;
        BlockPos portal2;
        BlockPos topGold;
    }

    private static FrameData checkCanGenerate(Level level, BlockPos basePos) {
        BlockPos p1 = basePos.above(1);
        BlockPos p2 = basePos.above(2);
        BlockPos aGold = basePos.above(3);
        if (level.getBlockState(p1).isAir()
                && level.getBlockState(p2).isAir()
                && level.getBlockState(aGold).isAir()) {
            FrameData data = new FrameData();
            data.basePos = basePos;
            data.portal1 = p1;
            data.portal2 = p2;
            data.topGold = aGold;
            return data;
        }
        return null;
    }

    @SubscribeEvent
    public static void onRightClickPortalBase(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        BlockPos hitPos = event.getHitVec().getBlockPos();
        BlockState hitState = level.getBlockState(hitPos);
        if (level.isClientSide()) return;
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        ItemStack mainHand = player.getMainHandItem();
        ItemStack offHand = player.getOffhandItem();
        boolean holdCore = mainHand.is(ModItems.HEAVEN_REALM_CORE.get()) || offHand.is(ModItems.HEAVEN_REALM_CORE.get());
        if (!holdCore) return;

        if (!hitState.is(ModBlocks.PORTAL_BASE_OFF.get())) return;

        FrameData frame = checkCanGenerate(level, hitPos);
        if (frame == null) {
            player.displayClientMessage(Component.literal("§e底座上方三格必须全部为空才能生成传送门"), true);
            return;
        }

        int sealLayer = PlayerSealData.getSealLayer(player);
        if (sealLayer < PlayerSealData.MAX_LAYER) {
            int lack = PlayerSealData.MAX_LAYER - sealLayer;
            player.sendSystemMessage(Component.literal("天境封印尚未全部解除 还差 " + lack + " 层封印 无法开启传送门"));
            return;
        }

        level.setBlock(frame.portal1, ModBlocks.HEAVEN_PORTAL.get().defaultBlockState(), 3);
        level.setBlock(frame.portal2, ModBlocks.HEAVEN_PORTAL.get().defaultBlockState(), 3);
        level.setBlock(frame.topGold, Blocks.GOLD_BLOCK.defaultBlockState(), 3);
        level.setBlock(hitPos, ModBlocks.PORTAL_BASE_ON.get().defaultBlockState(), 3);

        if (mainHand.is(ModItems.HEAVEN_REALM_CORE.get())) {
            mainHand.shrink(1);
        } else {
            offHand.shrink(1);
        }
    }
}