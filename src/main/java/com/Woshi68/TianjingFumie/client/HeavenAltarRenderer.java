package com.Woshi68.TianjingFumie.client;

import com.Woshi68.TianjingFumie.block.HeavenAltarBlock;
import com.Woshi68.TianjingFumie.block.blockentity.HeavenAltarBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class HeavenAltarRenderer implements BlockEntityRenderer<HeavenAltarBlockEntity> {
    private static final ItemStack[] SEAL_OFFERINGS = {
            new ItemStack(HeavenAltarBlock.LAYER_1.getConsumeItem()),
            new ItemStack(HeavenAltarBlock.LAYER_2.getConsumeItem()),
            new ItemStack(HeavenAltarBlock.LAYER_3.getConsumeItem())
    };

    public HeavenAltarRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(HeavenAltarBlockEntity blockEntity, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight, int packedOverlay) {
        if (blockEntity.getLevel() == null || blockEntity.getBlockState().getValue(HeavenAltarBlock.ACTIVATED)) {
            return;
        }

        int offeringIndex = Math.min(blockEntity.getDisplayLayer(), SEAL_OFFERINGS.length - 1);
        float time = blockEntity.getLevel().getGameTime() + partialTick;
        poseStack.pushPose();
        poseStack.translate(0.5D, 1.15D + Math.sin(time * 0.08D) * 0.05D, 0.5D);
        poseStack.mulPose(Axis.YP.rotationDegrees(time * 2.0F));
        poseStack.scale(1.15F, 1.15F, 1.15F);
        Minecraft.getInstance().getItemRenderer().renderStatic(SEAL_OFFERINGS[offeringIndex],
                ItemDisplayContext.GROUND, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, poseStack, buffer,
                blockEntity.getLevel(), 0);
        poseStack.popPose();
    }
}
