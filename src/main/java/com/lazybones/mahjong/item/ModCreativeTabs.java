package com.lazybones.mahjong.item;

import com.lazybones.mahjong.MahjongMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS=
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MahjongMod.MOD_ID);
    public static final RegistryObject<CreativeModeTab> MAHJONG_TAB = CREATIVE_MODE_TABS.register("mahjong_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> ModItems.TIAO_1.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.mahjong.mahjong_tab"))
                    .displayItems((pParameters,output) -> {
                        output.accept(ModItems.WAN_1.get());
                        output.accept(ModItems.WAN_2.get());
                        output.accept(ModItems.WAN_3.get());
                        output.accept(ModItems.WAN_4.get());
                        output.accept(ModItems.WAN_5.get());
                        output.accept(ModItems.WAN_6.get());
                        output.accept(ModItems.WAN_7.get());
                        output.accept(ModItems.WAN_8.get());
                        output.accept(ModItems.WAN_9.get());
                        output.accept(ModItems.TIAO_1.get());
                        output.accept(ModItems.TIAO_2.get());
                        output.accept(ModItems.TIAO_3.get());
                        output.accept(ModItems.TIAO_4.get());
                        output.accept(ModItems.TIAO_5.get());
                        output.accept(ModItems.TIAO_6.get());
                        output.accept(ModItems.TIAO_7.get());
                        output.accept(ModItems.TIAO_8.get());
                        output.accept(ModItems.TIAO_9.get());
                        output.accept(ModItems.TONG_1.get());
                        output.accept(ModItems.TONG_2.get());
                        output.accept(ModItems.TONG_3.get());
                        output.accept(ModItems.TONG_4.get());
                        output.accept(ModItems.TONG_5.get());
                        output.accept(ModItems.TONG_6.get());
                        output.accept(ModItems.TONG_7.get());
                        output.accept(ModItems.TONG_8.get());
                        output.accept(ModItems.TONG_9.get());
                        output.accept(ModItems.DONG.get());
                        output.accept(ModItems.XI.get());
                        output.accept(ModItems.NAN.get());
                        output.accept(ModItems.BEI.get());
                        output.accept(ModItems.BAI.get());
                        output.accept(ModItems.ZHONG.get());
                        output.accept(ModItems.FA.get());
                    })
                    .build());
}
