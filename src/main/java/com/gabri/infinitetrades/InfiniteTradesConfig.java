package com.gabri.infinitetrades;

import net.minecraftforge.common.ForgeConfigSpec;

public class InfiniteTradesConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.BooleanValue ENABLED;
    public static final ForgeConfigSpec.ConfigValue<String> PLAYER_TAG;
    public static final ForgeConfigSpec.BooleanValue DEBUG_MODE;

    static {
        BUILDER.push("General Settings");
        
        ENABLED = BUILDER
                .comment("Enable or disable the infinite trading system.")
                .define("enabled", true);
        
        PLAYER_TAG = BUILDER
                .comment("The player tag that allows for infinite trading with villagers.")
                .define("playerTag", "infinite_trades");
        
        DEBUG_MODE = BUILDER
                .comment("Enable debug messages for infinite trade interactions.")
                .define("debugMode", false);
        
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
