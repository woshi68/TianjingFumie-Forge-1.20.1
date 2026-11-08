package com.Woshi68.TianjingFumie.worldgen;

import com.mojang.serialization.Codec;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePiecesBuilder;

public class HighPriestArenaStructure extends Structure {
    public static final Codec<HighPriestArenaStructure> CODEC = simpleCodec(HighPriestArenaStructure::new);

    public HighPriestArenaStructure(StructureSettings settings) {
        super(settings);
    }

    @Override
    public Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        ChunkPos chunkPos = context.chunkPos();
        int x = chunkPos.getMiddleBlockX();
        int z = chunkPos.getMiddleBlockZ();
        int y = context.chunkGenerator().getFirstOccupiedHeight(
                x, z, Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState());
        BlockPos center = new BlockPos(x, y + 1, z);
        return Optional.of(new GenerationStub(new BlockPos(x, y, z), (StructurePiecesBuilder builder) ->
                builder.addPiece(new HighPriestArenaPiece(center))));
    }

    @Override
    public StructureType<?> type() {
        return ModStructures.HIGH_PRIEST_ARENA_TYPE.get();
    }
}
