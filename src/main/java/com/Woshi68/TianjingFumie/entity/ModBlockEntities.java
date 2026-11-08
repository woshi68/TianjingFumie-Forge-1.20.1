package com.Woshi68.TianjingFumie.entity;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.block.blockentity.RadiationCoreBlockEntity;
import com.Woshi68.TianjingFumie.block.blockentity.HeavenAltarBlockEntity;
import com.Woshi68.TianjingFumie.block.blockentity.RadiationPollutionSourceBlockEntity;
import com.Woshi68.TianjingFumie.block.blockentity.RiteVaultBlockEntity;
import com.Woshi68.TianjingFumie.block.blockentity.PriestRitualBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static com.Woshi68.TianjingFumie.block.ModBlocks.RITE_VAULT;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, TianjingFumieMod.MOD_ID);

    public static final RegistryObject<BlockEntityType<RadiationCoreBlockEntity>> RADIATION_CORE_BE =
            BLOCK_ENTITIES.register("radiation_core", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new RadiationCoreBlockEntity(ModBlockEntities.RADIATION_CORE_BE.get(), pos, state),
                    ModBlocks.POLLUTION_CORE.get()
            ).build(null));

    public static final RegistryObject<BlockEntityType<RadiationPollutionSourceBlockEntity>> POLLUTION_SOURCE_BE =
            BLOCK_ENTITIES.register("radiation_pollution_source", () -> BlockEntityType.Builder.of(
                    (pos, state) -> new RadiationPollutionSourceBlockEntity(pos, state),
                    ModBlocks.RADIATION_POLLUTION_SOURCE.get()
            ).build(null));

    public static final RegistryObject<BlockEntityType<RiteVaultBlockEntity>> RITE_VAULT_BE = BLOCK_ENTITIES.register("rite_vault_entity",
            () -> BlockEntityType.Builder.of(RiteVaultBlockEntity::new, RITE_VAULT.get())
                    .build(null));

    public static final RegistryObject<BlockEntityType<PriestRitualBlockEntity>> PRIEST_RITUAL_BE =
            BLOCK_ENTITIES.register("priest_ritual_entity", () -> BlockEntityType.Builder.of(
                    PriestRitualBlockEntity::new, ModBlocks.PRIEST_RITUAL.get()).build(null));

    public static final RegistryObject<BlockEntityType<HeavenAltarBlockEntity>> HEAVEN_ALTAR_BE =
            BLOCK_ENTITIES.register("heaven_altar_entity", () -> BlockEntityType.Builder.of(
                    HeavenAltarBlockEntity::new, ModBlocks.HEAVEN_ALTAR.get()).build(null));

    public static void register(IEventBus bus) {
        BLOCK_ENTITIES.register(bus);
    }
}