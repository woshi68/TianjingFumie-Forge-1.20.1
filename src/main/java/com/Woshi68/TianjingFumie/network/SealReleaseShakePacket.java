package com.Woshi68.TianjingFumie.network;

import com.Woshi68.TianjingFumie.client.ClientSealReleaseEffects;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SealReleaseShakePacket {
    private final int duration;
    private final float intensity;

    public SealReleaseShakePacket(int duration, float intensity) {
        this.duration = duration;
        this.intensity = intensity;
    }

    public static void encode(SealReleaseShakePacket packet, FriendlyByteBuf buffer) {
        buffer.writeVarInt(packet.duration);
        buffer.writeFloat(packet.intensity);
    }

    public static SealReleaseShakePacket decode(FriendlyByteBuf buffer) {
        return new SealReleaseShakePacket(buffer.readVarInt(), buffer.readFloat());
    }

    public static void handle(SealReleaseShakePacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (!context.getDirection().getReceptionSide().isClient()) {
            context.setPacketHandled(true);
            return;
        }
        context.enqueueWork(() -> ClientSealReleaseEffects.startShake(packet.duration, packet.intensity));
        context.setPacketHandled(true);
    }
}
