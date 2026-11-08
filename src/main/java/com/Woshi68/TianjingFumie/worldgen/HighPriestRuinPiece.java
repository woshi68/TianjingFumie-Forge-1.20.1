package com.Woshi68.TianjingFumie.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;

public class HighPriestRuinPiece extends StructurePiece {
    private final BlockPos center;

    public HighPriestRuinPiece(BlockPos center) {
        super(ModStructures.HIGH_PRIEST_RUIN_PIECE.get(), 0, makeBoundingBox(center));
        this.center = center;
    }

    public HighPriestRuinPiece(CompoundTag tag) {
        super(ModStructures.HIGH_PRIEST_RUIN_PIECE.get(), tag);
        this.center = new BlockPos(tag.getInt("CenterX"), tag.getInt("CenterY"), tag.getInt("CenterZ"));
    }

    @Override
    protected void addAdditionalSaveData(
            net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext context,
            CompoundTag tag) {
        tag.putInt("CenterX", center.getX());
        tag.putInt("CenterY", center.getY());
        tag.putInt("CenterZ", center.getZ());
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager structureManager, ChunkGenerator generator,
                            RandomSource random, BoundingBox box, ChunkPos chunkPos, BlockPos referencePos) {
        HighPriestRuinFeature.generateAt(level, center, RandomSource.create(center.asLong()), false, box);
    }

    private static BoundingBox makeBoundingBox(BlockPos center) {
        return new BoundingBox(center.getX() - 24, center.getY() - 8, center.getZ() - 24,
                center.getX() + 24, center.getY() + 32, center.getZ() + 24);
    }
}
