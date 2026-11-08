package com.Woshi68.TianjingFumie.client;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.boss.CorruptPriest;
import com.Woshi68.TianjingFumie.entity.boss.DevourerBoss;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.AABB;
import com.Woshi68.TianjingFumie.world.pollution.PollutionTier;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = TianjingFumieMod.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE,
        value = net.minecraftforge.api.distmarker.Dist.CLIENT
)
public class ClientPollutionEvents {
    @SubscribeEvent
    public static void tintPollutionAtmosphere(ViewportEvent.ComputeFogColor event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level != null && event.getCamera().getEntity() != null) {
            AABB nearby = event.getCamera().getEntity().getBoundingBox().inflate(96.0D);
            boolean priestNearby = !minecraft.level.getEntitiesOfClass(CorruptPriest.class, nearby,
                    CorruptPriest::isAlive).isEmpty();
            boolean devourerNearby = !priestNearby
                    && !minecraft.level.getEntitiesOfClass(DevourerBoss.class, nearby,
                    DevourerBoss::isAlive).isEmpty();
            if (priestNearby || devourerNearby) {
                float red = priestNearby ? 0.46F : 0.92F;
                float green = priestNearby ? 0.08F : 0.08F;
                float blue = priestNearby ? 0.78F : 0.04F;
                event.setRed(event.getRed() * 0.25F + red * 0.75F);
                event.setGreen(event.getGreen() * 0.25F + green * 0.75F);
                event.setBlue(event.getBlue() * 0.25F + blue * 0.75F);
                return;
            }
        }

        float red;
        float green;
        float blue;
        switch (ClientPollutionState.getTier()) {
            case MEDIUM -> {
                red = 0.95F;
                green = 0.42F;
                blue = 0.42F;
            }
            case HEAVY -> {
                red = 0.95F;
                green = 0.12F;
                blue = 0.12F;
            }
            case DISASTER -> {
                red = 0.72F;
                green = 0.08F;
                blue = 0.42F;
            }
            default -> {
                return;
            }
        }

        event.setRed(event.getRed() * 0.35F + red * 0.65F);
        event.setGreen(event.getGreen() * 0.35F + green * 0.65F);
        event.setBlue(event.getBlue() * 0.35F + blue * 0.65F);
    }
}
