package com.Woshi68.TianjingFumie.entity.renderer;

import com.Woshi68.TianjingFumie.entity.elitemonster.PhantomTwistEntity;
import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.model.PhantomTwistModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PhantomTwistRenderer extends MobRenderer<PhantomTwistEntity, PhantomTwistModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "textures/entity/phantom_twist.png");

    public PhantomTwistRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new PhantomTwistModel(ctx.bakeLayer(PhantomTwistModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(PhantomTwistEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void setupRotations(PhantomTwistEntity entity, PoseStack poseStack, float ageInTicks,
                                  float rotationYaw, float partialTick) {
        super.setupRotations(entity, poseStack, ageInTicks, rotationYaw + 180.0F, partialTick);
    }

}
