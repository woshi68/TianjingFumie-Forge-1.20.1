package com.Woshi68.TianjingFumie.client;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

public class BossHudRender {
    private static final int BAR_WIDTH = 256;
    private static final int BAR_HEIGHT = 16;
    private static final int TEXTURE_WIDTH = 256;
    private static final int TEXTURE_HEIGHT = 32;

    @SubscribeEvent
    public void renderBossHealth(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;

        LivingEntity foundBoss = null;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity instanceof LivingEntity livingBoss && livingBoss.isAlive()
                    && livingBoss.getTags().contains("tianjing_boss")
                    && (foundBoss == null
                    || mc.player.distanceToSqr(livingBoss) < mc.player.distanceToSqr(foundBoss))) {
                foundBoss = livingBoss;
            }
        }
        if (foundBoss == null) return;

        ResourceLocation bossType = ForgeRegistries.ENTITY_TYPES.getKey(foundBoss.getType());
        if (bossType == null) return;
        ResourceLocation barTexture = ResourceLocation.fromNamespaceAndPath(
                TianjingFumieMod.MOD_ID,
                "textures/gui/boss/" + bossType.getPath() + "_bar.png"
        );
        float maxHealth = Math.max(foundBoss.getMaxHealth(), 1.0F);
        float health = Math.max(0.0F, Math.min(foundBoss.getHealth(), maxHealth));
        float progress = health / maxHealth;
        int fillWidth = Math.round(BAR_WIDTH * progress);
        int x = (mc.getWindow().getGuiScaledWidth() - BAR_WIDTH) / 2;
        int y = 28;

        GuiGraphics graphics = event.getGuiGraphics();
        graphics.drawCenteredString(
                mc.font,
                foundBoss.getDisplayName(),
                x + BAR_WIDTH / 2,
                y - 12,
                0xffffd6c2
        );

        if (mc.getResourceManager().getResource(barTexture).isPresent()) {
            graphics.blit(barTexture, x, y, 0, BAR_HEIGHT, BAR_WIDTH, BAR_HEIGHT,
                    TEXTURE_WIDTH, TEXTURE_HEIGHT);
            if (fillWidth > 0) {
                graphics.blit(barTexture, x, y, 0, 0, fillWidth, BAR_HEIGHT,
                        TEXTURE_WIDTH, TEXTURE_HEIGHT);
            }
        } else {
            drawFallbackBar(graphics, x, y, fillWidth);
        }

        String healthText = String.format("%.0f / %.0f", health, maxHealth);
        graphics.drawCenteredString(mc.font, healthText, x + BAR_WIDTH / 2, y + BAR_HEIGHT + 3, 0xfff2e4dc);
    }

    private static void drawFallbackBar(GuiGraphics graphics, int x, int y, int fillWidth) {
        graphics.fill(x - 2, y - 2, x + BAR_WIDTH + 2, y + BAR_HEIGHT + 2, 0xff12090d);
        graphics.fill(x - 1, y - 1, x + BAR_WIDTH + 1, y + BAR_HEIGHT + 1, 0xff8b5948);
        graphics.fill(x, y, x + BAR_WIDTH, y + BAR_HEIGHT, 0xff241319);
        if (fillWidth > 0) {
            graphics.fill(x, y, x + fillWidth, y + BAR_HEIGHT, 0xffad2634);
            graphics.fill(x, y, x + fillWidth, y + 2, 0xfff06b58);
            graphics.fill(x, y + BAR_HEIGHT - 2, x + fillWidth, y + BAR_HEIGHT, 0xff6b1425);
        }
        graphics.fill(x, y + 7, x + BAR_WIDTH, y + 9, 0x55300008);
        for (int mark = 1; mark < 4; mark++) {
            int markX = x + BAR_WIDTH * mark / 4;
            graphics.fill(markX, y + 1, markX + 1, y + BAR_HEIGHT - 1, 0x665c3540);
        }
    }
}
