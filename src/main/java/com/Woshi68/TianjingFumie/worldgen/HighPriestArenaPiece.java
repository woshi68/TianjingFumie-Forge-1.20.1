package com.Woshi68.TianjingFumie.worldgen;

import com.Woshi68.TianjingFumie.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;

public class HighPriestArenaPiece extends StructurePiece {
    private static final int ARENA_RADIUS = 32;
    private static final int OUTER_RING_RADIUS = 30;
    private static final int ENTRYWAY_START = -43;
    private static final int ENTRYWAY_END = -30;
    private final BlockPos center;

    public HighPriestArenaPiece(BlockPos center) {
        super(ModStructures.HIGH_PRIEST_ARENA_PIECE.get(), 0, makeBoundingBox(center));
        this.center = center;
    }

    public HighPriestArenaPiece(CompoundTag tag) {
        super(ModStructures.HIGH_PRIEST_ARENA_PIECE.get(), tag);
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
        buildArena(level, random, box);
    }

    private void buildArena(WorldGenLevel level, RandomSource random, BoundingBox box) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int x = -ARENA_RADIUS; x <= ARENA_RADIUS; x++) {
            for (int z = -ARENA_RADIUS; z <= ARENA_RADIUS; z++) {
                int distanceSquared = x * x + z * z;
                if (distanceSquared > ARENA_RADIUS * ARENA_RADIUS) {
                    continue;
                }

                int worldX = center.getX() + x;
                int worldZ = center.getZ() + z;
                if (!containsXZ(box, worldX, worldZ)) {
                    continue;
                }
                int groundY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, worldX, worldZ) - 1;
                for (int y = Math.min(groundY, center.getY()) + 1;
                     y <= Math.max(groundY, center.getY()) + 10; y++) {
                    pos.set(worldX, y, worldZ);
                    if (box.isInside(pos) && !level.getBlockState(pos).isAir()) {
                        place(level, pos, Blocks.AIR.defaultBlockState(), box);
                    }
                }
                for (int y = groundY + 1; y < center.getY(); y++) {
                    place(level, new BlockPos(worldX, y, worldZ), Blocks.DEEPSLATE_BRICKS.defaultBlockState(), box);
                }

                BlockState floor = floorBlock(distanceSquared, random);
                place(level, center.offset(x, 0, z), floor, box);
            }
        }

        buildBrokenRing(level, random, box);
        buildLowPillars(level, box);
        buildRitualDais(level, random, box);
        for (int x : new int[]{-2, 2}) {
            for (int z : new int[]{-2, 2}) {
                place(level, center.offset(x, 2, z), Blocks.SOUL_LANTERN.defaultBlockState(), box);
            }
        }
        clearEntrywayTerrain(level, box);
        buildEntryway(level, box);
    }

    private BlockState floorBlock(int distanceSquared, RandomSource random) {
        if (distanceSquared >= 784) {
            return random.nextInt(4) == 0
                    ? Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState()
                    : Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
        }
        if (distanceSquared >= 256) {
            return random.nextInt(5) == 0
                    ? Blocks.CRACKED_DEEPSLATE_BRICKS.defaultBlockState()
                    : Blocks.DEEPSLATE_BRICKS.defaultBlockState();
        }
        if (distanceSquared >= 100 && distanceSquared <= 144) {
            return random.nextInt(3) == 0
                    ? Blocks.RED_NETHER_BRICKS.defaultBlockState()
                    : Blocks.POLISHED_BLACKSTONE.defaultBlockState();
        }
        return random.nextInt(5) == 0
                ? Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState()
                : Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
    }

    private void buildBrokenRing(WorldGenLevel level, RandomSource random, BoundingBox box) {
        for (int x = -OUTER_RING_RADIUS; x <= OUTER_RING_RADIUS; x++) {
            for (int z = -OUTER_RING_RADIUS; z <= OUTER_RING_RADIUS; z++) {
                double distance = Math.sqrt(x * x + z * z);
                if (distance < OUTER_RING_RADIUS - 1.5D || distance > OUTER_RING_RADIUS + 0.5D) {
                    continue;
                }
                if ((Math.abs(x) < 3 && z < -OUTER_RING_RADIUS + 4)
                        || (Math.abs(x) < 3 && z > OUTER_RING_RADIUS - 4)
                        || (Math.abs(z) < 3 && x < -OUTER_RING_RADIUS + 4)
                        || (Math.abs(z) < 3 && x > OUTER_RING_RADIUS - 4)) {
                    continue;
                }
                if (!containsXZ(box, center.getX() + x, center.getZ() + z)) {
                    continue;
                }
                int height = 2 + random.nextInt(3);
                for (int y = 1; y <= height; y++) {
                    if (random.nextFloat() > 0.13F) {
                        place(level, center.offset(x, y, z), random.nextInt(5) == 0
                                ? Blocks.CRACKED_DEEPSLATE_BRICKS.defaultBlockState()
                                : Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(), box);
                    }
                }
                if (height >= 4 && random.nextBoolean()) {
                    place(level, center.offset(x, height + 1, z), Blocks.CHAIN.defaultBlockState(), box);
                }
            }
        }
    }

    private void buildLowPillars(WorldGenLevel level, BoundingBox box) {
        for (int[] offset : new int[][]{{-20, -20}, {20, -20}, {-20, 20}, {20, 20}}) {
            if (!containsXZ(box, center.getX() + offset[0], center.getZ() + offset[1])) {
                continue;
            }
            int height = 3 + Math.abs(offset[0] + offset[1]) % 3;
            for (int y = 1; y <= height; y++) {
                BlockState pillar = y == 1
                        ? Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState()
                        : (y % 2 == 0 ? Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState()
                        : Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState());
                place(level, center.offset(offset[0], y, offset[1]), pillar, box);
            }
            place(level, center.offset(offset[0], height + 1, offset[1]),
                    Blocks.SOUL_LANTERN.defaultBlockState(), box);
        }
    }

    private void buildRitualDais(WorldGenLevel level, RandomSource random, BoundingBox box) {
        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                if (x * x + z * z <= 10) {
                    place(level, center.offset(x, 1, z),
                            random.nextInt(4) == 0 ? Blocks.RED_NETHER_BRICKS.defaultBlockState()
                                    : Blocks.POLISHED_BLACKSTONE.defaultBlockState(), box);
                }
            }
        }
        place(level, center.above(2), ModBlocks.PRIEST_RITUAL.get().defaultBlockState(), box);
        for (int[] offset : new int[][]{{0, -5}, {5, 0}, {0, 5}}) {
            place(level, center.offset(offset[0], 1, offset[1]),
                    Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState(), box);
            place(level, center.offset(offset[0], 2, offset[1]),
                    Blocks.REDSTONE_TORCH.defaultBlockState(), box);
        }
    }

    private void buildEntryway(WorldGenLevel level, BoundingBox box) {
        for (int z = ENTRYWAY_START; z <= ENTRYWAY_END; z++) {
            for (int x = -1; x <= 1; x++) {
                place(level, center.offset(x, 0, z), Blocks.CRACKED_DEEPSLATE_BRICKS.defaultBlockState(), box);
                if (Math.abs(x) == 1 && z % 3 == 0) {
                    place(level, center.offset(x, 1, z),
                            Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(), box);
                }
            }
        }
    }

    private void clearEntrywayTerrain(WorldGenLevel level, BoundingBox box) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int z = ENTRYWAY_START; z <= ENTRYWAY_END; z++) {
            for (int x = -1; x <= 1; x++) {
                int worldX = center.getX() + x;
                int worldZ = center.getZ() + z;
                if (!containsXZ(box, worldX, worldZ)) {
                    continue;
                }
                int groundY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, worldX, worldZ) - 1;
                for (int y = Math.min(groundY, center.getY()) + 1;
                     y <= Math.max(groundY, center.getY()) + 5; y++) {
                    pos.set(worldX, y, worldZ);
                    if (box.isInside(pos) && !level.getBlockState(pos).isAir()) {
                        place(level, pos, Blocks.AIR.defaultBlockState(), box);
                    }
                }
                for (int y = groundY + 1; y < center.getY(); y++) {
                    place(level, new BlockPos(worldX, y, worldZ),
                            Blocks.DEEPSLATE_BRICKS.defaultBlockState(), box);
                }
            }
        }
    }

    private static boolean containsXZ(BoundingBox box, int x, int z) {
        return x >= box.minX() && x <= box.maxX() && z >= box.minZ() && z <= box.maxZ();
    }

    private static void place(WorldGenLevel level, BlockPos pos, BlockState state, BoundingBox box) {
        if (box.isInside(pos)) {
            level.setBlock(pos, state, 2);
        }
    }

    private static BoundingBox makeBoundingBox(BlockPos center) {
        return new BoundingBox(center.getX() - OUTER_RING_RADIUS - 2, center.getY() - 384,
                center.getZ() + ENTRYWAY_START - 1, center.getX() + OUTER_RING_RADIUS + 2,
                center.getY() + 384, center.getZ() + OUTER_RING_RADIUS + 2);
    }
}
