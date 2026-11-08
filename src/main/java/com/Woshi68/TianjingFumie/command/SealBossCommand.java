package com.Woshi68.TianjingFumie.command;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.util.BossSpawnHelper;
import com.Woshi68.TianjingFumie.util.PlayerSealData;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TianjingFumieMod.MOD_ID)
public class SealBossCommand {
    @SubscribeEvent
    public static void registerCmd(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> disp = event.getDispatcher();

        disp.register(Commands.literal("unlockseal")
                .requires(src -> src.hasPermission(2))
                .executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    if (!(src.getEntity() instanceof Player p)) {
                        src.sendFailure(Component.literal("仅玩家可用"));
                        return 0;
                    }
                    boolean success = PlayerSealData.unlockOneLayer(p);
                    int layer = PlayerSealData.getSealLayer(p);
                    if (success) {
                        src.sendSuccess(() -> Component.literal("成功解锁第"+layer+"层封印"), true);
                    } else {
                        src.sendFailure(Component.literal("你已解锁全部3层封印 无法继续解锁 "));
                    }
                    return success ? 1 : 0;
                })
        );

        disp.register(Commands.literal("summonboss")
                .requires(src -> src.hasPermission(2))
                .executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    if (!(src.getEntity() instanceof Player p)) {
                        src.sendFailure(Component.literal("仅玩家可用"));
                        return 0;
                    }
                    boolean success = BossSpawnHelper.trySpawnBoss(p);
                    if (success) {
                        src.sendSuccess(() -> Component.literal("吞噬者已在远处基岩平台生成"), true);
                    } else {
                        src.sendFailure(Component.literal("你尚未解锁任何封印 无法召唤BOSS"));
                    }
                    return success ? 1 : 0;
                })
        );

        disp.register(Commands.literal("sealinfo")
                .requires(src -> src.hasPermission(0))
                .executes(ctx -> {
                    CommandSourceStack src = ctx.getSource();
                    if (!(src.getEntity() instanceof Player p)) {
                        src.sendFailure(Component.literal("仅玩家可用"));
                        return 0;
                    }
                    int layer = PlayerSealData.getSealLayer(p);
                    float dmgReduce = layer * PlayerSealData.PER_LAYER_DMG_DOWN * 100;
                    float dmgAdd = layer * PlayerSealData.PER_LAYER_DMG_UP * 100;
                    int healthAdd = layer * PlayerSealData.PER_LAYER_HEART;
                    src.sendSuccess(() -> Component.literal(
                            "当前封印层数:"+layer+"/3\n" +
                                    "额外生命值:+"+healthAdd+"\n" +
                                    "伤害减免:"+dmgReduce+"%\n" +
                                    "输出增伤:"+dmgAdd+"%"
                    ), false);
                    return 1;
                })
        );
    }
}