package com.Woshi68.TianjingFumie.effect;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, TianjingFumieMod.MOD_ID);

    public static final RegistryObject<MobEffect> CORROSION = MOB_EFFECTS.register("corrosion",
            () -> new MobEffect(MobEffectCategory.HARMFUL, 0x330033) {
                @Override
                public void applyEffectTick(LivingEntity entity, int amplifier) {
                    if (entity instanceof Player player && !entity.level().isClientSide()) {
                        DamageSource magicDmg = entity.level().damageSources().magic();
                        player.hurt(magicDmg, 2.0F);
                    }
                }

                @Override
                public boolean isDurationEffectTick(int duration, int amplifier) {
                    return duration % 20 == 0;
                }
            });

    public static final RegistryObject<MobEffect> FLESH_ARMOR_HP = MOB_EFFECTS.register("flesh_armor_hp",
            () -> new MobEffect(MobEffectCategory.BENEFICIAL, 0x882222) {
                {
                    this.addAttributeModifier(Attributes.MAX_HEALTH,
                            "550e8400-e29b-41d4-a716-446655440000",
                            2.0D,
                            AttributeModifier.Operation.ADDITION);
                }
            });

    public static final RegistryObject<MobEffect> SILENCE_DEATH = MOB_EFFECTS.register("silence_death",
            () -> new MobEffect(MobEffectCategory.HARMFUL, 0x11081a) {
                @Override
                public void applyEffectTick(LivingEntity entity, int amplifier) {
                    if (entity instanceof Player player && !entity.level().isClientSide()) {
                        DamageSource magicDmg = entity.level().damageSources().magic();
                        player.hurt(magicDmg, player.getHealth() * 10.0F);
                    }
                }

                @Override
                public boolean isDurationEffectTick(int duration, int amplifier) {
                    return duration <= 1;
                }
            });

    public static final RegistryObject<MobEffect> CREATIVE_FLIGHT = MOB_EFFECTS.register("creative_flight",
            () -> new CreativeFlightEffect(0xD93636));
    public static final RegistryObject<MobEffect> REFINED_CREATIVE_FLIGHT = MOB_EFFECTS.register("refined_creative_flight",
            () -> new CreativeFlightEffect(0xD99B32));
    public static final RegistryObject<MobEffect> ORE_SURVEY =
            MOB_EFFECTS.register("ore_survey", OreSurveyEffect::new);

    public static void register(IEventBus bus) {
        MOB_EFFECTS.register(bus);
    }
}