package com.lazybones.mahjong.loot;

import com.lazybones.mahjong.item.ModItems;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class MahjongChestLootModifier extends LootModifier {

    public static final float TRIGGER_CHANCE = 0.25F;

    private static final List<Item> MAHJONG_ITEM_POOL;
    static {
        MAHJONG_ITEM_POOL = new ArrayList<>();
        MAHJONG_ITEM_POOL.add(ModItems.WAN_1.get());
        MAHJONG_ITEM_POOL.add(ModItems.WAN_2.get());
        MAHJONG_ITEM_POOL.add(ModItems.WAN_3.get());
        MAHJONG_ITEM_POOL.add(ModItems.WAN_4.get());
        MAHJONG_ITEM_POOL.add(ModItems.WAN_5.get());
        MAHJONG_ITEM_POOL.add(ModItems.WAN_6.get());
        MAHJONG_ITEM_POOL.add(ModItems.WAN_7.get());
        MAHJONG_ITEM_POOL.add(ModItems.WAN_8.get());
        MAHJONG_ITEM_POOL.add(ModItems.WAN_9.get());

        MAHJONG_ITEM_POOL.add(ModItems.TONG_1.get());
        MAHJONG_ITEM_POOL.add(ModItems.TONG_2.get());
        MAHJONG_ITEM_POOL.add(ModItems.TONG_3.get());
        MAHJONG_ITEM_POOL.add(ModItems.TONG_4.get());
        MAHJONG_ITEM_POOL.add(ModItems.TONG_5.get());
        MAHJONG_ITEM_POOL.add(ModItems.TONG_6.get());
        MAHJONG_ITEM_POOL.add(ModItems.TONG_7.get());
        MAHJONG_ITEM_POOL.add(ModItems.TONG_8.get());
        MAHJONG_ITEM_POOL.add(ModItems.TONG_9.get());

        MAHJONG_ITEM_POOL.add(ModItems.TIAO_1.get());
        MAHJONG_ITEM_POOL.add(ModItems.TIAO_2.get());
        MAHJONG_ITEM_POOL.add(ModItems.TIAO_3.get());
        MAHJONG_ITEM_POOL.add(ModItems.TIAO_4.get());
        MAHJONG_ITEM_POOL.add(ModItems.TIAO_5.get());
        MAHJONG_ITEM_POOL.add(ModItems.TIAO_6.get());
        MAHJONG_ITEM_POOL.add(ModItems.TIAO_7.get());
        MAHJONG_ITEM_POOL.add(ModItems.TIAO_8.get());
        MAHJONG_ITEM_POOL.add(ModItems.TIAO_9.get());

        MAHJONG_ITEM_POOL.add(ModItems.DONG.get());
        MAHJONG_ITEM_POOL.add(ModItems.NAN.get());
        MAHJONG_ITEM_POOL.add(ModItems.XI.get());
        MAHJONG_ITEM_POOL.add(ModItems.BEI.get());

        MAHJONG_ITEM_POOL.add(ModItems.ZHONG.get());
        MAHJONG_ITEM_POOL.add(ModItems.FA.get());
        MAHJONG_ITEM_POOL.add(ModItems.BAI.get());
    }

    public static final Codec<MahjongChestLootModifier> CODEC =
            RecordCodecBuilder.create(inst -> codecStart(inst)
                    .apply(inst, MahjongChestLootModifier::new));

    public MahjongChestLootModifier(LootItemCondition[] conditionsIn) {
        super(conditionsIn);
    }

    @NotNull
    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        // 1.20.1 中 getRandom() 返回 RandomSource，不再是 java.util.Random
        if (context.getRandom().nextFloat() < TRIGGER_CHANCE) {
            Item randomTile = MAHJONG_ITEM_POOL.get(context.getRandom().nextInt(MAHJONG_ITEM_POOL.size()));
            generatedLoot.add(new ItemStack(randomTile, 1));
        }
        return generatedLoot;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}