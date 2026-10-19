package com.lazybones.mahjong.item;

import com.google.common.collect.Multimap;
import com.lazybones.mahjong.MahjongMod;
import com.lazybones.mahjong.item.custom.MahjongTrinketItem;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Consumer;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MahjongMod.MOD_ID);

    public static final String MAHJONG_HAND_SLOT = "mahjong_hand";
    private static final String[] MAHJONG_DESC = {"tooltip.mahjong.tile_hint"};

    // ========== 万子 ==========
    public static final RegistryObject<MahjongTrinketItem> WAN_1 = registerMahjong("wan_1", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> WAN_2 = registerMahjong("wan_2", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> WAN_3 = registerMahjong("wan_3", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> WAN_4 = registerMahjong("wan_4", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> WAN_5 = registerMahjong("wan_5", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> WAN_6 = registerMahjong("wan_6", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> WAN_7 = registerMahjong("wan_7", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> WAN_8 = registerMahjong("wan_8", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> WAN_9 = registerMahjong("wan_9", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);

    // ========== 筒子 ==========
    public static final RegistryObject<MahjongTrinketItem> TONG_1 = registerMahjong("tong_1", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TONG_2 = registerMahjong("tong_2", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TONG_3 = registerMahjong("tong_3", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TONG_4 = registerMahjong("tong_4", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TONG_5 = registerMahjong("tong_5", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TONG_6 = registerMahjong("tong_6", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TONG_7 = registerMahjong("tong_7", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TONG_8 = registerMahjong("tong_8", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TONG_9 = registerMahjong("tong_9", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);

    // ========== 条子 ==========
    public static final RegistryObject<MahjongTrinketItem> TIAO_1 = registerMahjong("tiao_1", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TIAO_2 = registerMahjong("tiao_2", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TIAO_3 = registerMahjong("tiao_3", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TIAO_4 = registerMahjong("tiao_4", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TIAO_5 = registerMahjong("tiao_5", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TIAO_6 = registerMahjong("tiao_6", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TIAO_7 = registerMahjong("tiao_7", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TIAO_8 = registerMahjong("tiao_8", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> TIAO_9 = registerMahjong("tiao_9", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);

    // ========== 风牌 东南西北 ==========
    public static final RegistryObject<MahjongTrinketItem> DONG = registerMahjong("dong", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> NAN = registerMahjong("nan", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> XI = registerMahjong("xi", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> BEI = registerMahjong("bei", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);

    // ========== 箭牌 中发白 ==========
    public static final RegistryObject<MahjongTrinketItem> ZHONG = registerMahjong("zhong", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> FA = registerMahjong("fa", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);
    public static final RegistryObject<MahjongTrinketItem> BAI = registerMahjong("bai", MAHJONG_HAND_SLOT, MAHJONG_DESC, null);


    /**
     * 模仿registerTrinket，注册麻将牌
     */
    private static RegistryObject<MahjongTrinketItem> registerMahjong(String tileId,
                                                                      String slotId,
                                                                      String[] descKeys,
                                                                      Consumer<Multimap<Attribute, AttributeModifier>> attrs) {
        return ITEMS.register(tileId, () -> new MahjongTrinketItem(
                new Item.Properties().stacksTo(1),
                slotId,
                descKeys,
                attrs,
                tileId
        ));
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
