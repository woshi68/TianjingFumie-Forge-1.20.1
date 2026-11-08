package com.Woshi68.TianjingFumie.block.blockentity;

import com.Woshi68.TianjingFumie.block.HeavenAltarBlock;
import com.Woshi68.TianjingFumie.entity.ModBlockEntities;
import com.Woshi68.TianjingFumie.util.PlayerSealData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.joml.Vector3f;

public class HeavenAltarBlockEntity extends BlockEntity {
    private static final DustParticleOptions GOLD_DUST =
            new DustParticleOptions(new Vector3f(1.0F, 0.82F, 0.08F), 0.8F);
    private int displayLayer;

    public HeavenAltarBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.HEAVEN_ALTAR_BE.get(), pos, state);
    }

    public int getDisplayLayer() {
        return displayLayer;
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt("DisplayLayer", displayLayer);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        displayLayer = Math.max(0, Math.min(PlayerSealData.MAX_LAYER, tag.getInt("DisplayLayer")));
    }

    @Override
    public CompoundTag getUpdateTag() {
        return saveWithoutMetadata();
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void onDataPacket(net.minecraft.network.Connection connection,
                             ClientboundBlockEntityDataPacket packet) {
        if (packet.getTag() != null) {
            load(packet.getTag());
        }
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state) {
        if (!(level instanceof ServerLevel serverLevel)
                || state.getValue(HeavenAltarBlock.ACTIVATED)
                || level.getGameTime() % 10 != 0) {
            return;
        }

        ServerPlayer player = serverLevel.getEntitiesOfClass(ServerPlayer.class,
                        new AABB(pos).inflate(24.0D),
                        candidate -> candidate.isAlive() && !candidate.isSpectator())
                .stream()
                .min((first, second) -> Double.compare(
                        first.distanceToSqr(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D),
                        second.distanceToSqr(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D)))
                .orElse(null);
        int sealLayer = player == null ? 0 : PlayerSealData.getSealLayer(player);
        if (level.getBlockEntity(pos) instanceof HeavenAltarBlockEntity altar
                && altar.displayLayer != sealLayer) {
            altar.displayLayer = sealLayer;
            altar.setChanged();
            level.sendBlockUpdated(pos, state, state, 3);
        }
        HeavenAltarBlock.RitualConfig ritual = HeavenAltarBlock.getRitualByLayer(sealLayer);
        if (player == null || ritual == null) {
            return;
        }

        for (BlockPos offset : ritual.getPatternOffsets().stream()
                .map(patternOffset -> new BlockPos(patternOffset.getX(), patternOffset.getY(), patternOffset.getZ()))
                .toList()) {
            double centerX = pos.getX() + offset.getX() + 0.5D;
            double centerY = pos.getY() + offset.getY() + 1.02D;
            double centerZ = pos.getZ() + offset.getZ() + 0.5D;
            for (int point = 0; point < 8; point++) {
                double angle = Math.PI * 2.0D * point / 8.0D;
                serverLevel.sendParticles(GOLD_DUST,
                        centerX + Math.cos(angle) * 0.38D, centerY,
                        centerZ + Math.sin(angle) * 0.38D,
                        1, 0.0D, 0.0D, 0.0D, 0.0D);
            }
        }
    }
}
