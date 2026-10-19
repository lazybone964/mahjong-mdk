package com.lazybones.mahjong.datagen;

import com.lazybones.mahjong.MahjongMod;
import com.lazybones.mahjong.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput pOutput,
                               CompletableFuture<HolderLookup.Provider> pLookupProvider,
                               CompletableFuture<TagLookup<Block>> pBlockTags,
                               @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, MahjongMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // curios槽标签：mahjong_hand，对应我们的麻将手牌槽
        TagKey<Item> mahjongHandTag = ItemTags.create(ResourceLocation.fromNamespaceAndPath("curios", "mahjong_hand"));

        // 把全部34张麻将牌加入tag
        this.tag(mahjongHandTag)
                .add(ModItems.WAN_1.get(),
                        ModItems.WAN_2.get(),
                        ModItems.WAN_3.get(),
                        ModItems.WAN_4.get(),
                        ModItems.WAN_5.get(),
                        ModItems.WAN_6.get(),
                        ModItems.WAN_7.get(),
                        ModItems.WAN_8.get(),
                        ModItems.WAN_9.get(),

                        ModItems.TONG_1.get(),
                        ModItems.TONG_2.get(),
                        ModItems.TONG_3.get(),
                        ModItems.TONG_4.get(),
                        ModItems.TONG_5.get(),
                        ModItems.TONG_6.get(),
                        ModItems.TONG_7.get(),
                        ModItems.TONG_8.get(),
                        ModItems.TONG_9.get(),

                        ModItems.TIAO_1.get(),
                        ModItems.TIAO_2.get(),
                        ModItems.TIAO_3.get(),
                        ModItems.TIAO_4.get(),
                        ModItems.TIAO_5.get(),
                        ModItems.TIAO_6.get(),
                        ModItems.TIAO_7.get(),
                        ModItems.TIAO_8.get(),
                        ModItems.TIAO_9.get(),

                        ModItems.DONG.get(),
                        ModItems.NAN.get(),
                        ModItems.XI.get(),
                        ModItems.BEI.get(),

                        ModItems.ZHONG.get(),
                        ModItems.FA.get(),
                        ModItems.BAI.get()
                );
    }
}
