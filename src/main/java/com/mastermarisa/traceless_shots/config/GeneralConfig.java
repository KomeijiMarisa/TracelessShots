package com.mastermarisa.traceless_shots.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class GeneralConfig {
    public static ForgeConfigSpec init() {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        general(builder);
        return builder.build();
    }

    public static ForgeConfigSpec.IntValue ARROW_DESPAWN_TIME;

    private static void general(ForgeConfigSpec.Builder builder) {
        builder.push("traceless_shots");

        builder.comment("The time that arrows can exist after landing before despawn. (ticks)");
        ARROW_DESPAWN_TIME = builder.defineInRange("ArrowDespawnTime", 1200, 0, Integer.MAX_VALUE);

        builder.pop();
    }
}
