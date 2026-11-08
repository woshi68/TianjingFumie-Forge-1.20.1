package com.Woshi68.TianjingFumie.client;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.client.particle.PollutionParticle;
import com.Woshi68.TianjingFumie.client.particle.PollutionRoarBurstParticle;
import com.Woshi68.TianjingFumie.particle.ModParticles;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

@OnlyIn(Dist.CLIENT)
public class ModParticleClientSetup {
    @SubscribeEvent
    public static void registerParticleFactories(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.POLLUTION_SMOKE.get(), PollutionParticle.Factory::new);
        event.registerSpriteSet(ModParticles.POLLUTION_SOUL.get(), PollutionParticle.Factory::new);
        event.registerSpriteSet(ModParticles.POLLUTION_ENCHANT.get(), PollutionParticle.Factory::new);
        event.registerSpriteSet(ModParticles.POLLUTION_ROAR_BURST.get(), PollutionRoarBurstParticle.Factory::new);
    }
}