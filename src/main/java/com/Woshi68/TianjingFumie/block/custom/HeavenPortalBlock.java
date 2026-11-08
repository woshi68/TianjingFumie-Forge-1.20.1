package com.Woshi68.TianjingFumie.block.custom;

import com.Woshi68.TianjingFumie.world.ModDimensions;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class HeavenPortalBlock extends Block {
    public static final IntegerProperty FRAME = IntegerProperty.create("frame",0,7);
    private static final int FRAME_TICK = 10;
    private static final int CHARGE_MAX = 30;
    private static final int PORTAL_COOL = 60;

    private final Map<UUID, Integer> playerCharge = new HashMap<>();
    private final Map<UUID, Integer> playerCool = new HashMap<>();
    private final Map<UUID, Integer> playerLeaveTimer = new HashMap<>();

    public HeavenPortalBlock(Properties props) {
        super(props.noOcclusion().lightLevel(state -> 12).noCollission());
        this.registerDefaultState(this.stateDefinition.any().setValue(FRAME,0));
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int now = state.getValue(FRAME);
        int next = (now + 1) % 8;
        level.setBlock(pos, state.setValue(FRAME, next), 10);
        level.scheduleTick(pos, this, FRAME_TICK);

        playerCool.replaceAll((uuid, tick) -> tick - 1);
        playerCool.entrySet().removeIf(entry -> entry.getValue() <= 0);
        playerLeaveTimer.replaceAll((uuid, tick) -> tick - 1);
        playerLeaveTimer.entrySet().removeIf(entry -> entry.getValue() <= 0);
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean flag) {
        super.onPlace(state, level, pos, oldState, flag);
        level.scheduleTick(pos, this, FRAME_TICK);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);
        if (random.nextFloat() > 0.35F) return;

        double offsetX = random.nextFloat() - 0.5;
        double offsetZ = random.nextFloat() - 0.5;
        double offsetY = random.nextFloat() - 0.5;

        if (random.nextFloat() < 0.7F) {
            offsetX *= 1.6;
            offsetZ *= 1.6;
        }

        double x = pos.getX() + offsetX;
        double y = pos.getY() + offsetY;
        double z = pos.getZ() + offsetZ;

        double motX = offsetX * 0.008D;
        double motY = random.nextFloat() * 0.012D;
        double motZ = offsetZ * 0.008D;

        level.addParticle(ParticleTypes.GLOW, x, y, z, motX, motY, motZ);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return InteractionResult.PASS;
    }

    @Override
    public void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        super.entityInside(state, level, pos, entity);
        if (!(entity instanceof ServerPlayer player) || level.isClientSide()) return;
        UUID pid = player.getUUID();

        if (playerCool.containsKey(pid)) {
            playerCharge.remove(pid);
            return;
        }

        int charge = playerCharge.getOrDefault(pid, 0) + 1;
        playerCharge.put(pid, charge);

        double px = pos.getX() + 0.5D;
        double py = pos.getY() + 0.5D;
        double pz = pos.getZ() + 0.5D;
        RandomSource rand = level.random;
        level.addParticle(ParticleTypes.ENCHANT,
                px + (rand.nextFloat() - 0.5) * 0.6,
                py + (rand.nextFloat() - 0.5) * 0.6,
                pz + (rand.nextFloat() - 0.5) * 0.6,
                0, 0.04D, 0);
        if(rand.nextFloat() < 0.25F){
            level.addParticle(ParticleTypes.EFFECT,
                    px + (rand.nextFloat() - 0.5) * 0.4,
                    py + (rand.nextFloat() - 0.5) * 0.4,
                    pz + (rand.nextFloat() - 0.5) * 0.4,
                    0, 0.06D, 0);
        }

        if (charge % 10 == 0) {
            level.playSound(null, pos, SoundEvents.END_PORTAL_SPAWN, SoundSource.BLOCKS, 0.35F, 1.2F);
        }

        if (charge >= CHARGE_MAX) {
            doTeleport(player, pos);
            playerCool.put(pid, PORTAL_COOL);
            playerCharge.remove(pid);
            level.playSound(null, pos, SoundEvents.END_PORTAL_SPAWN, SoundSource.BLOCKS, 0.9F, 1F);
        }
    }

    private void doTeleport(ServerPlayer player, BlockPos pos) {
        ServerLevel currentLevel = (ServerLevel) player.level();
        ResourceKey<Level> targetDimKey;
        if(currentLevel.dimension().equals(Level.OVERWORLD)) {
            targetDimKey = ModDimensions.HEAVEN_DIM;
        } else if(currentLevel.dimension().equals(ModDimensions.HEAVEN_DIM)) {
            targetDimKey = Level.OVERWORLD;
        } else {
            return;
        }
        ServerLevel targetLevel = player.getServer().getLevel(targetDimKey);
        if(targetLevel == null) return;
        BlockPos safePos;
        if(targetDimKey == ModDimensions.HEAVEN_DIM) {
            safePos = new BlockPos(pos.getX(), 128, pos.getZ());
        } else {
            int targetX = pos.getX();
            int targetZ = pos.getZ();
            int targetY = 64;
            safePos = null;
            for(int ySearch = 0; ySearch <= 8; ySearch++){
                BlockPos checkPos = new BlockPos(targetX, targetY + ySearch, targetZ);
                BlockState below = targetLevel.getBlockState(checkPos.below());
                BlockState self = targetLevel.getBlockState(checkPos);
                if (below.isFaceSturdy(targetLevel, checkPos.below(), Direction.UP) && self.isAir()) {
                    safePos = checkPos;
                    break;
                }
            }
            if(safePos == null){
                safePos = new BlockPos(targetX, targetY + 1, targetZ);
            }
        }
        float yaw = player.getYRot();
        float pitch = player.getXRot();
        player.teleportTo(targetLevel, safePos.getX()+0.5D, safePos.getY(), safePos.getZ()+0.5D, yaw, pitch);
    }
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FRAME);
    }
}