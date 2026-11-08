package com.Woshi68.TianjingFumie.block;

import com.Woshi68.TianjingFumie.entity.boss.DevourerBoss;
import com.Woshi68.TianjingFumie.block.blockentity.HeavenAltarBlockEntity;
import com.Woshi68.TianjingFumie.entity.ModEntities;
import com.Woshi68.TianjingFumie.entity.ModBlockEntities;
import com.Woshi68.TianjingFumie.event.ArenaBuildTickEvent;
import com.Woshi68.TianjingFumie.item.ModItems;
import com.Woshi68.TianjingFumie.network.PacketHandler;
import com.Woshi68.TianjingFumie.network.SealReleaseShakePacket;
import com.Woshi68.TianjingFumie.util.PlayerSealData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.RegistryObject;

import javax.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class HeavenAltarBlock extends Block implements EntityBlock {
    public static final BooleanProperty ACTIVATED = BooleanProperty.create("activated");
    public static final int ACTIVE_TICK = 160;

    public static class RitualConfig {
        List<Vec3i> patternOffset;
        Block requiredBlock;
        RegistryObject<Item> consumeItemRo;
        Item vanillaConsumeItem;
        String tooltipKey;

        public RitualConfig(List<Vec3i> offset, Block block, RegistryObject<Item> consumeRo, String langKey) {
            this.patternOffset = offset;
            this.requiredBlock = block;
            this.consumeItemRo = consumeRo;
            this.vanillaConsumeItem = null;
            this.tooltipKey = langKey;
        }

        public RitualConfig(List<Vec3i> offset, Block block, Item vanillaItem, String langKey) {
            this.patternOffset = offset;
            this.requiredBlock = block;
            this.consumeItemRo = null;
            this.vanillaConsumeItem = vanillaItem;
            this.tooltipKey = langKey;
        }

        public Item getConsumeItem() {
            if (consumeItemRo != null) {
                return consumeItemRo.get();
            }
            return vanillaConsumeItem;
        }

        public List<Vec3i> getPatternOffsets() {
            return patternOffset;
        }
    }

    public static final RitualConfig LAYER_1 = new RitualConfig(
            List.of(
                    new Vec3i(-2, 1, 0),
                    new Vec3i(2, 1, 0),
                    new Vec3i(0, 1, -2),
                    new Vec3i(0, 1, 2)
            ),
            net.minecraft.world.level.block.Blocks.GOLD_BLOCK,
            net.minecraft.world.item.Items.DIAMOND_BLOCK,
            "tooltip.tianjingfumie_mod.ritual_layer1_tip"
    );

    public static final RitualConfig LAYER_2 = new RitualConfig(
            List.of(
                    new Vec3i(-3, 1, 0),
                    new Vec3i(3, 1, 0),
                    new Vec3i(0, 1, -3),
                    new Vec3i(0, 1, 3),
                    new Vec3i(-2, 1, -2),
                    new Vec3i(2, 1, 2)
            ),
            net.minecraft.world.level.block.Blocks.GOLD_BLOCK,
            ModItems.DEVOURER_REMAINS,
            "tooltip.tianjingfumie_mod.ritual_layer2_tip"
    );

    public static final RitualConfig LAYER_3 = new RitualConfig(
            List.of(
                    new Vec3i(-3, 1, 0),
                    new Vec3i(3, 1, 0),
                    new Vec3i(0, 1, -3),
                    new Vec3i(0, 1, 3),
                    new Vec3i(-2, 1, -2),
                    new Vec3i(2, 1, 2),
                    new Vec3i(-2, 1, 2),
                    new Vec3i(2, 1, -2)
            ),
            net.minecraft.world.level.block.Blocks.GOLD_BLOCK,
            net.minecraft.world.item.Items.DRAGON_EGG,
            "tooltip.tianjingfumie_mod.ritual_layer3_tip"
    );

    public static RitualConfig getRitualByLayer(int layer) {
        return switch (layer) {
            case 0 -> LAYER_1;
            case 1 -> LAYER_2;
            case 2 -> LAYER_3;
            default -> null;
        };
    }

    public HeavenAltarBlock(Properties props) {
        super(props);
        this.registerDefaultState(this.stateDefinition.any().setValue(ACTIVATED, false));
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new HeavenAltarBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide || type != ModBlockEntities.HEAVEN_ALTAR_BE.get()) {
            return null;
        }
        return (tickLevel, pos, blockState, blockEntity) -> {
            if (blockEntity instanceof HeavenAltarBlockEntity) {
                HeavenAltarBlockEntity.serverTick(tickLevel, pos, blockState);
            }
        };
    }

    private void clearArenaEntities(ServerLevel level, int cx, int cy, int cz, int radius, int maxY) {
        double radiusSquared = (double) radius * radius;
        for (Entity e : level.getAllEntities()) {
            if (e instanceof Player) continue;
            double dx = e.getX() - (cx + 0.5D);
            double dz = e.getZ() - (cz + 0.5D);
            if (dx * dx + dz * dz <= radiusSquared
                    && e.getY() >= cy - 10 && e.getY() <= maxY) {
                e.discard();
            }
        }
    }

    private void spawnDevourerArena(Level level, BlockPos altarPos, Player summoner, float facingYaw) {
        int facingQuarterTurns = Math.floorMod(Math.round(facingYaw / 90.0F), 4);
        int forwardX = switch (facingQuarterTurns) {
            case 1 -> -100;
            case 3 -> 100;
            default -> 0;
        };
        int forwardZ = switch (facingQuarterTurns) {
            case 0 -> 100;
            case 2 -> -100;
            default -> 0;
        };
        BlockPos rawCenter = altarPos.offset(forwardX, 100, forwardZ);
        BlockPos arenaCenter = rawCenter;

        while (arenaCenter.getY() > level.getMinBuildHeight()
                && level.getBlockState(arenaCenter).isAir()) {
            arenaCenter = arenaCenter.below();
        }

        arenaCenter = arenaCenter.above();

        int centerX = arenaCenter.getX();
        int centerY = arenaCenter.getY();
        int centerZ = arenaCenter.getZ();
        int arenaRadius = 54;
        int clearYMax = Math.min(level.getMaxBuildHeight() - 1, centerY + 48);
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            emitArenaArrival(serverLevel, arenaCenter);
            clearArenaEntities(serverLevel, centerX, centerY, centerZ, arenaRadius, clearYMax);
            ArenaBuildTickEvent.queueArenaClear(serverLevel, arenaCenter,
                    arenaRadius, centerY, clearYMax);
        }

        BlockState corruption = com.Woshi68.TianjingFumie.block.ModBlocks.CORRUPT_CLOUD_BLOCK
                .get().defaultBlockState();
        BlockState blackstone = Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
        BlockState crackedBlackstone = Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
        BlockState cryingObsidian = Blocks.CRYING_OBSIDIAN.defaultBlockState();
        BlockState deepslate = Blocks.POLISHED_DEEPSLATE.defaultBlockState();
        BlockState deepslateTiles = Blocks.DEEPSLATE_TILES.defaultBlockState();
        BlockState glowstone = Blocks.GLOWSTONE.defaultBlockState();
        BlockState seaLantern = Blocks.SEA_LANTERN.defaultBlockState();
        Map<BlockPos, BlockState> arenaBlocks = new LinkedHashMap<>();

        for (int dx = -arenaRadius; dx <= arenaRadius; dx++) {
            for (int dz = -arenaRadius; dz <= arenaRadius; dz++) {
                if (dx * dx + dz * dz <= arenaRadius * arenaRadius) {
                    arenaBlocks.put(new BlockPos(centerX + dx, centerY, centerZ + dz), corruption);
                }
            }
        }

        putArenaRing(arenaBlocks, centerX, centerY, centerZ, 51, 54, blackstone);
        putArenaRing(arenaBlocks, centerX, centerY, centerZ, 38, 40, crackedBlackstone);
        putArenaRing(arenaBlocks, centerX, centerY, centerZ, 27, 29, cryingObsidian);
        putArenaRing(arenaBlocks, centerX, centerY, centerZ, 17, 18, deepslate);
        putArenaRing(arenaBlocks, centerX, centerY, centerZ, 8, 10, deepslateTiles);
        putArenaRing(arenaBlocks, centerX, centerY, centerZ, 4, 5, cryingObsidian);
        addArenaDais(arenaBlocks, centerX, centerY, centerZ, blackstone, deepslateTiles,
                cryingObsidian, seaLantern);

        for (int angle = 0; angle < 360; angle += 45) {
            double radians = Math.toRadians(angle);
            double xDirection = Math.cos(radians);
            double zDirection = Math.sin(radians);
            for (int radius = 11; radius <= 50; radius++) {
                int x = centerX + (int) Math.round(xDirection * radius);
                int z = centerZ + (int) Math.round(zDirection * radius);
                arenaBlocks.put(new BlockPos(x, centerY, z), radius % 4 == 0 ? blackstone : cryingObsidian);
            }
            addArenaObelisk(arenaBlocks, centerX + (int) Math.round(xDirection * 35),
                    centerY, centerZ + (int) Math.round(zDirection * 35),
                    blackstone, crackedBlackstone, cryingObsidian, seaLantern);
            addArenaRuneAltar(arenaBlocks, centerX + (int) Math.round(xDirection * 22),
                    centerY, centerZ + (int) Math.round(zDirection * 22),
                    deepslate, deepslateTiles, cryingObsidian, glowstone);
        }

        for (int angle = 0; angle < 360; angle += 90) {
            double radians = Math.toRadians(angle);
            addArenaSpire(arenaBlocks, centerX + (int) Math.round(Math.cos(radians) * 47),
                    centerY, centerZ + (int) Math.round(Math.sin(radians) * 47),
                    12, blackstone, crackedBlackstone, cryingObsidian, seaLantern);
        }

        addArenaRuinWall(arenaBlocks, centerX, centerY, centerZ,
                blackstone, crackedBlackstone, cryingObsidian, seaLantern);

        for (int angle = 0; angle < 360; angle += 15) {
            double radians = Math.toRadians(angle);
            int x = centerX + (int) Math.round(Math.cos(radians) * 28);
            int z = centerZ + (int) Math.round(Math.sin(radians) * 28);
            arenaBlocks.put(new BlockPos(x, centerY, z), glowstone);
        }
        for (int direction = 0; direction < 4; direction++) {
            addArenaGate(arenaBlocks, centerX, centerY, centerZ, direction,
                    blackstone, crackedBlackstone, cryingObsidian, glowstone);
        }

        BlockPos finalArenaCenter = arenaCenter;
        Map<BlockPos, BlockState> orientedArenaBlocks =
                rotateArenaBlocks(arenaBlocks, finalArenaCenter, facingQuarterTurns);
        ArenaBuildTickEvent.queueArenaBuild(level, orientedArenaBlocks, finalArenaCenter,
                () -> spawnDevourerBoss(level, finalArenaCenter, summoner));

        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            Component bossMsg = Component.literal("吞噬者竞技场正在虚空中显现")
                    .withStyle(style -> style.withColor(TextColor.parseColor("#9C20D4")));
            for (ServerPlayer player : serverLevel.players()) {
                player.sendSystemMessage(bossMsg);
            }
        }
    }

    private Map<BlockPos, BlockState> rotateArenaBlocks(Map<BlockPos, BlockState> blocks,
                                                         BlockPos center, int facingQuarterTurns) {
        int quarterTurns = (facingQuarterTurns + 1) % 4;
        Map<BlockPos, BlockState> rotatedBlocks = new LinkedHashMap<>();
        for (Map.Entry<BlockPos, BlockState> entry : blocks.entrySet()) {
            BlockPos pos = entry.getKey();
            int dx = pos.getX() - center.getX();
            int dz = pos.getZ() - center.getZ();
            int rotatedX = switch (quarterTurns) {
                case 1 -> center.getX() - dz;
                case 2 -> center.getX() - dx;
                case 3 -> center.getX() + dz;
                default -> center.getX() + dx;
            };
            int rotatedZ = switch (quarterTurns) {
                case 1 -> center.getZ() + dx;
                case 2 -> center.getZ() - dz;
                case 3 -> center.getZ() - dx;
                default -> center.getZ() + dz;
            };
            rotatedBlocks.put(new BlockPos(rotatedX, pos.getY(), rotatedZ), entry.getValue());
        }
        return rotatedBlocks;
    }

    private void addArenaRuneAltar(Map<BlockPos, BlockState> blocks, int x, int y, int z,
                                   BlockState base, BlockState trim, BlockState rune, BlockState light) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                BlockState state = dx == 0 && dz == 0 ? base : trim;
                blocks.put(new BlockPos(x + dx, y, z + dz), state);
            }
        }
        blocks.put(new BlockPos(x + 1, y + 1, z), rune);
        blocks.put(new BlockPos(x - 1, y + 1, z), rune);
        blocks.put(new BlockPos(x, y + 1, z + 1), rune);
        blocks.put(new BlockPos(x, y + 1, z - 1), rune);
        blocks.put(new BlockPos(x, y + 1, z), light);
    }

    private void beginDevourerRelease(ServerLevel level, BlockPos altarPos, Player summoner) {
        BlockPos releasePos = altarPos.immutable();
        emitSealRing(level, releasePos, 3.0D, 0.3D, 36, ParticleTypes.REVERSE_PORTAL);
        emitSealRing(level, releasePos, 5.0D, 0.15D, 48, ParticleTypes.SOUL);
        level.sendParticles(ParticleTypes.WITCH,
                releasePos.getX() + 0.5D, releasePos.getY() + 1.0D, releasePos.getZ() + 0.5D,
                45, 1.2D, 0.8D, 1.2D, 0.02D);
        level.playSound(null, releasePos, SoundEvents.RESPAWN_ANCHOR_CHARGE,
                SoundSource.BLOCKS, 2.0F, 0.55F);
        sendReleaseShake(level, releasePos, 24, 0.35F);

        ArenaBuildTickEvent.schedule(level, 30, () -> {
            emitSealRing(level, releasePos, 8.0D, 0.25D, 72, ParticleTypes.REVERSE_PORTAL);
            emitSealRing(level, releasePos, 11.0D, 0.25D, 72, ParticleTypes.SOUL);
            for (int i = 0; i < 8; i++) {
                double angle = Math.PI * 2.0D * i / 8.0D;
                double x = releasePos.getX() + 0.5D + Math.cos(angle) * 4.0D;
                double z = releasePos.getZ() + 0.5D + Math.sin(angle) * 4.0D;
                level.sendParticles(ParticleTypes.END_ROD, x, releasePos.getY() + 1.0D, z,
                        18, 0.08D, 1.5D, 0.08D, 0.06D);
            }
            level.playSound(null, releasePos, SoundEvents.RESPAWN_ANCHOR_CHARGE,
                    SoundSource.BLOCKS, 3.0F, 0.8F);
            sendReleaseShake(level, releasePos, 30, 0.8F);
        });

        ArenaBuildTickEvent.schedule(level, 68, () -> {
            level.sendParticles(ParticleTypes.EXPLOSION_EMITTER,
                    releasePos.getX() + 0.5D, releasePos.getY() + 1.0D, releasePos.getZ() + 0.5D,
                    1, 0.0D, 0.0D, 0.0D, 0.0D);
            level.sendParticles(ParticleTypes.FLASH,
                    releasePos.getX() + 0.5D, releasePos.getY() + 1.0D, releasePos.getZ() + 0.5D,
                    1, 0.0D, 0.0D, 0.0D, 0.0D);
            level.sendParticles(ParticleTypes.SOUL,
                    releasePos.getX() + 0.5D, releasePos.getY() + 1.0D, releasePos.getZ() + 0.5D,
                    180, 4.0D, 2.5D, 4.0D, 0.24D);
            emitSealRing(level, releasePos, 14.0D, 0.1D, 96, ParticleTypes.REVERSE_PORTAL);
            level.playSound(null, releasePos, SoundEvents.GENERIC_EXPLODE,
                    SoundSource.BLOCKS, 5.0F, 0.65F);
            sendReleaseShake(level, releasePos, 42, 7.0F);
            completeSealUnlock(summoner);
        });

        float facingYaw = summoner.getYRot();
        ArenaBuildTickEvent.schedule(level, 112,
                () -> spawnDevourerArena(level, altarPos, summoner, facingYaw));
    }

    private void completeSealUnlock(Player player) {
        PlayerSealData.unlockOneLayer(player);
        int unlockedLayer = PlayerSealData.getSealLayer(player);
        if (player instanceof ServerPlayer serverPlayer) {
            switch (unlockedLayer) {
                case 1 -> PlayerSealData.grantAdvancement(serverPlayer, "seal_1", "seal1_trigger");
                case 2 -> PlayerSealData.grantAdvancement(serverPlayer, "seal_2", "seal2_trigger");
                case 3 -> PlayerSealData.grantAdvancement(serverPlayer, "seal_3", "seal3_trigger");
            }
        }
        if (player instanceof ServerPlayer serverPlayer) {
            serverPlayer.displayClientMessage(
                    Component.translatable("story.tianjingfumie.seal_" + unlockedLayer), true);
        }
    }

    private void emitSealRing(ServerLevel level, BlockPos center, double radius, double yOffset,
                              int particleCount, ParticleOptions particle) {
        for (int i = 0; i < particleCount; i++) {
            double angle = Math.PI * 2.0D * i / particleCount;
            double x = center.getX() + 0.5D + Math.cos(angle) * radius;
            double z = center.getZ() + 0.5D + Math.sin(angle) * radius;
            level.sendParticles(particle, x, center.getY() + yOffset, z,
                    1, 0.03D, 0.03D, 0.03D, 0.01D);
        }
    }

    private void sendReleaseShake(ServerLevel level, BlockPos center, int duration, float intensity) {
        for (ServerPlayer player : level.players()) {
            if (player.distanceToSqr(center.getX() + 0.5D, center.getY() + 0.5D,
                    center.getZ() + 0.5D) <= 64.0D * 64.0D) {
                PacketHandler.sendToPlayer(player, new SealReleaseShakePacket(duration, intensity));
            }
        }
    }

    private void emitArenaArrival(ServerLevel level, BlockPos center) {
        emitSealRing(level, center, 18.0D, 0.2D, 96, ParticleTypes.REVERSE_PORTAL);
        emitSealRing(level, center, 36.0D, 0.2D, 144, ParticleTypes.SOUL);
        level.sendParticles(ParticleTypes.EXPLOSION_EMITTER,
                center.getX() + 0.5D, center.getY() + 2.0D, center.getZ() + 0.5D,
                1, 0.0D, 0.0D, 0.0D, 0.0D);
        level.sendParticles(ParticleTypes.END_ROD,
                center.getX() + 0.5D, center.getY() + 1.0D, center.getZ() + 0.5D,
                120, 10.0D, 0.8D, 10.0D, 0.18D);
        level.playSound(null, center, SoundEvents.GENERIC_EXPLODE,
                SoundSource.BLOCKS, 4.0F, 0.8F);
        sendReleaseShake(level, center, 35, 1.3F);
    }

    private void putArenaRing(Map<BlockPos, BlockState> blocks, int centerX, int centerY, int centerZ,
                              int innerRadius, int outerRadius, BlockState state) {
        int outerRadiusSquared = outerRadius * outerRadius;
        int innerRadiusSquared = innerRadius * innerRadius;
        for (int dx = -outerRadius; dx <= outerRadius; dx++) {
            for (int dz = -outerRadius; dz <= outerRadius; dz++) {
                int distanceSquared = dx * dx + dz * dz;
                if (distanceSquared >= innerRadiusSquared && distanceSquared <= outerRadiusSquared) {
                    blocks.put(new BlockPos(centerX + dx, centerY, centerZ + dz), state);
                }
            }
        }
    }

    private void addArenaDais(Map<BlockPos, BlockState> blocks, int centerX, int centerY, int centerZ,
                              BlockState blackstone, BlockState tiles, BlockState cryingObsidian,
                              BlockState light) {
        for (int dx = -6; dx <= 6; dx++) {
            for (int dz = -6; dz <= 6; dz++) {
                if (dx * dx + dz * dz <= 36) {
                    blocks.put(new BlockPos(centerX + dx, centerY + 1, centerZ + dz), blackstone);
                }
                int distanceSquared = dx * dx + dz * dz;
                if (distanceSquared >= 16 && distanceSquared <= 25) {
                    blocks.put(new BlockPos(centerX + dx, centerY + 2, centerZ + dz), cryingObsidian);
                } else if (distanceSquared <= 9) {
                    blocks.put(new BlockPos(centerX + dx, centerY + 2, centerZ + dz), tiles);
                }
            }
        }
        blocks.put(new BlockPos(centerX, centerY + 3, centerZ), light);
    }

    private void addArenaObelisk(Map<BlockPos, BlockState> blocks, int x, int y, int z,
                                 BlockState blackstone, BlockState crackedBlackstone,
                                 BlockState cryingObsidian, BlockState light) {
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                blocks.put(new BlockPos(x + dx, y, z + dz),
                        Math.abs(dx) == 2 || Math.abs(dz) == 2 ? blackstone : cryingObsidian);
            }
        }
        for (int height = 1; height <= 13; height++) {
            BlockState material = height == 5 || height == 10 ? cryingObsidian
                    : height % 4 == 0 ? crackedBlackstone : blackstone;
            blocks.put(new BlockPos(x, y + height, z), material);
        }
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (dx != 0 || dz != 0) {
                    blocks.put(new BlockPos(x + dx, y + 12, z + dz), blackstone);
                }
            }
        }
        blocks.put(new BlockPos(x, y + 14, z), light);
    }

    private void addArenaSpire(Map<BlockPos, BlockState> blocks, int x, int y, int z, int height,
                               BlockState stone, BlockState trim, BlockState accent, BlockState light) {
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                if (Math.abs(dx) == 2 || Math.abs(dz) == 2 || dx == 0 && dz == 0) {
                    blocks.put(new BlockPos(x + dx, y, z + dz),
                            dx == 0 && dz == 0 ? accent : stone);
                }
            }
        }
        for (int level = 1; level <= height; level++) {
            BlockState material = level % 5 == 0 ? accent : level % 3 == 0 ? trim : stone;
            blocks.put(new BlockPos(x, y + level, z), material);
            if (level == height / 2 || level == height - 2) {
                for (int offset = -1; offset <= 1; offset++) {
                    if (offset != 0) {
                        blocks.put(new BlockPos(x + offset, y + level, z), trim);
                        blocks.put(new BlockPos(x, y + level, z + offset), trim);
                    }
                }
            }
        }
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (Math.abs(dx) == 1 || Math.abs(dz) == 1) {
                    blocks.put(new BlockPos(x + dx, y + height, z + dz), stone);
                }
            }
        }
        blocks.put(new BlockPos(x, y + height + 1, z), light);
    }

    private void addArenaRuinWall(Map<BlockPos, BlockState> blocks, int centerX, int centerY, int centerZ,
                                  BlockState stone, BlockState trim, BlockState accent, BlockState light) {
        for (int angle = 0; angle < 360; angle += 15) {
            int nearestGateAngle = Math.min(Math.floorMod(angle, 90), 90 - Math.floorMod(angle, 90));
            if (nearestGateAngle == 0) {
                continue;
            }

            double radians = Math.toRadians(angle);
            int x = centerX + (int) Math.round(Math.cos(radians) * 52);
            int z = centerZ + (int) Math.round(Math.sin(radians) * 52);
            for (int height = 1; height <= 8; height++) {
                BlockState material = height == 4 ? accent : height % 3 == 0 ? trim : stone;
                blocks.put(new BlockPos(x, centerY + height, z), material);
                if (height <= 5 && height % 2 == 1) {
                    blocks.put(new BlockPos(x + (int) Math.signum(-Math.sin(radians)),
                                    centerY + height, z + (int) Math.signum(Math.cos(radians))),
                            trim);
                    blocks.put(new BlockPos(x - (int) Math.signum(-Math.sin(radians)),
                                    centerY + height, z - (int) Math.signum(Math.cos(radians))),
                            trim);
                }
            }
            blocks.put(new BlockPos(x, centerY + 9, z), light);
        }
    }

    private void addArenaGate(Map<BlockPos, BlockState> blocks, int centerX, int centerY, int centerZ,
                              int direction, BlockState blackstone, BlockState crackedBlackstone,
                              BlockState cryingObsidian, BlockState light) {
        boolean eastWest = direction % 2 == 0;
        int directionSign = direction < 2 ? 1 : -1;
        int gateX = centerX + (eastWest ? directionSign * 48 : 0);
        int gateZ = centerZ + (eastWest ? 0 : directionSign * 48);
        for (int side : new int[]{-4, 4}) {
            int pillarX = gateX + (eastWest ? 0 : side);
            int pillarZ = gateZ + (eastWest ? side : 0);
            for (int height = 1; height <= 11; height++) {
                BlockState material = height == 6 ? cryingObsidian
                        : height % 4 == 0 ? crackedBlackstone : blackstone;
                blocks.put(new BlockPos(pillarX, centerY + height, pillarZ), material);
            }
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    blocks.put(new BlockPos(pillarX + dx, centerY, pillarZ + dz),
                            Math.abs(dx) == 1 || Math.abs(dz) == 1 ? blackstone : cryingObsidian);
                }
            }
        }
        for (int span = -4; span <= 4; span++) {
            int x = gateX + (eastWest ? 0 : span);
            int z = gateZ + (eastWest ? span : 0);
            blocks.put(new BlockPos(x, centerY + 11, z), span == 0 ? light : blackstone);
        }
    }

    private void spawnDevourerBoss(Level level, BlockPos arenaCenter, Player summoner) {
        BlockPos bossSpawnPos = arenaCenter.above(40);
        if (level instanceof ServerLevel sl) {
            if (DevourerBoss.hasLivingDevourer(sl)) {
                PlayerSealData.get(summoner).setSpawnedDevourer(summoner, true);
                return;
            }
            DevourerBoss boss = new DevourerBoss(ModEntities.DEVOURER_BOSS.get(), sl);
            boss.setArenaCenter(arenaCenter);
            boss.setPos(
                    bossSpawnPos.getX() + 0.5D,
                    bossSpawnPos.getY(),
                    bossSpawnPos.getZ() + 0.5D
            );
            boss.setDeltaMovement(Vec3.ZERO);
            boss.setNoGravity(true);
            if (sl.addFreshEntity(boss)) {
                boss.setNoGravity(false);
                sl.sendParticles(ParticleTypes.SOUL,
                        boss.getX(), boss.getY() + 1.0D, boss.getZ(),
                        100, 2.5D, 2.0D, 2.5D, 0.12D);
                sl.sendParticles(ParticleTypes.REVERSE_PORTAL,
                        boss.getX(), boss.getY() + 1.0D, boss.getZ(),
                        80, 2.0D, 1.5D, 2.0D, 0.08D);
                sl.playSound(null, boss.blockPosition(), SoundEvents.RESPAWN_ANCHOR_DEPLETE.get(),
                        SoundSource.HOSTILE, 4.0F, 0.55F);
                PlayerSealData.get(summoner).setSpawnedDevourer(summoner, true);
            }
        }
    }


    private void spawnMessengerBoss(Level level, BlockPos altarPos) {
    }

    boolean checkPattern(Level level, BlockPos altarPos, RitualConfig config) {
        for (Vec3i offset : config.patternOffset) {
            BlockPos checkPos = altarPos.offset(offset);
            BlockState targetState = level.getBlockState(checkPos);
            if (targetState.getBlock() != config.requiredBlock) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide() && placer instanceof ServerPlayer sp) {
            PlayerSealData.grantAdvancement(sp, "build_altar", "altar_trigger");
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ACTIVATED);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        if (state.getValue(ACTIVATED)) {
            player.sendSystemMessage(Component.translatable("tooltip.tianjingfumie_mod.altar_cooling"));
            return InteractionResult.FAIL;
        }

        ItemStack stack = player.getItemInHand(hand);
        int layer = PlayerSealData.getSealLayer(player);

        if (layer >= PlayerSealData.MAX_LAYER) {
            player.sendSystemMessage(Component.translatable("tooltip.tianjingfumie_mod.all_seal_unlock"));
            return InteractionResult.FAIL;
        }

        RitualConfig config = getRitualByLayer(layer);
        if (config == null) {
            return InteractionResult.FAIL;
        }

        boolean passBossCheck = switch (layer) {
            case 0 -> true;
            case 1 -> PlayerSealData.hasKilledDevourer(player);
            case 2 -> PlayerSealData.hasKilledPriest(player);
            default -> false;
        };

        if (!passBossCheck) {
            String tipKey = switch (layer) {
                case 1 -> "tooltip.tianjingfumie_mod.need_kill_devourer";
                case 2 -> "tooltip.tianjingfumie_mod.need_kill_priest";
                default -> "";
            };
            player.sendSystemMessage(Component.translatable(tipKey));
            return InteractionResult.FAIL;
        }

        boolean patternValid = checkPattern(level, pos, config);
        if (!patternValid) {
            player.sendSystemMessage(Component.translatable(config.tooltipKey));
            return InteractionResult.FAIL;
        }

        Item requiredItem = config.getConsumeItem();
        if (stack.getItem() != requiredItem) {
            player.sendSystemMessage(Component.translatable("tooltip.tianjingfumie_mod.ritual_wrong_item"));
            return InteractionResult.FAIL;
        }

        boolean devourerAlreadyActive = level instanceof ServerLevel serverLevel
                && DevourerBoss.hasLivingDevourer(serverLevel);
        boolean delayUnlockForDevourer = layer == 0 && !devourerAlreadyActive;
        level.playSound(null, pos, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 1.0F, 1.0F);
        stack.shrink(1);
        if (!delayUnlockForDevourer) {
            completeSealUnlock(player);
        }

        switch (layer) {
            case 0:
                if (devourerAlreadyActive) {
                    PlayerSealData.get(player).setSpawnedDevourer(player, true);
                    player.sendSystemMessage(Component.translatable("tooltip.tianjingfumie_mod.devourer_already_active"));
                } else {
                    if (level instanceof ServerLevel serverLevel) {
                        beginDevourerRelease(serverLevel, pos, player);
                    }
                }
                break;
            case 1:
                player.sendSystemMessage(Component.translatable("tooltip.tianjingfumie_mod.priest_summon_tip"));
                break;
            case 2:
                spawnMessengerBoss(level, pos);
                break;
        }

        level.playSound(null, pos, SoundEvents.PORTAL_TRIGGER, SoundSource.BLOCKS, 1.0F, 1.0F);
        level.setBlock(pos, state.setValue(ACTIVATED, true), 3);
        com.Woshi68.TianjingFumie.event.AltarTimerEvent.registerAltar(level.dimension(), pos, ACTIVE_TICK);

        return InteractionResult.SUCCESS;
    }
}
