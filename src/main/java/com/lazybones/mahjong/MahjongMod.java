package com.lazybones.mahjong;

import com.lazybones.mahjong.config.MahjongConfig;
import com.lazybones.mahjong.effect.MahjongEffects;
import com.lazybones.mahjong.event.MahjongEvents;
import com.lazybones.mahjong.item.ModCreativeTabs;
import com.lazybones.mahjong.item.ModItems;
import com.lazybones.mahjong.loot.MahjongChestLootModifier;
import com.mojang.serialization.Codec;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(MahjongMod.MOD_ID)
public class MahjongMod {
    public static final String MOD_ID = "mahjong";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // 战利品修饰器 Codec 注册器（必须在类级别声明）
    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> GLM_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MOD_ID);

    public static final RegistryObject<Codec<? extends IGlobalLootModifier>> MAHJONG_CHEST_LOOT =
            GLM_SERIALIZERS.register("mahjong_chest_tile", () -> MahjongChestLootModifier.CODEC);

    public MahjongMod(FMLJavaModLoadingContext context) {
        IEventBus bus = context.getModEventBus();

        // 配置
        context.registerConfig(ModConfig.Type.COMMON, MahjongConfig.SPEC, MOD_ID + "-common.toml");

        // 物品注册
        ModItems.ITEMS.register(bus);
        // 效果注册
        MahjongEffects.EFFECTS.register(bus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(bus);

        // 战利品修饰器注册
        GLM_SERIALIZERS.register(bus);

        // 事件注册
        MinecraftForge.EVENT_BUS.register(MahjongEvents.class);
    }
}