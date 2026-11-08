package com.Woshi68.TianjingFumie.network;

import com.Woshi68.TianjingFumie.sound.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.sounds.SoundSource;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class BossHeartBeatPacket {
    private final double x;
    private final double y;
    private final double z;

    public BossHeartBeatPacket(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public static void encode(BossHeartBeatPacket msg, FriendlyByteBuf buf) {
        buf.writeDouble(msg.x);
        buf.writeDouble(msg.y);
        buf.writeDouble(msg.z);
    }

    public static BossHeartBeatPacket decode(FriendlyByteBuf buf) {
        double x = buf.readDouble();
        double y = buf.readDouble();
        double z = buf.readDouble();
        return new BossHeartBeatPacket(x, y, z);
    }

    public static void handle(BossHeartBeatPacket msg, Supplier<NetworkEvent.Context> ctx) {
        if (!ctx.get().getDirection().getReceptionSide().isClient()) {
            return;
        }
        ctx.get().enqueueWork(() -> {
            var player = Minecraft.getInstance().player;
            if (player == null) return;
            player.level().playSound(
                    null, msg.x, msg.y, msg.z,
                    ModSounds.PLAYER_NEAR_BOSS_HEARTBEAT.get(),
                    SoundSource.PLAYERS,
                    0.8F,
                    0.6F
            );
        });
        ctx.get().setPacketHandled(true);
    }
}