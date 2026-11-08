package com.Woshi68.TianjingFumie.entity.renderer;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.boss.DevourerBoss;
import com.Woshi68.TianjingFumie.entity.model.DevourerBossModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class DevourerBossRenderer extends MobRenderer<DevourerBoss, DevourerBossModel> {

    public DevourerBossRenderer(EntityRendererProvider.Context context) {
        super(context, new DevourerBossModel(context.bakeLayer(DevourerBossModel.LAYER_LOCATION)), 0.6F);
    }

    @Override
    public ResourceLocation getTextureLocation(DevourerBoss entity) {
        return ResourceLocation.fromNamespaceAndPath(
                TianjingFumieMod.MOD_ID,
                "textures/entity/devourer_boss.png"
        );
    }

    @Override
    public void render(DevourerBoss entity, float entityYaw, float partialTicks, PoseStack poseStack, net.minecraft.client.renderer.MultiBufferSource buffer, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}