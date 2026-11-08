package com.Woshi68.TianjingFumie.particle;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES =
            DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, TianjingFumieMod.MOD_ID);

    public static final RegistryObject<SimpleParticleType> POLLUTION_SMOKE =
            PARTICLES.register("pollution_smoke", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> POLLUTION_SOUL =
            PARTICLES.register("pollution_soul", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> POLLUTION_ENCHANT =
            PARTICLES.register("pollution_enchant", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> POLLUTION_ROAR_BURST =
            PARTICLES.register("pollution_roar_burst", ()->new SimpleParticleType(false));

}