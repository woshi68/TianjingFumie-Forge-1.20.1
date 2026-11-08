package com.Woshi68.TianjingFumie.client;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = TianjingFumieMod.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE,
        value = net.minecraftforge.api.distmarker.Dist.CLIENT
)
public class ClientSealReleaseEffects {
    private static int shakeTicks;
    private static int shakeDuration;
    private static float shakeIntensity;

    public static void startShake(int duration, float intensity) {
        shakeDuration = Math.max(1, duration);
        shakeTicks = shakeDuration;
        shakeIntensity = Math.max(0.0F, intensity);
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && shakeTicks > 0) {
            shakeTicks--;
        }
    }

    @SubscribeEvent
    public static void shakeCamera(ViewportEvent.ComputeCameraAngles event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (shakeTicks <= 0 || minecraft.player == null) {
            return;
        }

        float fade = shakeTicks / (float) shakeDuration;
        double tick = minecraft.player.tickCount;
        float strength = shakeIntensity * fade;
        event.setYaw(event.getYaw() + (float) Math.sin(tick * 2.7D) * strength);
        event.setPitch(event.getPitch() + (float) Math.cos(tick * 3.4D) * strength * 0.7F);
        event.setRoll(event.getRoll() + (float) Math.sin(tick * 4.1D) * strength * 0.45F);
    }
}
