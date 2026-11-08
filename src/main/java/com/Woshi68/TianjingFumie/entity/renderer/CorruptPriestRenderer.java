package com.Woshi68.TianjingFumie.entity.renderer;

import com.Woshi68.TianjingFumie.entity.boss.CorruptPriest;
import com.Woshi68.TianjingFumie.entity.model.CorruptPriestModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class CorruptPriestRenderer extends MobRenderer<CorruptPriest, CorruptPriestModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "tianjingfumie_mod", "textures/entity/corrupt_priest.png");

    public CorruptPriestRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new CorruptPriestModel(ctx.bakeLayer(CorruptPriestModel.LAYER_LOCATION)), 0.75F);
    }

    @Override
    public ResourceLocation getTextureLocation(CorruptPriest entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(CorruptPriest entity, PoseStack poseStack, float partialTick) {
        super.scale(entity, poseStack, partialTick);
        poseStack.scale(1.4F, 1.4F, 1.4F);
    }
}