package com.Woshi68.TianjingFumie.entity.renderer;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.minion.PolluterEntity;
import com.Woshi68.TianjingFumie.entity.model.PolluterModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PolluterRenderer extends MobRenderer<PolluterEntity, PolluterModel> {
    private static final ResourceLocation POLLUTER_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "textures/entity/polluter.png");

    public PolluterRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new PolluterModel(ctx.bakeLayer(PolluterModel.LAYER_LOCATION)), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(PolluterEntity entity) {
        return POLLUTER_TEXTURE;
    }
}
