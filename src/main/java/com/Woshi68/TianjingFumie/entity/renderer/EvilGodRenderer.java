package com.Woshi68.TianjingFumie.entity.renderer;

import com.Woshi68.TianjingFumie.entity.boss.EvilGod;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

@SuppressWarnings("deprecation")
public class EvilGodRenderer extends MobRenderer<EvilGod, HumanoidModel<EvilGod>> {
    private static final ResourceLocation ZOMBIE_TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "minecraft", "textures/entity/zombie/zombie.png");

    public EvilGodRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER)), 0.9F);
    }

    @Override
    public ResourceLocation getTextureLocation(EvilGod entity) {
        return ZOMBIE_TEXTURE;
    }
}