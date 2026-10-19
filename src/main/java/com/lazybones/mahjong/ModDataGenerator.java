package com.lazybones.mahjong;

import com.lazybones.mahjong.datagen.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(modid = MahjongMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModDataGenerator {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        //服务端
        generator.addProvider(event.includeServer(), new ModCuriosProvider(output, existingFileHelper, lookupProvider));
        generator.addProvider(event.includeServer(),
                new ModItemTagsProvider(
                        output,
                        lookupProvider,
                        CompletableFuture.completedFuture(TagsProvider.TagLookup.empty()),
                        existingFileHelper
                ));

        //客户端
        generator.addProvider(event.includeClient(), new ModItemModelProvider(output, existingFileHelper));
        generator.addProvider(event.includeClient(), new ModEnUsLangProvider(output));
        generator.addProvider(event.includeClient(), new ModZhCnLangProvider(output));
    }
}
