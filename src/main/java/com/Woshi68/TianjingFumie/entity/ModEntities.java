package com.Woshi68.TianjingFumie.entity;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.boss.CorruptPriest;
import com.Woshi68.TianjingFumie.entity.boss.DevourerBoss;
import com.Woshi68.TianjingFumie.entity.boss.EvilGod;
import com.Woshi68.TianjingFumie.entity.boss.HeavenMessenger;
import com.Woshi68.TianjingFumie.entity.elitemonster.BerserkerEntity;
import com.Woshi68.TianjingFumie.entity.elitemonster.MingEntity;
import com.Woshi68.TianjingFumie.entity.elitemonster.PhantomTwistEntity;
import com.Woshi68.TianjingFumie.entity.elitemonster.ThiefEntity;
import com.Woshi68.TianjingFumie.entity.minion.PolluterEntity;
import com.Woshi68.TianjingFumie.entity.minion.ProtectorEntity;
import com.Woshi68.TianjingFumie.entity.minion.TuridSpiritEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, TianjingFumieMod.MOD_ID);

    public static final RegistryObject<EntityType<DevourerBoss>> DEVOURER_BOSS =
            ENTITIES.register("devourer", () -> EntityType.Builder
                    .of(DevourerBoss::new, MobCategory.MONSTER)
                    .sized(1.8F, 2.6F)
                    .clientTrackingRange(8)
                    .build("devourer"));

    public static final RegistryObject<EntityType<CorruptPriest>> CORRUPT_PRIEST =
            ENTITIES.register("corrupt_priest", () -> EntityType.Builder
                    .of(CorruptPriest::new, MobCategory.MONSTER)
                    .sized(1.4F, 2.8F)
                    .clientTrackingRange(8)
                    .build("corrupt_priest"));


    public static final RegistryObject<EntityType<HeavenMessenger>> HEAVEN_MESSENGER =
            ENTITIES.register("heaven_messenger", () -> EntityType.Builder
                    .of(HeavenMessenger::new, MobCategory.MONSTER)
                    .sized(1.2F, 2.2F)
                    .clientTrackingRange(10)
                    .build("heaven_messenger"));

    public static final RegistryObject<EntityType<EvilGod>> EVIL_GOD =
            ENTITIES.register("evil_god", () -> EntityType.Builder
                    .of(EvilGod::new, MobCategory.MONSTER)
                    .sized(2.2F, 3.2F)
                    .clientTrackingRange(12)
                    .build("evil_god"));

    public static final RegistryObject<EntityType<TuridSpiritEntity>> TURID_SPIRIT =
            ENTITIES.register("turid_spirit", () -> EntityType.Builder
                    .of(TuridSpiritEntity::new, MobCategory.MONSTER)
                    .sized(0.8F, 1.0F)
                    .clientTrackingRange(8)
                    .build("turid_spirit"));

    public static final RegistryObject<EntityType<PolluterEntity>> POLLUTER =
            ENTITIES.register("polluter", () -> EntityType.Builder
                    .of(PolluterEntity::new, MobCategory.MONSTER)
                    .sized(0.5F,1.6F)
                    .clientTrackingRange(8)
                    .build("polluter"));

    public static final RegistryObject<EntityType<ProtectorEntity>> PROTECTOR =
            ENTITIES.register("protector", () -> EntityType.Builder
                    .of(ProtectorEntity::new, MobCategory.MONSTER)
                    .sized(0.6F,1.8F)
                    .build(TianjingFumieMod.MOD_ID + ":protector"));

    public static final RegistryObject<EntityType<ThiefEntity>> THIEF =
            ENTITIES.register("thief", () -> EntityType.Builder
                    .of(ThiefEntity::new, MobCategory.MONSTER)
                    .sized(0.6F,1.8F)
                    .build(TianjingFumieMod.MOD_ID + ":thief"));

    public static final RegistryObject<EntityType<PhantomTwistEntity>> PHANTOM_TWIST =
            ENTITIES.register("phantom_twist", () -> EntityType.Builder
                    .of(PhantomTwistEntity::new, MobCategory.MONSTER)
                    .sized(0.6F,1.8F)
                    .build(TianjingFumieMod.MOD_ID + ":phantom_twist"));

    public static final RegistryObject<EntityType<BerserkerEntity>> BERSERKER =
            ENTITIES.register("berserker", () -> EntityType.Builder
                    .of(BerserkerEntity::new, MobCategory.MONSTER)
                    .sized(0.6F,1.8F)
                    .build(TianjingFumieMod.MOD_ID + ":berserker"));

    public static final RegistryObject<EntityType<MingEntity>> MING =
            ENTITIES.register("ming", () -> EntityType.Builder
                    .of(MingEntity::new, MobCategory.MONSTER)
                    .sized(1.4F, 2.1F)
                    .build(TianjingFumieMod.MOD_ID + ":ming"));


    public static void register(IEventBus bus) {
        ENTITIES.register(bus);
    }

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(DEVOURER_BOSS.get(), DevourerBoss.createAttributes().build());
        event.put(CORRUPT_PRIEST.get(), CorruptPriest.createAttributes().build());
        event.put(HEAVEN_MESSENGER.get(), HeavenMessenger.createAttributes().build());
        event.put(EVIL_GOD.get(), EvilGod.createAttributes().build());

        event.put(TURID_SPIRIT.get(), TuridSpiritEntity.createAttributes().build());
        event.put(POLLUTER.get(), PolluterEntity.createAttributes().build());
        event.put(ModEntities.PROTECTOR.get(), ProtectorEntity.createAttributes().build());

        event.put(ModEntities.THIEF.get(), ThiefEntity.createAttributes().build());
        event.put(ModEntities.PHANTOM_TWIST.get(), PhantomTwistEntity.createAttributes().build());
        event.put(ModEntities.BERSERKER.get(), BerserkerEntity.createAttributes().build());
        event.put(ModEntities.MING.get(), MingEntity.createAttributes().build());

    }
}