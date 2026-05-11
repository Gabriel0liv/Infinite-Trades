package com.gabri.infinitetrades;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/**
 * Handles merchant interactions and infinite trades using Forge events.
 */
@SuppressWarnings("all")
public class VillagerHandler {

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getTarget() instanceof AbstractVillager merchant) {
            Player player = event.getEntity();
            if (player == null || player.level().isClientSide()) return;
            
            // Check if infinite trades is enabled
            if (!InfiniteTradesConfig.ENABLED.get()) return;
            
            // Get the configured tag
            String tag = normalizeTag(InfiniteTradesConfig.PLAYER_TAG.get());
            if (tag.isEmpty()) return;
            
            // Check if player has the required tag
            if (!player.getTags().contains(tag)) return;
            
            // Reset all trade uses
            MerchantOffers offers = merchant.getOffers();
            if (offers != null && !offers.isEmpty()) {
                offers.forEach(offer -> offer.resetUses());
                
                // Debug message
                if (InfiniteTradesConfig.DEBUG_MODE.get() && player.getTags().contains("infinitetrades_debug")) {
                    Component debugMsg = Component.literal("[Infinite Trades] ")
                        .withStyle(ChatFormatting.GREEN)
                        .append(Component.literal("Trade uses reset for ")
                            .withStyle(ChatFormatting.GRAY))
                        .append(Component.literal(merchant.getName().getString())
                            .withStyle(ChatFormatting.GOLD));
                    player.sendSystemMessage(debugMsg);
                }
            }
        }
    }

    private static String normalizeTag(String value) {
        if (value == null) return "";
        String trimmed = value.trim();
        if (trimmed.length() >= 2 && trimmed.startsWith("\"") && trimmed.endsWith("\"")) {
            trimmed = trimmed.substring(1, trimmed.length() - 1);
        }
        return trimmed;
    }
}
