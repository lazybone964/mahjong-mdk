package com.lazybones.mahjong.datagen;

import com.lazybones.mahjong.MahjongMod;
import com.lazybones.mahjong.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MahjongMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        //万子
        basicItem(ModItems.WAN_1.get());
        basicItem(ModItems.WAN_2.get());
        basicItem(ModItems.WAN_3.get());
        basicItem(ModItems.WAN_4.get());
        basicItem(ModItems.WAN_5.get());
        basicItem(ModItems.WAN_6.get());
        basicItem(ModItems.WAN_7.get());
        basicItem(ModItems.WAN_8.get());
        basicItem(ModItems.WAN_9.get());

        //筒子
        basicItem(ModItems.TONG_1.get());
        basicItem(ModItems.TONG_2.get());
        basicItem(ModItems.TONG_3.get());
        basicItem(ModItems.TONG_4.get());
        basicItem(ModItems.TONG_5.get());
        basicItem(ModItems.TONG_6.get());
        basicItem(ModItems.TONG_7.get());
        basicItem(ModItems.TONG_8.get());
        basicItem(ModItems.TONG_9.get());

        //条子
        basicItem(ModItems.TIAO_1.get());
        basicItem(ModItems.TIAO_2.get());
        basicItem(ModItems.TIAO_3.get());
        basicItem(ModItems.TIAO_4.get());
        basicItem(ModItems.TIAO_5.get());
        basicItem(ModItems.TIAO_6.get());
        basicItem(ModItems.TIAO_7.get());
        basicItem(ModItems.TIAO_8.get());
        basicItem(ModItems.TIAO_9.get());

        //风牌
        basicItem(ModItems.DONG.get());
        basicItem(ModItems.NAN.get());
        basicItem(ModItems.XI.get());
        basicItem(ModItems.BEI.get());

        //箭牌
        basicItem(ModItems.ZHONG.get());
        basicItem(ModItems.FA.get());
        basicItem(ModItems.BAI.get());
    }
}
