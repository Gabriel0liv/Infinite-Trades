package com.gabri.infinitetrades;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.ChatFormatting;

public class InfiniteTradesCommands {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("infinitetrades")
            .requires(source -> source.hasPermission(2))
            .then(Commands.literal("toggle")
                .then(Commands.argument("value", BoolArgumentType.bool())
                    .executes(ctx -> {
                        boolean val = BoolArgumentType.getBool(ctx, "value");
                        InfiniteTradesConfig.ENABLED.set(val);
                        ctx.getSource().sendSuccess(() -> Component.literal("Infinite Trades: ")
                            .append(Component.literal(String.valueOf(val)).withStyle(val ? ChatFormatting.GREEN : ChatFormatting.RED)), true);
                        return 1;
                    })))
            .then(Commands.literal("tag")
                .then(Commands.argument("tagName", StringArgumentType.string())
                    .executes(ctx -> {
                        String val = StringArgumentType.getString(ctx, "tagName");
                        InfiniteTradesConfig.PLAYER_TAG.set(val);
                        ctx.getSource().sendSuccess(() -> Component.literal("Player Tag: ")
                            .append(Component.literal(val).withStyle(ChatFormatting.GOLD)), true);
                        return 1;
                    })))
            .then(Commands.literal("debug")
                .then(Commands.argument("value", BoolArgumentType.bool())
                    .executes(ctx -> {
                        boolean val = BoolArgumentType.getBool(ctx, "value");
                        
                        // Toggle debug mode in config
                        InfiniteTradesConfig.DEBUG_MODE.set(val);
                        
                        // Toggle debug tag for the player who executed the command
                        if (ctx.getSource().getEntity() instanceof Player player) {
                            if (val) {
                                player.addTag("infinitetrades_debug");
                            } else {
                                player.removeTag("infinitetrades_debug");
                            }
                        }
                        
                        ctx.getSource().sendSuccess(() -> Component.literal("Debug Mode: ")
                            .append(Component.literal(String.valueOf(val)).withStyle(val ? ChatFormatting.YELLOW : ChatFormatting.RED)), true);
                        return 1;
                    })))
            .then(Commands.literal("status")
                .executes(ctx -> {
                    boolean enabled = InfiniteTradesConfig.ENABLED.get();
                    String tag = InfiniteTradesConfig.PLAYER_TAG.get();
                    boolean debug = InfiniteTradesConfig.DEBUG_MODE.get();
                    
                    ctx.getSource().sendSuccess(() -> Component.literal("--- Infinite Trades Status ---").withStyle(ChatFormatting.AQUA), false);
                    ctx.getSource().sendSuccess(() -> Component.literal("Enabled: ").withStyle(ChatFormatting.GRAY)
                        .append(Component.literal(String.valueOf(enabled)).withStyle(enabled ? ChatFormatting.GREEN : ChatFormatting.RED)), false);
                    ctx.getSource().sendSuccess(() -> Component.literal("Player Tag: ").withStyle(ChatFormatting.GRAY)
                        .append(Component.literal(tag).withStyle(ChatFormatting.GOLD)), false);
                    ctx.getSource().sendSuccess(() -> Component.literal("Debug Mode: ").withStyle(ChatFormatting.GRAY)
                        .append(Component.literal(String.valueOf(debug)).withStyle(debug ? ChatFormatting.YELLOW : ChatFormatting.RED)), false);
                    return 1;
                }))
        );
    }
}
