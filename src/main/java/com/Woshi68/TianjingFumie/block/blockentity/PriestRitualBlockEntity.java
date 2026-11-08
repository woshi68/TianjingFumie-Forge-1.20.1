package com.Woshi68.TianjingFumie.block.blockentity;

import com.Woshi68.TianjingFumie.block.PriestRitualBlock;
import com.Woshi68.TianjingFumie.entity.ModBlockEntities;
import com.Woshi68.TianjingFumie.entity.ModEntities;
import com.Woshi68.TianjingFumie.entity.boss.CorruptPriest;
import com.Woshi68.TianjingFumie.item.ModItems;
import com.Woshi68.TianjingFumie.util.PlayerSealData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;

public class PriestRitualBlockEntity extends BlockEntity {
    private static final String OFFERINGS_TAG = "Offerings";
    private static final String CHARGE_TAG = "Charge";
    private static final String SUMMONED_TAG = "Summoned";
    private static final int CHARGE_TICKS = 100;
    private static final double BOSS_CHECK_RADIUS = 128.0D;

    private int offerings;
    private int charge;
    private boolean summoned;

    public PriestRitualBlockEntity(BlockPos pos, BlockState state) {
        this(ModBlockEntities.PRIEST_RITUAL_BE.get(), pos, state);
    }

    public PriestRitualBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public InteractionResult offer(Level level, BlockPos pos, Player player, InteractionHand hand) {
        if (summoned || charge > 0) {
            player.displayClientMessage(Component.translatable("hint.tianjingfumie.priest_ritual_in_progress"), true);
            return InteractionResult.CONSUME;
        }

        if (!(player instanceof ServerPlayer serverPlayer) || !hasUnlockedSecondSeal(serverPlayer)) {
            player.displayClientMessage(Component.translatable("hint.tianjingfumie.priest_ritual_locked"), true);
            return InteractionResult.CONSUME;
        }

        ItemStack held = player.getItemInHand(hand);
        int offering = offeringBit(held.getItem());
        if (offering == 0) {
            player.displayClientMessage(missingOfferingMessage(), true);
            return InteractionResult.CONSUME;
        }
        if ((offerings & offering) != 0) {
            player.displayClientMessage(Component.translatable("hint.tianjingfumie.priest_ritual_duplicate"), true);
            return InteractionResult.CONSUME;
        }
        if (hasNearbyPriest(level, pos)) {
            player.displayClientMessage(Component.translatable("hint.tianjingfumie.priest_ritual_boss_alive"), true);
            return InteractionResult.CONSUME;
        }

        offerings |= offering;
        ItemStack offeringStack = held.copyWithCount(1);
        if (!player.getAbilities().instabuild) {
            held.shrink(1);
        }
        setChanged();
        level.sendBlockUpdated(pos, getBlockState(), getBlockState(), Block.UPDATE_ALL);
        player.displayClientMessage(Component.translatable("hint.tianjingfumie.priest_ritual_progress",
                Integer.bitCount(offerings), 3), true);
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, offeringStack),
                    pos.getX() + 0.5D, pos.getY() + 1.1D, pos.getZ() + 0.5D,
                    18, 0.25D, 0.35D, 0.25D, 0.08D);
            serverLevel.sendParticles(ParticleTypes.ENCHANT, pos.getX() + 0.5D, pos.getY() + 1.0D,
                    pos.getZ() + 0.5D, 16, 0.45D, 0.2D, 0.45D, 0.4D);
            level.playSound(null, pos, SoundEvents.END_PORTAL_FRAME_FILL, SoundSource.BLOCKS, 0.8F, 1.0F);
        }

        if (offerings == 0b111) {
            charge = CHARGE_TICKS;
            level.setBlock(pos, getBlockState().setValue(PriestRitualBlock.ACTIVE, true), Block.UPDATE_ALL);
            level.playSound(null, pos, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 1.0F, 0.6F);
            player.displayClientMessage(Component.translatable("hint.tianjingfumie.priest_ritual_started"), true);
        }
        return InteractionResult.CONSUME;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, PriestRitualBlockEntity ritual) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }
        if (ritual.summoned && !hasNearbyPriest(level, pos)) {
            ritual.summoned = false;
            ritual.offerings = 0;
            ritual.charge = 0;
            level.setBlock(pos, state.setValue(PriestRitualBlock.ACTIVE, false), Block.UPDATE_ALL);
            ritual.setChanged();
            serverLevel.sendParticles(ParticleTypes.SOUL, pos.getX() + 0.5D, pos.getY() + 1.0D,
                    pos.getZ() + 0.5D, 24, 0.5D, 0.3D, 0.5D, 0.02D);
            return;
        }
        if (ritual.charge <= 0 || ritual.summoned) {
            return;
        }

        ritual.charge--;
        double x = pos.getX() + 0.5D;
        double y = pos.getY() + 1.0D;
        double z = pos.getZ() + 0.5D;
        if (ritual.charge % 10 == 0) {
            serverLevel.sendParticles(ParticleTypes.SOUL, x, y, z, 18, 0.65D, 0.35D, 0.65D, 0.03D);
            serverLevel.sendParticles(ParticleTypes.PORTAL, x, y + 0.5D, z, 12, 0.8D, 0.6D, 0.8D, 0.08D);
        }
        if (ritual.charge == 0) {
            ritual.summonPriest(serverLevel, pos);
        } else if (ritual.charge % 20 == 0) {
            ritual.setChanged();
        }
    }

    private void summonPriest(ServerLevel level, BlockPos pos) {
        if (hasNearbyPriest(level, pos)) {
            level.sendParticles(ParticleTypes.SMOKE, pos.getX() + 0.5D, pos.getY() + 1.0D,
                    pos.getZ() + 0.5D, 40, 0.8D, 0.5D, 0.8D, 0.02D);
            summoned = true;
            setChanged();
            return;
        }

        CorruptPriest priest = ModEntities.CORRUPT_PRIEST.get().create(level);
        if (priest == null) {
            charge = 20;
            setChanged();
            return;
        }

        int spawnX = pos.getX() + 3;
        int spawnZ = pos.getZ();
        double spawnY = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, spawnX, spawnZ);
        priest.moveTo(spawnX + 0.5D, spawnY, spawnZ + 0.5D,
                level.random.nextFloat() * 360.0F, 0.0F);
        priest.setPersistenceRequired();
        level.sendParticles(ParticleTypes.EXPLOSION, spawnX + 0.5D, spawnY + 0.5D, spawnZ + 0.5D,
                1, 0.0D, 0.0D, 0.0D, 0.0D);
        level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, spawnX + 0.5D, spawnY + 0.5D, spawnZ + 0.5D,
                80, 1.2D, 0.8D, 1.2D, 0.08D);
        level.sendParticles(ParticleTypes.PORTAL, spawnX + 0.5D, spawnY + 0.5D, spawnZ + 0.5D,
                100, 1.5D, 1.0D, 1.5D, 0.15D);
        level.playSound(null, pos, SoundEvents.WITHER_SPAWN, SoundSource.HOSTILE, 1.0F, 0.8F);
        LightningBolt lightning = EntityType.LIGHTNING_BOLT.create(level);
        if (lightning != null) {
            lightning.moveTo(spawnX + 0.5D, spawnY, spawnZ + 0.5D);
            lightning.setVisualOnly(true);
            level.addFreshEntity(lightning);
        }
        if (level.addFreshEntity(priest)) {
            summoned = true;
            setChanged();
            knockBackNearbyPlayers(level, priest);
        } else {
            charge = 20;
            setChanged();
        }
    }

    private static void knockBackNearbyPlayers(ServerLevel level, CorruptPriest priest) {
        double x = priest.getX();
        double y = priest.getY() + priest.getBbHeight() * 0.5D;
        double z = priest.getZ();
        level.sendParticles(ParticleTypes.EXPLOSION, x, y, z, 2, 0.5D, 0.5D, 0.5D, 0.0D);
        level.sendParticles(ParticleTypes.REVERSE_PORTAL, x, y, z, 120, 2.0D, 1.2D, 2.0D, 0.1D);
        level.sendParticles(ParticleTypes.END_ROD, x, y, z, 50, 1.5D, 0.8D, 1.5D, 0.08D);
        for (Player player : level.getEntitiesOfClass(Player.class,
                priest.getBoundingBox().inflate(18.0D),
                    candidate -> candidate.isAlive() && !candidate.isSpectator())) {
            double dx = player.getX() - x;
            double dz = player.getZ() - z;
            if (dx * dx + dz * dz < 0.01D) {
                dx = level.random.nextDouble() - 0.5D;
                dz = level.random.nextDouble() - 0.5D;
            }
            player.knockback(4.5D, -dx, -dz);
            player.push(0.0D, 0.65D, 0.0D);
            level.sendParticles(ParticleTypes.SOUL, player.getX(), player.getY() + 0.8D, player.getZ(),
                    18, 0.45D, 0.55D, 0.45D, 0.08D);
        }
    }

    private static boolean hasNearbyPriest(Level level, BlockPos pos) {
        AABB searchArea = new AABB(pos).inflate(BOSS_CHECK_RADIUS);
        return !level.getEntitiesOfClass(CorruptPriest.class, searchArea, Entity::isAlive).isEmpty();
    }

    private static int offeringBit(Item item) {
        if (item == ModItems.BONE_CORRODED_CRYSTAL.get()) return 1;
        if (item == ModItems.TAINTED_SCROLL.get()) return 2;
        if (item == ModItems.MIRE_SEAL_FRAGMENT.get()) return 4;
        return 0;
    }

    private static boolean hasUnlockedSecondSeal(ServerPlayer player) {
        return PlayerSealData.getSealLayer(player) >= 2;
    }

    private Component missingOfferingMessage() {
        Item required;
        if ((offerings & 1) == 0) {
            required = ModItems.BONE_CORRODED_CRYSTAL.get();
        } else if ((offerings & 2) == 0) {
            required = ModItems.TAINTED_SCROLL.get();
        } else {
            required = ModItems.MIRE_SEAL_FRAGMENT.get();
        }
        return Component.translatable("hint.tianjingfumie.priest_ritual_need_item", required.getDescription());
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt(OFFERINGS_TAG, offerings);
        tag.putInt(CHARGE_TAG, charge);
        tag.putBoolean(SUMMONED_TAG, summoned);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        offerings = tag.getInt(OFFERINGS_TAG) & 0b111;
        charge = Math.max(0, tag.getInt(CHARGE_TAG));
        summoned = tag.getBoolean(SUMMONED_TAG);
    }
}
