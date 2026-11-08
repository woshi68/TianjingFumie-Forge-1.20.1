package com.Woshi68.TianjingFumie.worldgen;

import com.Woshi68.TianjingFumie.entity.ModEntities;
import com.Woshi68.TianjingFumie.block.ModBlocks;
import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.material.FluidState;

public class HighPriestRuinFeature extends Feature<NoneFeatureConfiguration> {
    private static final int RADIUS = 16;
    private static final ThreadLocal<BoundingBox> ACTIVE_BOUNDS = new ThreadLocal<>();
    private static final Direction[] ALL_DIRECTIONS = {
            Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST
    };
    public HighPriestRuinFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        return generateAt(context.level(), context.origin(), context.random(), true);
    }

    public static boolean generateAt(WorldGenLevel level, BlockPos origin, RandomSource random,
                                     boolean requireSuitableSite) {
        return generateAt(level, origin, random, requireSuitableSite, null);
    }

    public static boolean generateAt(WorldGenLevel level, BlockPos origin, RandomSource random,
                                     boolean requireSuitableSite, BoundingBox bounds) {
        ACTIVE_BOUNDS.set(bounds);
        try {
            return generateAtInBounds(level, origin, random, requireSuitableSite);
        } finally {
            ACTIVE_BOUNDS.remove();
        }
    }

    private static boolean generateAtInBounds(WorldGenLevel level, BlockPos origin, RandomSource random,
                                              boolean requireSuitableSite) {
        int centerX = Math.floorDiv(origin.getX(), 16) * 16 + 8;
        int centerZ = Math.floorDiv(origin.getZ(), 16) * 16 + 8;
        BoundingBox bounds = ACTIVE_BOUNDS.get();
        int baseY = bounds == null
                ? level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, centerX, centerZ) - 1
                : origin.getY();
        BlockPos center = new BlockPos(centerX, baseY, centerZ);

        if (requireSuitableSite
                && (!level.getLevel().dimensionType().hasSkyLight() || !isSuitableSite(level, center))) {
            return false;
        }

        int damageLevel = random.nextInt(100) < 18 ? 0 : random.nextInt(100) < 46 ? 1 : 2;
        clearSite(level, center);
        corruptGround(level, center, random);
        buildCourtyard(level, center, random, damageLevel);
        addFirePits(level, center);
        buildOuterWall(level, center, random, damageLevel);
        buildTemple(level, center, random);
        buildSideChambers(level, center, random);
        ensureTempleEntrances(level, center);
        buildEntrance(level, center, random);
        placeLoot(level, center, random);
        return true;
    }

    private static boolean isSuitableSite(LevelReader level, BlockPos center) {
        FluidState fluid = level.getFluidState(center);
        if (!fluid.isEmpty() || !level.getBlockState(center).isFaceSturdy(level, center, Direction.UP)) {
            return false;
        }

        int minY = center.getY();
        int maxY = center.getY();
        for (int x = -21; x <= 21; x += 4) {
            for (int z = -21; z <= 21; z += 4) {
                int groundY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG,
                        center.getX() + x, center.getZ() + z) - 1;
                minY = Math.min(minY, groundY);
                maxY = Math.max(maxY, groundY);
                if (maxY - minY > 4) {
                    return false;
                }
            }
        }
        return true;
    }

    private static void clearSite(WorldGenLevel level, BlockPos center) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int x = -RADIUS; x <= RADIUS; x++) {
            for (int z = -RADIUS; z <= RADIUS; z++) {
                if (!isColumnInBounds(center.getX() + x, center.getZ() + z)) {
                    continue;
                }
                int groundY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG,
                        center.getX() + x, center.getZ() + z) - 1;
                for (int y = center.getY() + 1; y <= center.getY() + 24; y++) {
                    pos.set(center.getX() + x, y, center.getZ() + z);
                    if (!level.getBlockState(pos).isAir()) {
                        setBlock(level, pos, Blocks.AIR.defaultBlockState(), 2);
                    }
                }
                for (int y = groundY + 1; y < center.getY(); y++) {
                    pos.set(center.getX() + x, y, center.getZ() + z);
                    setBlock(level, pos, Blocks.DIRT.defaultBlockState(), 2);
                }
            }
        }

        for (int x = -21; x <= 21; x++) {
            for (int z = -21; z <= 21; z++) {
                if (Math.abs(x) <= RADIUS && Math.abs(z) <= RADIUS) {
                    continue;
                }
                if (!isColumnInBounds(center.getX() + x, center.getZ() + z)) {
                    continue;
                }
                int groundY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG,
                        center.getX() + x, center.getZ() + z) - 1;
                for (int y = groundY + 1; y <= groundY + 18; y++) {
                    pos.set(center.getX() + x, y, center.getZ() + z);
                    if (!level.getBlockState(pos).isAir()) {
                        setBlock(level, pos, Blocks.AIR.defaultBlockState(), 2);
                    }
                }
            }
        }
    }

    private static void corruptGround(WorldGenLevel level, BlockPos center, RandomSource random) {
        for (int x = -21; x <= 21; x++) {
            for (int z = -21; z <= 21; z++) {
                int distanceSquared = x * x + z * z;
                if (distanceSquared < 17 * 17 || distanceSquared > 21 * 21 || random.nextFloat() > 0.62F) {
                    continue;
                }
                if (!isColumnInBounds(center.getX() + x, center.getZ() + z)) {
                    continue;
                }
                int groundY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG,
                        center.getX() + x, center.getZ() + z) - 1;
                BlockPos surface = new BlockPos(center.getX() + x, groundY, center.getZ() + z);
                if (!level.getFluidState(surface).isEmpty()) {
                    continue;
                }
                setBlock(level, surface, random.nextInt(5) == 0
                        ? Blocks.MAGMA_BLOCK.defaultBlockState()
                        : random.nextBoolean() ? Blocks.NETHERRACK.defaultBlockState()
                        : Blocks.BLACKSTONE.defaultBlockState(), 2);
            }
        }

    }

    private static void addFirePits(WorldGenLevel level, BlockPos center) {
        int[][] lanterns = {{-13, -13}, {13, -13}, {-13, 13}, {13, 13}};
        for (int[] offset : lanterns) {
            BlockPos firePos = center.offset(offset[0], 1, offset[1]);
            setBlock(level, firePos.below(), Blocks.BLACKSTONE.defaultBlockState(), 2);
            setBlock(level, firePos, Blocks.SOUL_LANTERN.defaultBlockState(), 2);
        }
    }

    private static void buildCourtyard(WorldGenLevel level, BlockPos center, RandomSource random, int damageLevel) {
        float missingFloorChance = damageLevel * 0.025F;
        for (int x = -RADIUS; x <= RADIUS; x++) {
            for (int z = -RADIUS; z <= RADIUS; z++) {
                setBlock(level, center.offset(x, 0, z), random.nextFloat() < missingFloorChance
                        ? Blocks.CRACKED_DEEPSLATE_BRICKS.defaultBlockState() : randomBrick(random), 2);
            }
        }
    }

    private static void buildOuterWall(WorldGenLevel level, BlockPos center, RandomSource random, int damageLevel) {
        int wallHeight = 5 - damageLevel;
        for (int offset = -RADIUS; offset <= RADIUS; offset++) {
            for (int y = 1; y <= wallHeight; y++) {
                boolean damaged = damageLevel == 2 && y > 1 && random.nextFloat() < 0.08F;
                if (!damaged) {
                    if (!(y <= 3 && Math.abs(offset) <= 1)) {
                        setBlock(level, center.offset(offset, y, -RADIUS), randomBrick(random), 2);
                    }
                    setBlock(level, center.offset(offset, y, RADIUS), randomBrick(random), 2);
                    setBlock(level, center.offset(-RADIUS, y, offset), randomBrick(random), 2);
                    setBlock(level, center.offset(RADIUS, y, offset), randomBrick(random), 2);
                }
            }
        }

        for (int y = 1; y <= 7; y++) {
            setBlock(level, center.offset(-2, y, -RADIUS), Blocks.CHISELED_STONE_BRICKS.defaultBlockState(), 2);
            setBlock(level, center.offset(2, y, -RADIUS), Blocks.CHISELED_STONE_BRICKS.defaultBlockState(), 2);
        }
        for (int x = -2; x <= 2; x++) {
            setBlock(level, center.offset(x, 7, -RADIUS), Blocks.STONE_BRICK_SLAB.defaultBlockState(), 2);
        }
        for (int x = -1; x <= 1; x++) {
            for (int y = 1; y <= 4; y++) {
                setBlock(level, center.offset(x, y, -RADIUS), Blocks.AIR.defaultBlockState(), 2);
            }
        }

        for (int offset = -RADIUS + 2; offset < RADIUS; offset += 4) {
            for (int y = 1; y <= 3; y++) {
                setBlock(level, center.offset(offset, y, -RADIUS), Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(), 2);
                setBlock(level, center.offset(offset, y, RADIUS), Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(), 2);
                setBlock(level, center.offset(-RADIUS, y, offset), Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(), 2);
                setBlock(level, center.offset(RADIUS, y, offset), Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState(), 2);
            }
            if (Math.abs(offset) > 2) {
                setBlock(level, center.offset(offset, wallHeight + 1, -RADIUS), Blocks.STONE_BRICK_WALL.defaultBlockState(), 2);
                setBlock(level, center.offset(offset, wallHeight + 1, RADIUS), Blocks.STONE_BRICK_WALL.defaultBlockState(), 2);
                setBlock(level, center.offset(-RADIUS, wallHeight + 1, offset), Blocks.STONE_BRICK_WALL.defaultBlockState(), 2);
                setBlock(level, center.offset(RADIUS, wallHeight + 1, offset), Blocks.STONE_BRICK_WALL.defaultBlockState(), 2);
            }
        }
        for (int offset = -1; offset <= 1; offset++) {
            for (int y = 1; y <= 4; y++) {
                setBlock(level, center.offset(offset, y, -RADIUS), Blocks.AIR.defaultBlockState(), 2);
                setBlock(level, center.offset(offset, y, RADIUS), Blocks.AIR.defaultBlockState(), 2);
                setBlock(level, center.offset(-RADIUS, y, offset), Blocks.AIR.defaultBlockState(), 2);
                setBlock(level, center.offset(RADIUS, y, offset), Blocks.AIR.defaultBlockState(), 2);
            }
        }
    }

    private static void buildTemple(WorldGenLevel level, BlockPos center, RandomSource random) {
        buildRoom(level, center, 6, 6, ALL_DIRECTIONS, random);
        for (int x : new int[]{-6, 6}) {
            for (int z : new int[]{-6, 6}) {
                for (int y = 1; y <= 7; y++) {
                    setBlock(level, center.offset(x, y, z), Blocks.CHISELED_STONE_BRICKS.defaultBlockState(), 2);
                }
            }
        }
        for (int radius = 5, y = 8; radius >= 2; radius--, y++) {
            for (int x = -radius; x <= radius; x++) {
                for (int z = -radius; z <= radius; z++) {
                    if (Math.abs(x) == radius || Math.abs(z) == radius) {
                        setBlock(level, center.offset(x, y, z), radius % 2 == 0
                                ? Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState()
                                : Blocks.RED_NETHER_BRICKS.defaultBlockState(), 2);
                    }
                }
            }
        }
        setBlock(level, center.above(12), Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState(), 2);

        for (int x : new int[]{-6, 6}) {
            for (int z : new int[]{-6, 6}) {
                setBlock(level, center.offset(x, 4, z), Blocks.RED_NETHER_BRICKS.defaultBlockState(), 2);
                setBlock(level, center.offset(x, 5, z), Blocks.RED_NETHER_BRICKS.defaultBlockState(), 2);
                setBlock(level, center.offset(x, 6, z), Blocks.CHISELED_POLISHED_BLACKSTONE.defaultBlockState(), 2);
            }
        }
        buildAltar(level, center, random);
        setBlock(level, center.above(), ModBlocks.RITE_VAULT.get().defaultBlockState(), 2);
        addTempleDecorations(level, center);
    }

    private static void addTempleDecorations(WorldGenLevel level, BlockPos center) {
        for (int[] offset : new int[][]{{-3, -3}, {3, -3}, {-3, 3}, {3, 3}}) {
            setBlock(level, center.offset(offset[0], 1, offset[1]), Blocks.SOUL_SOIL.defaultBlockState(), 2);
            setBlock(level, center.offset(offset[0], 2, offset[1]), Blocks.SOUL_LANTERN.defaultBlockState(), 2);
        }
        setBlock(level, center.offset(-4, 3, -6), Blocks.SOUL_LANTERN.defaultBlockState(), 2);
        setBlock(level, center.offset(4, 3, -6), Blocks.SOUL_LANTERN.defaultBlockState(), 2);
        setBlock(level, center.offset(-4, 3, 6), Blocks.SOUL_LANTERN.defaultBlockState(), 2);
        setBlock(level, center.offset(4, 3, 6), Blocks.SOUL_LANTERN.defaultBlockState(), 2);
        setBlock(level, center.offset(-6, 3, -4), Blocks.SOUL_LANTERN.defaultBlockState(), 2);
        setBlock(level, center.offset(-6, 3, 4), Blocks.SOUL_LANTERN.defaultBlockState(), 2);
        setBlock(level, center.offset(6, 3, -4), Blocks.SOUL_LANTERN.defaultBlockState(), 2);
        setBlock(level, center.offset(6, 3, 4), Blocks.SOUL_LANTERN.defaultBlockState(), 2);
    }

    private static void buildSideChambers(WorldGenLevel level, BlockPos center, RandomSource random) {
        buildRoom(level, center.offset(0, 0, -10), 4, 6,
                new Direction[]{Direction.NORTH, Direction.SOUTH}, random);
        buildRoom(level, center.offset(0, 0, 10), 4, 6,
                new Direction[]{Direction.NORTH, Direction.SOUTH}, random);
        buildRoom(level, center.offset(-10, 0, 0), 4, 6,
                new Direction[]{Direction.EAST, Direction.WEST}, random);
        buildRoom(level, center.offset(10, 0, 0), 4, 6,
                new Direction[]{Direction.EAST, Direction.WEST}, random);

        placeSpawner(level, center.offset(0, 1, -10), ModEntities.POLLUTER.get(), random);
        placeSpawner(level, center.offset(0, 1, 10), ModEntities.PROTECTOR.get(), random);
        placeSpawner(level, center.offset(-10, 1, 0), ModEntities.TURID_SPIRIT.get(), random);
        placeSpawner(level, center.offset(10, 1, 0), ModEntities.POLLUTER.get(), random);
    }

    private static void ensureTempleEntrances(WorldGenLevel level, BlockPos center) {
        for (int offset = -1; offset <= 1; offset++) {
            for (int y = 1; y <= 3; y++) {
                for (int distance : new int[]{6, 14}) {
                    setBlock(level, center.offset(offset, y, -distance), Blocks.AIR.defaultBlockState(), 2);
                    setBlock(level, center.offset(offset, y, distance), Blocks.AIR.defaultBlockState(), 2);
                    setBlock(level, center.offset(-distance, y, offset), Blocks.AIR.defaultBlockState(), 2);
                    setBlock(level, center.offset(distance, y, offset), Blocks.AIR.defaultBlockState(), 2);
                }
            }
        }
    }

    private static void buildRoom(WorldGenLevel level, BlockPos roomCenter, int halfWidth, int wallHeight,
                                  Direction[] entrances, RandomSource random) {
        for (int x = -halfWidth; x <= halfWidth; x++) {
            for (int z = -halfWidth; z <= halfWidth; z++) {
                if (Math.abs(x) != halfWidth && Math.abs(z) != halfWidth) {
                    continue;
                }
                for (int y = 1; y <= wallHeight; y++) {
                    if (y <= 2 && isEntrance(x, z, halfWidth, entrances)) {
                        continue;
                    }
                    setBlock(level, roomCenter.offset(x, y, z), randomBrick(random), 2);
                }
            }
        }

        int roofY = wallHeight + 1;
        for (int x = -halfWidth; x <= halfWidth; x++) {
            for (int z = -halfWidth; z <= halfWidth; z++) {
                setBlock(level, roomCenter.offset(x, roofY, z),
                        random.nextInt(5) == 0 ? Blocks.CRACKED_STONE_BRICKS.defaultBlockState()
                                : Blocks.STONE_BRICKS.defaultBlockState(), 2);
            }
        }
    }

    private static boolean isEntrance(int x, int z, int halfWidth, Direction[] entrances) {
        for (Direction entrance : entrances) {
            boolean inOpening = switch (entrance) {
                case NORTH -> z == -halfWidth && Math.abs(x) <= 1;
                case SOUTH -> z == halfWidth && Math.abs(x) <= 1;
                case EAST -> x == halfWidth && Math.abs(z) <= 1;
                case WEST -> x == -halfWidth && Math.abs(z) <= 1;
                default -> false;
            };
            if (inOpening) {
                return true;
            }
        }
        return false;
    }

    private static void buildEntrance(WorldGenLevel level, BlockPos center, RandomSource random) {
        for (int z = -RADIUS + 1; z < -6; z++) {
            for (int x = -1; x <= 1; x++) {
                if (random.nextFloat() > 0.08F) {
                    setBlock(level, center.offset(x, 0, z), Blocks.MOSSY_STONE_BRICKS.defaultBlockState(), 2);
                }
            }
        }
        for (int x : new int[]{-4, 4}) {
            for (int y = 1; y <= 4; y++) {
                setBlock(level, center.offset(x, y, -RADIUS), Blocks.CHISELED_STONE_BRICKS.defaultBlockState(), 2);
            }
        }
    }

    private static net.minecraft.world.level.block.state.BlockState randomBrick(RandomSource random) {
        return switch (random.nextInt(16)) {
            case 0, 1 -> Blocks.CRACKED_STONE_BRICKS.defaultBlockState();
            case 2, 3 -> Blocks.MOSSY_STONE_BRICKS.defaultBlockState();
            case 4 -> Blocks.MOSSY_COBBLESTONE.defaultBlockState();
            case 5 -> Blocks.POLISHED_ANDESITE.defaultBlockState();
            case 6, 7 -> Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
            case 8 -> Blocks.RED_NETHER_BRICKS.defaultBlockState();
            default -> Blocks.STONE_BRICKS.defaultBlockState();
        };
    }

    private static void buildAltar(WorldGenLevel level, BlockPos center, RandomSource random) {
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-2, 0, -2), center.offset(2, 0, 2))) {
            if (Math.abs(pos.getX() - center.getX()) == 2 || Math.abs(pos.getZ() - center.getZ()) == 2) {
                setBlock(level, pos, randomBrick(random), 2);
            }
        }
    }

    private static void placeLoot(WorldGenLevel level, BlockPos center, RandomSource random) {
        BlockPos[] chestPositions = {
                center.offset(random.nextBoolean() ? -2 : 2, 1, -11),
                center.offset(random.nextBoolean() ? -2 : 2, 1, 11),
                center.offset(-11, 1, random.nextBoolean() ? -2 : 2),
                center.offset(11, 1, random.nextBoolean() ? -2 : 2),
                center.offset(random.nextBoolean() ? -4 : 4, 1, random.nextBoolean() ? -4 : 4)
        };
        int chestCount = 3 + random.nextInt(3);
        for (int i = 0; i < chestCount; i++) {
            fillChest(level, chestPositions[i], random);
        }
    }

    private static void fillChest(WorldGenLevel level, BlockPos chestPos, RandomSource random) {
        if (!isInBounds(chestPos)) {
            return;
        }
        setBlock(level, chestPos, Blocks.CHEST.defaultBlockState(), 2);
        if (!(level.getBlockEntity(chestPos) instanceof RandomizableContainerBlockEntity chest)) {
            return;
        }

        int itemCount = 5 + random.nextInt(5);
        for (int i = 0; i < itemCount; i++) {
            int slot = random.nextInt(chest.getContainerSize());
            while (!chest.getItem(slot).isEmpty()) {
                slot = random.nextInt(chest.getContainerSize());
            }
            Item item = rollLoot(random);
            int maxStack = new ItemStack(item).getMaxStackSize();
            int count = 1 + random.nextInt(Math.min(maxStack, maxLootStack(item)));
            if (chest.getItem(slot).isEmpty()) {
                chest.setItem(slot, new ItemStack(item, count));
            }
        }
        chest.setChanged();
    }

    private static Item rollLoot(RandomSource random) {
        int roll = random.nextInt(100);
        if (roll < 5) {
            return random.nextBoolean() ? Items.ENCHANTED_GOLDEN_APPLE : Items.NETHERITE_INGOT;
        }
        if (roll < 18) {
            return random.nextBoolean() ? Items.NETHERITE_SCRAP : Items.DIAMOND_BLOCK;
        }
        if (roll < 48) {
            return switch (random.nextInt(4)) {
                case 0 -> Items.DIAMOND;
                case 1 -> Items.GOLDEN_APPLE;
                case 2 -> Items.EXPERIENCE_BOTTLE;
                default -> ModItems.HEAVEN_REALM_FRAGMENT.get();
            };
        }
        return switch (random.nextInt(5)) {
            case 0 -> Items.IRON_INGOT;
            case 1 -> Items.GOLD_INGOT;
            case 2 -> Items.EMERALD;
            case 3 -> Items.GOLDEN_APPLE;
            default -> Items.DIAMOND;
        };
    }

    private static int maxLootStack(Item item) {
        if (item == Items.NETHERITE_INGOT || item == Items.ENCHANTED_GOLDEN_APPLE
                || item == Items.DIAMOND_BLOCK || item == Items.NETHERITE_SCRAP
                || item == ModItems.HEAVEN_REALM_FRAGMENT.get()) {
            return 1;
        }
        if (item == Items.DIAMOND || item == Items.GOLDEN_APPLE) {
            return 3;
        }
        return 6;
    }

    private static void placeSpawner(WorldGenLevel level, BlockPos spawnerPos,
                                     EntityType<? extends Mob> entityType, RandomSource random) {
        if (!isInBounds(spawnerPos)) {
            return;
        }
        setBlock(level, spawnerPos, Blocks.SPAWNER.defaultBlockState(), 2);
        BlockEntity blockEntity = level.getBlockEntity(spawnerPos);
        if (blockEntity instanceof SpawnerBlockEntity spawner) {
            spawner.setEntityId(entityType, random);
            net.minecraft.nbt.CompoundTag spawnerData =
                    spawner.getSpawner().save(new net.minecraft.nbt.CompoundTag());
            spawnerData.putShort("SpawnCount", (short) 2);
            spawnerData.putShort("MaxNearbyEntities", (short) 4);
            spawnerData.putShort("MinSpawnDelay", (short) 400);
            spawnerData.putShort("MaxSpawnDelay", (short) 900);
            spawnerData.putShort("SpawnRange", (short) 4);
            spawner.getSpawner().load(null, spawnerPos, spawnerData);
            spawner.setChanged();
        }
    }

    private static void setBlock(WorldGenLevel level, BlockPos pos,
                                 net.minecraft.world.level.block.state.BlockState state, int flags) {
        if (isInBounds(pos)) {
            level.setBlock(pos, state, flags);
        }
    }

    private static boolean isInBounds(BlockPos pos) {
        BoundingBox bounds = ACTIVE_BOUNDS.get();
        return bounds == null || bounds.isInside(pos);
    }

    private static boolean isColumnInBounds(int x, int z) {
        BoundingBox bounds = ACTIVE_BOUNDS.get();
        return bounds == null || (x >= bounds.minX() && x <= bounds.maxX()
                && z >= bounds.minZ() && z <= bounds.maxZ());
    }
}
