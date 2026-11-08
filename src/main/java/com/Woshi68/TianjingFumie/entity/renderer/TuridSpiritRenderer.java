package com.Woshi68.TianjingFumie.entity.renderer;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.minion.TuridSpiritEntity;
import com.Woshi68.TianjingFumie.entity.model.TuridSpiritModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class TuridSpiritRenderer extends MobRenderer<TuridSpiritEntity, TuridSpiritModel> {
    private static final ResourceLocation SPIRIT_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "textures/entity/turid_spirit.png");

    public TuridSpiritRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new TuridSpiritModel(ctx.bakeLayer(TuridSpiritModel.LAYER_LOCATION)), 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(TuridSpiritEntity entity) {
        return SPIRIT_TEXTURE;
    }
}
