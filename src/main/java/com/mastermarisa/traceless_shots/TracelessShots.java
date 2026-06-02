package com.mastermarisa.traceless_shots;

import com.mastermarisa.traceless_shots.config.GeneralConfig;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(TracelessShots.MOD_ID)
public class TracelessShots {
    public static final String MOD_ID = "traceless_shots";

    public TracelessShots() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, GeneralConfig.init());
    }
}
