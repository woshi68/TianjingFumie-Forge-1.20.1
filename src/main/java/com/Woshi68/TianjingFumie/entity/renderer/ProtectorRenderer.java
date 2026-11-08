package com.Woshi68.TianjingFumie.entity.renderer;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.minion.ProtectorEntity;
import com.Woshi68.TianjingFumie.entity.model.ProtectorModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ProtectorRenderer extends MobRenderer<ProtectorEntity, ProtectorModel> {
    private static final ResourceLocation PROTECTOR_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "textures/entity/protector.png");

    public ProtectorRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new ProtectorModel(ctx.bakeLayer(ProtectorModel.LAYER_LOCATION)), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(ProtectorEntity entity) {
        return PROTECTOR_TEXTURE;
    }

    @Override
    protected void setupRotations(ProtectorEntity entity, PoseStack poseStack, float ageInTicks,
                                  float rotationYaw, float partialTick) {
        super.setupRotations(entity, poseStack, ageInTicks, rotationYaw + 180.0F, partialTick);
    }
}
