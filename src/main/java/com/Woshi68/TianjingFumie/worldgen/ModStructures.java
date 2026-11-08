package com.Woshi68.TianjingFumie.worldgen;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModStructures {
    private static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, TianjingFumieMod.MOD_ID);
    private static final DeferredRegister<StructurePieceType> PIECE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_PIECE, TianjingFumieMod.MOD_ID);

    public static final RegistryObject<StructureType<HighPriestRuinStructure>> HIGH_PRIEST_RUIN_TYPE =
            STRUCTURE_TYPES.register("high_priest_ruin", () -> () -> HighPriestRuinStructure.CODEC);
    public static final RegistryObject<StructurePieceType> HIGH_PRIEST_RUIN_PIECE =
            PIECE_TYPES.register("high_priest_ruin", () ->
                    (StructurePieceType.ContextlessType) HighPriestRuinPiece::new);
    public static final RegistryObject<StructureType<HighPriestArenaStructure>> HIGH_PRIEST_ARENA_TYPE =
            STRUCTURE_TYPES.register("high_priest_arena", () -> () -> HighPriestArenaStructure.CODEC);
    public static final RegistryObject<StructurePieceType> HIGH_PRIEST_ARENA_PIECE =
            PIECE_TYPES.register("high_priest_arena", () ->
                    (StructurePieceType.ContextlessType) HighPriestArenaPiece::new);

    private ModStructures() {
    }

    public static void register(IEventBus modEventBus) {
        STRUCTURE_TYPES.register(modEventBus);
        PIECE_TYPES.register(modEventBus);
    }
}
