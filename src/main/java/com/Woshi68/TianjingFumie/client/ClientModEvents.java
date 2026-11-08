package com.Woshi68.TianjingFumie.client;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.item.tool.EvolvedHolySword;
import com.Woshi68.TianjingFumie.sound.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = TianjingFumieMod.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE,
        value = net.minecraftforge.api.distmarker.Dist.CLIENT
)
public class ClientModEvents {
    @SubscribeEvent
    public static void onSwordAttack(InputEvent.InteractionKeyMappingTriggered event) {
        if (!event.isAttack()) return;

        Player player = Minecraft.getInstance().player;
        if (player == null
                || Minecraft.getInstance().screen != null
                || player.isSpectator()
                || !(player.getMainHandItem().getItem() instanceof EvolvedHolySword)
                || !ModSounds.EVOLVED_HOLY_SWORD_SWING.isPresent()) {
            return;
        }

        float randomPitch = 0.9F + player.getRandom().nextFloat() * 0.2F;
        player.playSound(
                ModSounds.EVOLVED_HOLY_SWORD_SWING.get(),
                1.0F,
                randomPitch
        );
    }
}
