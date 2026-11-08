package com.Woshi68.TianjingFumie.client;

import com.Woshi68.TianjingFumie.entity.model.DevourerBossModel;
import com.Woshi68.TianjingFumie.entity.model.BerserkerModel;
import com.Woshi68.TianjingFumie.entity.model.PolluterModel;
import com.Woshi68.TianjingFumie.entity.model.PhantomTwistModel;
import com.Woshi68.TianjingFumie.entity.model.TuridSpiritModel;
import com.Woshi68.TianjingFumie.entity.model.ProtectorModel;
import com.Woshi68.TianjingFumie.entity.model.ThiefModel;
import com.Woshi68.TianjingFumie.entity.model.MingModel;
import com.Woshi68.TianjingFumie.entity.model.CorruptPriestModel;
import com.Woshi68.TianjingFumie.entity.renderer.*;
import com.Woshi68.TianjingFumie.entity.ModEntities;
import com.Woshi68.TianjingFumie.entity.ModBlockEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "tianjingfumie_mod", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModClientEvents {

    @SubscribeEvent
    public static void registerModelLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(
                CorruptPriestModel.LAYER_LOCATION,
                CorruptPriestModel::createBodyLayer
        );
        event.registerLayerDefinition(
                BerserkerModel.LAYER_LOCATION,
                BerserkerModel::createBodyLayer
        );
        event.registerLayerDefinition(
                DevourerBossModel.LAYER_LOCATION,
                DevourerBossModel::createBodyLayer
        );
        event.registerLayerDefinition(
                TuridSpiritModel.LAYER_LOCATION,
                TuridSpiritModel::createBodyLayer
        );
        event.registerLayerDefinition(
                ProtectorModel.LAYER_LOCATION,
                ProtectorModel::createBodyLayer
        );
        event.registerLayerDefinition(
                PolluterModel.LAYER_LOCATION,
                PolluterModel::createBodyLayer
        );
        event.registerLayerDefinition(
                PhantomTwistModel.LAYER_LOCATION,
                PhantomTwistModel::createBodyLayer
        );
        event.registerLayerDefinition(
                ThiefModel.LAYER_LOCATION,
                ThiefModel::createBodyLayer
        );
        event.registerLayerDefinition(
                MingModel.LAYER_LOCATION,
                MingModel::createBodyLayer
        );
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(
                ModEntities.DEVOURER_BOSS.get(),
                DevourerBossRenderer::new
        );
        event.registerEntityRenderer(ModEntities.CORRUPT_PRIEST.get(), CorruptPriestRenderer::new);
        event.registerEntityRenderer(ModEntities.HEAVEN_MESSENGER.get(), HeavenMessengerRenderer::new);
        event.registerEntityRenderer(ModEntities.EVIL_GOD.get(), EvilGodRenderer::new);
        event.registerEntityRenderer(ModEntities.POLLUTER.get(), PolluterRenderer::new);
        event.registerEntityRenderer(ModEntities.TURID_SPIRIT.get(), TuridSpiritRenderer::new);
        event.registerEntityRenderer(ModEntities.PROTECTOR.get(), ProtectorRenderer::new);
        event.registerEntityRenderer(ModEntities.THIEF.get(), ThiefRenderer::new);
        event.registerEntityRenderer(ModEntities.PHANTOM_TWIST.get(), PhantomTwistRenderer::new);
        event.registerEntityRenderer(ModEntities.BERSERKER.get(), BerserkerRenderer::new);
        event.registerEntityRenderer(ModEntities.MING.get(), MingRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.RITE_VAULT_BE.get(), RiteVaultRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.HEAVEN_ALTAR_BE.get(), HeavenAltarRenderer::new);
    }
}
