package com.Woshi68.TianjingFumie.entity.renderer;

import com.Woshi68.TianjingFumie.entity.boss.HeavenMessenger;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

@SuppressWarnings("deprecation")
public class HeavenMessengerRenderer extends MobRenderer<HeavenMessenger, HumanoidModel<HeavenMessenger>> {
    private static final ResourceLocation ZOMBIE_TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "minecraft", "textures/entity/zombie/zombie.png");

    public HeavenMessengerRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER)), 0.6F);
    }

    @Override
    public ResourceLocation getTextureLocation(HeavenMessenger entity) {
        return ZOMBIE_TEXTURE;
    }
}