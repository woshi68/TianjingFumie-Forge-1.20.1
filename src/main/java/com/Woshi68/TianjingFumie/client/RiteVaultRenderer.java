package com.Woshi68.TianjingFumie.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.Woshi68.TianjingFumie.block.blockentity.RiteVaultBlockEntity;
import com.Woshi68.TianjingFumie.block.RiteVaultBlock;
import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class RiteVaultRenderer implements BlockEntityRenderer<RiteVaultBlockEntity> {
    private static final ItemStack[] OFFERINGS = {
            new ItemStack(ModItems.BONE_CORRODED_CRYSTAL.get()),
            new ItemStack(ModItems.TAINTED_SCROLL.get()),
            new ItemStack(ModItems.MIRE_SEAL_FRAGMENT.get())
    };

    public RiteVaultRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(RiteVaultBlockEntity blockEntity, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight, int packedOverlay) {
        if (blockEntity.used || blockEntity.getBlockState().getValue(RiteVaultBlock.USED)
                || blockEntity.getLevel() == null) {
            return;
        }

        float time = blockEntity.getLevel().getGameTime() + partialTick;
        int offeringIndex = (int) (time / 40.0F) % OFFERINGS.length;
        poseStack.pushPose();
        poseStack.translate(0.5D, 1.15D + Math.sin(time * 0.08D) * 0.04D, 0.5D);
        poseStack.mulPose(Axis.YP.rotationDegrees(time * 2.5F));
        poseStack.scale(1.6F, 1.6F, 1.6F);
        Minecraft.getInstance().getItemRenderer().renderStatic(OFFERINGS[offeringIndex],
                ItemDisplayContext.GROUND, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, poseStack, buffer,
                blockEntity.getLevel(), 0);
        poseStack.popPose();
    }
}
