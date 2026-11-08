package com.Woshi68.TianjingFumie.client;

import com.Woshi68.TianjingFumie.entity.boss.DevourerBoss;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ClientOverlayEvents {

    @SubscribeEvent
    public void renderEatOverlay(RenderGuiEvent.Post event) {
        if (!ClientEatAnimation.active) return;
        GuiGraphics gui = event.getGuiGraphics();
        int screenW = event.getWindow().getScreenWidth();
        int screenH = event.getWindow().getScreenHeight();

        float progress = ClientEatAnimation.tick / (float) ClientEatAnimation.MAX_TICK;
        int alpha = (int) Math.min(progress * 230, 230);
        int overlayColor = (alpha << 24) | 0x000000;
        gui.fill(0, 0, screenW, screenH, overlayColor);
    }

    @SubscribeEvent
    public void lockCameraToBoss(ViewportEvent.ComputeCameraAngles event) {
        if (!ClientEatAnimation.active) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        DevourerBoss targetBoss = null;
        for (Entity entity : mc.level.getEntities(mc.player, mc.player.getBoundingBox().inflate(15))) {
            if (entity instanceof DevourerBoss boss && boss.isEatingPlayer && boss.eatingTarget == mc.player) {
                targetBoss = boss;
                break;
            }
        }
        if(targetBoss == null) return;

        Vec3 playerPos = mc.player.getEyePosition();
        Vec3 bossPos = targetBoss.position().add(0, targetBoss.getBbHeight() * 0.6, 0);
        Vec3 dir = bossPos.subtract(playerPos).normalize();

        double yaw = Math.atan2(dir.z, dir.x) * (180D / Math.PI) - 90D;
        double pitch = -Math.asin(dir.y) * (180D / Math.PI);

        event.setYaw((float) yaw);
    }

    @SubscribeEvent
    public void onPlayerDeath(LivingDeathEvent event) {
        if (event.getEntity() instanceof Player) {
            ClientEatAnimation.active = false;
            ClientEatAnimation.tick = 0;
        }
    }

    @SubscribeEvent
    public void onPlayerLeaveWorld(PlayerEvent.PlayerLoggedOutEvent event) {
        ClientEatAnimation.active = false;
        ClientEatAnimation.tick = 0;
    }
}