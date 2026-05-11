package com.gabri.infinitetrades;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(InfiniteTrades.MODID)
public class InfiniteTrades {
    public static final String MODID = "infinitetrades";

    public InfiniteTrades() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, InfiniteTradesConfig.SPEC);
        MinecraftForge.EVENT_BUS.register(VillagerHandler.class);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @net.minecraftforge.eventbus.api.SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        InfiniteTradesCommands.register(event.getDispatcher());
    }
}
