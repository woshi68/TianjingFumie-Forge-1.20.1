package com.Woshi68.TianjingFumie.network;

import com.Woshi68.TianjingFumie.client.ClientEatAnimation;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class PlayerEatenPacket {
    public PlayerEatenPacket(){}

    public static void encode(PlayerEatenPacket msg, FriendlyByteBuf buffer) {
    }

    public static PlayerEatenPacket decode(FriendlyByteBuf buffer) {
        return new PlayerEatenPacket();
    }

    public static void handle(PlayerEatenPacket msg, Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context ctx = supplier.get();
        ctx.enqueueWork(() -> ClientEatAnimation.startAnim());
        ctx.setPacketHandled(true);
    }
}