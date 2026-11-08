package com.Woshi68.TianjingFumie.command;

import com.Woshi68.TianjingFumie.block.blockentity.RadiationPollutionSourceBlockEntity;
import com.Woshi68.TianjingFumie.world.pollution.PollutionTier;
import com.Woshi68.TianjingFumie.world.pollution.WorldPollutionData;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class PollutionCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("pollution")
                        .requires(src -> src.hasPermission(2))
                        .then(Commands.literal("get")
                                .executes(PollutionCommand::getPollution))
                        .then(Commands.literal("set")
                                .then(Commands.argument("value", IntegerArgumentType.integer(0))
                                        .executes(PollutionCommand::setPollution)))
        );

        dispatcher.register(
                Commands.literal("testsource")
                        .requires(src -> src.hasPermission(2))
                        .executes(PollutionCommand::testSourceActivate)
        );
    }

    private static int getPollution(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
        CommandSourceStack source = ctx.getSource();
        Level level = source.getLevel();
        WorldPollutionData data = WorldPollutionData.get(level);
        if (data == null) {
            source.sendFailure(Component.literal("无法获取污染数据"));
            return 0;
        }
        int value = data.getPollutionValue();
        PollutionTier tier = data.getPollutionTier();
        Component msg = Component.literal(String.format("当前污染值:%d | 污染层级:%s", value, tier.name()));
        source.sendSuccess(() -> msg, true);
        return 1;
    }

    private static int setPollution(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
        CommandSourceStack source = ctx.getSource();
        int targetVal = IntegerArgumentType.getInteger(ctx, "value");

        Level level = source.getLevel();
        WorldPollutionData data = WorldPollutionData.get(level);
        if (data == null) {
            source.sendFailure(Component.literal("无法获取污染数据"));
            return 0;
        }
        data.setPollutionValue(targetVal);
        PollutionTier tier = data.getPollutionTier();
        Component msg = Component.literal(String.format("污染值已设置为:%d 当前层级:%s", targetVal, tier.name()));
        source.sendSuccess(() -> msg, true);
        return 1;
    }

    private static int testSourceActivate(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
        CommandSourceStack source = ctx.getSource();
        if (!(source.getEntity() instanceof Player player)) {
            source.sendFailure(Component.literal("只能由玩家执行"));
            return 0;
        }
        HitResult hit = player.pick(10, 1.0F, false);
        if (hit.getType() != HitResult.Type.BLOCK) {
            source.sendFailure(Component.literal("你没有瞄准方块"));
            return 0;
        }
        BlockHitResult blockHit = (BlockHitResult) hit;
        BlockPos targetPos = blockHit.getBlockPos();
        Level level = player.level();
        BlockEntity be = level.getBlockEntity(targetPos);
        if (be instanceof RadiationPollutionSourceBlockEntity srcBe) {
            if (srcBe.tryActivate()) {
                source.sendSuccess(() -> Component.literal("成功激活瞄准的放射污染源"), true);
            } else {
                source.sendFailure(Component.literal("放射污染源周围6格内没有放射核心"));
            }
        } else {
            source.sendFailure(Component.literal("瞄准目标不是放射污染源"));
        }
        return 1;
    }
}