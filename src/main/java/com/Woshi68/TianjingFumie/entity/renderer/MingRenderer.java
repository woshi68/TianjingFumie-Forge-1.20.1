package com.Woshi68.TianjingFumie.entity.renderer;

import com.Woshi68.TianjingFumie.entity.elitemonster.MingEntity;
import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.model.MingModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MingRenderer extends MobRenderer<MingEntity, MingModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "textures/entity/ming.png");

    public MingRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new MingModel(ctx.bakeLayer(MingModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(MingEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(MingEntity entity, PoseStack poseStack, float partialTick) {
        super.scale(entity, poseStack, partialTick);
        poseStack.scale(1.4F, 1.4F, 1.4F);
    }
}
