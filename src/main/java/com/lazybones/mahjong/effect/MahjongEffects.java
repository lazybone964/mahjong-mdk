package com.lazybones.mahjong.effect;

import com.lazybones.mahjong.MahjongMod;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class MahjongEffects {
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, MahjongMod.MOD_ID);

    public static final RegistryObject<MobEffect> ARMOR_BREAK = EFFECTS.register("armor_break", () ->
            new SimpleMahjongEffect(MobEffectCategory.HARMFUL, 0x772222)
    );

    public static final RegistryObject<MobEffect> CORRODE = EFFECTS.register("corrode", () ->
            new SimpleMahjongEffect(MobEffectCategory.HARMFUL, 0x554411)
    );

    public static void register(net.minecraftforge.eventbus.api.IEventBus bus){
        EFFECTS.register(bus);
    }
}