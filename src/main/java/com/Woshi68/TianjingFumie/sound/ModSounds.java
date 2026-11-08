package com.Woshi68.TianjingFumie.sound;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.common.util.ForgeSoundType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, TianjingFumieMod.MOD_ID);


    public static final RegistryObject<SoundEvent> EVOLVED_HOLY_SWORD_SWING = registerSoundsEvent("evolved_holy_sword_swing");
    public static final RegistryObject<SoundEvent> EVOLVED_HOLY_SWORD_HIT = registerSoundsEvent("evolved_holy_sword_hit");

    public static final RegistryObject<SoundEvent> PLAYER_NEAR_BOSS_HEARTBEAT = registerSoundsEvent("devourer_heartbeat");

    /*public static final RegistryObject<SoundEvent> BLOCK_BREAK = registerSoundsEvent("block_break");
    public static final RegistryObject<SoundEvent> BLOCK_PLACE = registerSoundsEvent("block_place");
    public static final RegistryObject<SoundEvent> BLOCK_HIT = registerSoundsEvent("block_hit");
    public static final RegistryObject<SoundEvent> BLOCK_FALL = registerSoundsEvent("block_fall");
    public static final RegistryObject<SoundEvent> BLOCK_STEP = registerSoundsEvent("block_step");

    public static final ForgeSoundType BLOCK_SOUNDS= new ForgeSoundType(999f,999f,
            BLOCK_BREAK,BLOCK_STEP,BLOCK_PLACE,BLOCK_HIT,BLOCK_FALL);*/

    private static RegistryObject<SoundEvent> registerSoundsEvent(String name){
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, name);
        return SOUND_EVENTS.register(name,()->SoundEvent.createVariableRangeEvent(id));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}