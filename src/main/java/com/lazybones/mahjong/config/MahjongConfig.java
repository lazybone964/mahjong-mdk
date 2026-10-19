package com.lazybones.mahjong.config;

import com.lazybones.mahjong.MahjongMod;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;

public class MahjongConfig {
    // ==================== Builder ====================

    public static final ForgeConfigSpec SPEC;
    static {
        ForgeConfigSpec.Builder b= new ForgeConfigSpec.Builder();


        SPEC=b.build();
    }
    public static void register() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SPEC);
    }
}
