package com.Woshi68.TianjingFumie.event;
import com.Woshi68.TianjingFumie.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber
public final class AnchorTeleportHandler {
    private static final String DIMENSION_TAG = "AnchorDimension";
    private static final String X_TAG = "AnchorX";
    private static final String Y_TAG = "AnchorY";
    private static final String Z_TAG = "AnchorZ";
    private static final Map<UUID, ChannelState> CHANNELS = new HashMap<>();

    private AnchorTeleportHandler() {
    }

    public static boolean recordAnchor(Player player, ItemStack stack) {
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return false;
        }
        stack.getOrCreateTag().putString(DIMENSION_TAG, serverPlayer.level().dimension().location().toString());
        stack.getOrCreateTag().putDouble(X_TAG, serverPlayer.getX());
        stack.getOrCreateTag().putDouble(Y_TAG, serverPlayer.getY());
        stack.getOrCreateTag().putDouble(Z_TAG, serverPlayer.getZ());
        serverPlayer.displayClientMessage(net.minecraft.network.chat.Component.translatable("message.tianjingfumie.anchor_recorded"), true);
        return true;
    }

    public static boolean beginTeleport(Player player, ItemStack stack, InteractionHand hand) {
        if (!(player instanceof ServerPlayer serverPlayer) || !hasAnchor(stack)) {
            if (player instanceof ServerPlayer serverPlayer) {
                serverPlayer.displayClientMessage(net.minecraft.network.chat.Component.translatable("message.tianjingfumie.anchor_missing"), true);
            }
            return false;
        }
        CHANNELS.put(player.getUUID(), new ChannelState(
                serverPlayer.position(), serverPlayer.level().dimension(), hand));
        serverPlayer.startUsingItem(hand);
        serverPlayer.playSound(SoundEvents.PORTAL_TRIGGER, 0.75F, 1.0F);
        return true;
    }

    public static ItemStack completeTeleport(Player player, ItemStack stack) {
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return stack;
        }
        ChannelState channel = CHANNELS.remove(player.getUUID());
        if (channel == null || !hasAnchor(stack)
                || !channel.dimension().equals(serverPlayer.level().dimension())
                || channel.start().distanceToSqr(serverPlayer.position()) > 0.04D) {
            return stack;
        }
        ResourceLocation dimensionLocation = ResourceLocation.tryParse(stack.getTag().getString(DIMENSION_TAG));
        if (dimensionLocation == null) {
            return stack;
        }
        ResourceKey<Level> dimension = ResourceKey.create(Registries.DIMENSION, dimensionLocation);
        ServerLevel destination = serverPlayer.server.getLevel(dimension);
        if (destination == null) {
            return stack;
        }
        serverPlayer.teleportTo(destination, stack.getTag().getDouble(X_TAG),
                stack.getTag().getDouble(Y_TAG), stack.getTag().getDouble(Z_TAG),
                serverPlayer.getYRot(), serverPlayer.getXRot());
        stack.shrink(1);
        serverPlayer.displayClientMessage(net.minecraft.network.chat.Component.translatable("message.tianjingfumie.anchor_arrived"), true);
        serverPlayer.playSound(SoundEvents.PORTAL_TRAVEL, 1.0F, 1.0F);
        return stack;
    }

    public static void cancelChannel(Player player) {
        if (CHANNELS.remove(player.getUUID()) != null) {
            player.stopUsingItem();
            if (player instanceof ServerPlayer serverPlayer) {
                serverPlayer.displayClientMessage(net.minecraft.network.chat.Component.translatable("message.tianjingfumie.anchor_interrupted"), true);
                serverPlayer.playSound(SoundEvents.SHIELD_BREAK, 0.6F, 1.2F);
            }
        }
    }

    private static boolean hasAnchor(ItemStack stack) {
        return stack.is(ModItems.ANCHOR_SCROLL.get())
                && stack.hasTag()
                && stack.getTag().contains(DIMENSION_TAG);
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide) {
            return;
        }
        Player player = event.player;
        ChannelState channel = CHANNELS.get(player.getUUID());
        if (channel == null) {
            return;
        }
        Vec3 displacement = player.position().subtract(channel.start());
        if (!player.isUsingItem() || player.getUsedItemHand() != channel.hand()
                || !player.level().dimension().equals(channel.dimension())
                || displacement.horizontalDistanceSqr() > 0.0025D
                || Math.abs(displacement.y) > 0.05D) {
            cancelChannel(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerHurt(LivingHurtEvent event) {
        if (event.getEntity() instanceof Player player && CHANNELS.containsKey(player.getUUID())) {
            cancelChannel(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        CHANNELS.remove(event.getEntity().getUUID());
    }

    private record ChannelState(Vec3 start, ResourceKey<Level> dimension, InteractionHand hand) {
    }
}
