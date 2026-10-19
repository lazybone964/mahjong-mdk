package com.lazybones.mahjong.datagen;

import com.lazybones.mahjong.MahjongMod;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.common.data.ExistingFileHelper;
import top.theillusivec4.curios.api.CuriosDataProvider;

import java.util.concurrent.CompletableFuture;

public class ModCuriosProvider extends CuriosDataProvider {
    public ModCuriosProvider(PackOutput output, ExistingFileHelper fileHelper,
                             CompletableFuture<HolderLookup.Provider> registries) {
        super(MahjongMod.MOD_ID, output, fileHelper, registries);
    }

    @Override
    public void generate(HolderLookup.Provider registries, ExistingFileHelper fileHelper) {
        //麻将手牌槽，size=18，18个格子
        createSlot("mahjong_hand")
                .size(18)
                .icon(ResourceLocation.fromNamespaceAndPath(MahjongMod.MOD_ID, "slot/mahjong_hand"))
                .order(100)
                .renderToggle(true);

        //绑定玩家实体
        createEntities("mahjong_hand_entities")
                .addEntities(EntityType.PLAYER)
                .addSlots("mahjong_hand");
    }
}
