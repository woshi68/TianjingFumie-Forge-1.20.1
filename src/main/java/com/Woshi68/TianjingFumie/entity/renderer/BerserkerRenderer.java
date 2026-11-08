package com.Woshi68.TianjingFumie.entity.renderer;

import com.Woshi68.TianjingFumie.entity.elitemonster.BerserkerEntity;
import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.model.BerserkerModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class BerserkerRenderer extends MobRenderer<BerserkerEntity, BerserkerModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "textures/entity/berserker.png");

    public BerserkerRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new BerserkerModel(ctx.bakeLayer(BerserkerModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(BerserkerEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void setupRotations(BerserkerEntity entity, PoseStack poseStack, float ageInTicks,
                                  float rotationYaw, float partialTick) {
        super.setupRotations(entity, poseStack, ageInTicks, rotationYaw + 180.0F, partialTick);
    }

}
