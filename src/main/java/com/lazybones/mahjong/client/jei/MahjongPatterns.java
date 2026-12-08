package com.lazybones.mahjong.client.jei;

import com.lazybones.mahjong.item.ModItems;
import com.lazybones.mahjong.item.custom.MahjongTrinketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * 麻将牌型图鉴的数据源：每一个条目就是 JEI 里的一页。
 * 这里只做“展示用”的静态数据，实际判定仍然由 MahjongHuUtil / MahjongEvents 负责，
 * 所以改数值时两边要一起改，别让图鉴和实际效果对不上。
 */
public final class MahjongPatterns {

    public enum Kind { PATTERN, SET }

    public record Pattern(String id, Kind kind, String name, String composition, String effect,
                          boolean generic, Set<String> tileIds, List<ItemStack> display) {
        /** 这一牌型需要多少张牌（display 里各条目 count 之和） */
        public int totalTiles() {
            int total = 0;
            for (ItemStack stack : display) total += stack.getCount();
            return total;
        }
    }

    private static final List<Pattern> ALL = build();

    private MahjongPatterns() {}

    public static List<Pattern> all() {
        return ALL;
    }

    private static ItemStack t(RegistryObject<MahjongTrinketItem> item, int count) {
        return new ItemStack(item.get(), count);
    }

    private static List<Pattern> build() {
        List<Pattern> l = new ArrayList<>();

        // ==================== 番种 ====================

        l.add(new Pattern("ping_hu", Kind.PATTERN, "平胡",
                "4 组面子（顺子或刻子）+ 1 对将，共 14 张",
                "攻击 +20%，受到伤害 -15%",
                true, Set.of(),
                List.of(t(ModItems.WAN_1, 1), t(ModItems.WAN_2, 1), t(ModItems.WAN_3, 1),
                        t(ModItems.WAN_4, 1), t(ModItems.WAN_5, 1), t(ModItems.WAN_6, 1),
                        t(ModItems.TONG_1, 1), t(ModItems.TONG_2, 1), t(ModItems.TONG_3, 1),
                        t(ModItems.TIAO_7, 1), t(ModItems.TIAO_8, 1), t(ModItems.TIAO_9, 1),
                        t(ModItems.DONG, 2))));

        l.add(new Pattern("duiduihu", Kind.PATTERN, "对对胡",
                "4 组刻子或杠 + 1 对将，不允许顺子，14 张起",
                "近战伤害 +40%",
                true, Set.of(),
                List.of(t(ModItems.DONG, 3), t(ModItems.NAN, 3), t(ModItems.XI, 3),
                        t(ModItems.BEI, 3), t(ModItems.ZHONG, 2))));

        l.add(new Pattern("qingyise", Kind.PATTERN, "清一色",
                "全部手牌为同一花色（万 / 筒 / 条），不含任何字牌",
                "全部伤害 +60%，受到伤害 -40%",
                true, Set.of(),
                List.of(t(ModItems.WAN_1, 1), t(ModItems.WAN_2, 1), t(ModItems.WAN_3, 1),
                        t(ModItems.WAN_4, 1), t(ModItems.WAN_5, 1), t(ModItems.WAN_6, 1),
                        t(ModItems.WAN_7, 1), t(ModItems.WAN_8, 1), t(ModItems.WAN_9, 1),
                        t(ModItems.WAN_1, 1), t(ModItems.WAN_2, 1), t(ModItems.WAN_3, 1),
                        t(ModItems.WAN_4, 1), t(ModItems.WAN_5, 1))));

        l.add(new Pattern("hunyise", Kind.PATTERN, "混一色",
                "单一序数花色 + 字牌（可以带风牌与箭牌）",
                "伤害 +35%，移动速度 +15%",
                true, Set.of(),
                List.of(t(ModItems.WAN_1, 1), t(ModItems.WAN_2, 1), t(ModItems.WAN_3, 1),
                        t(ModItems.WAN_4, 1), t(ModItems.WAN_5, 1), t(ModItems.WAN_6, 1),
                        t(ModItems.WAN_7, 1), t(ModItems.WAN_8, 1), t(ModItems.WAN_9, 1),
                        t(ModItems.DONG, 3), t(ModItems.NAN, 2))));

        l.add(new Pattern("xiaoqidui", Kind.PATTERN, "小七对",
                "7 个对子，共 14 张；杠可以算作两对",
                "幸运 III",
                true, Set.of(),
                List.of(t(ModItems.WAN_1, 2), t(ModItems.WAN_4, 2), t(ModItems.TONG_2, 2),
                        t(ModItems.TONG_7, 2), t(ModItems.TIAO_3, 2), t(ModItems.TIAO_8, 2),
                        t(ModItems.DONG, 2))));

        l.add(new Pattern("dayuansan", Kind.PATTERN, "大三元",
                "红中、发财、白板各 3 张（刻子或杠）",
                "全部伤害 +25%，受到伤害 -15%，最大生命 +50%",
                false, Set.of("zhong", "fa", "bai"),
                List.of(t(ModItems.ZHONG, 3), t(ModItems.FA, 3), t(ModItems.BAI, 3))));

        l.add(new Pattern("xiaosixi", Kind.PATTERN, "小四喜",
                "三张风牌各 3 张（刻子或杠），第四种风牌 2 张作将",
                "伤害 +30%，移动速度 +20%",
                false, Set.of("dong", "nan", "xi", "bei"),
                List.of(t(ModItems.DONG, 3), t(ModItems.NAN, 3), t(ModItems.XI, 3), t(ModItems.BEI, 2))));

        l.add(new Pattern("dasixi", Kind.PATTERN, "大四喜",
                "东、南、西、北各 3 张以上（刻子或杠）",
                "伤害 +90%，受到伤害 -22%，移动速度 +25%",
                false, Set.of("dong", "nan", "xi", "bei"),
                List.of(t(ModItems.DONG, 3), t(ModItems.NAN, 3), t(ModItems.XI, 3), t(ModItems.BEI, 3))));

        l.add(new Pattern("ziyise", Kind.PATTERN, "字一色",
                "全部手牌都是字牌（风牌 + 箭牌），不含任何序数牌",
                "伤害 +100%，受到伤害 -35%，最大生命 +40%，击退抗性 +0.4",
                false, Set.of("dong", "nan", "xi", "bei", "zhong", "fa", "bai"),
                List.of(t(ModItems.DONG, 3), t(ModItems.NAN, 3), t(ModItems.XI, 3),
                        t(ModItems.BEI, 3), t(ModItems.ZHONG, 2))));

        // ==================== 成套 ====================

        l.add(new Pattern("shisanyao", Kind.PATTERN, "十三幺",
                "一万九万、一筒九筒、一条九条、东南西北中发白各 1 张",
                "伤害 +110%，最大生命 +60%，击退抗性 +0.5",
                false, Set.of("wan_1", "wan_9", "tong_1", "tong_9", "tiao_1", "tiao_9",
                        "dong", "nan", "xi", "bei", "zhong", "fa", "bai"),
                List.of(t(ModItems.WAN_1, 1), t(ModItems.WAN_9, 1), t(ModItems.TONG_1, 1),
                        t(ModItems.TONG_9, 1), t(ModItems.TIAO_1, 1), t(ModItems.TIAO_9, 1),
                        t(ModItems.DONG, 1), t(ModItems.NAN, 1), t(ModItems.XI, 1),
                        t(ModItems.BEI, 1), t(ModItems.ZHONG, 1), t(ModItems.FA, 1),
                        t(ModItems.BAI, 1))));

        l.add(new Pattern("jiulian", Kind.PATTERN, "九莲宝灯",
                "同一花色：1 和 9 各 3 张，2 到 8 各至少 1 张",
                "伤害 +120%，暴击率 +25%",
                false, Set.of("wan_1", "wan_2", "wan_3", "wan_4", "wan_5", "wan_6", "wan_7", "wan_8", "wan_9",
                        "tong_1", "tong_2", "tong_3", "tong_4", "tong_5", "tong_6", "tong_7", "tong_8", "tong_9",
                        "tiao_1", "tiao_2", "tiao_3", "tiao_4", "tiao_5", "tiao_6", "tiao_7", "tiao_8", "tiao_9"),
                List.of(t(ModItems.WAN_1, 3), t(ModItems.WAN_9, 3), t(ModItems.WAN_2, 1),
                        t(ModItems.WAN_3, 1), t(ModItems.WAN_4, 1), t(ModItems.WAN_5, 1),
                        t(ModItems.WAN_6, 1), t(ModItems.WAN_7, 1), t(ModItems.WAN_8, 1))));

        l.add(new Pattern("qinglong", Kind.PATTERN, "清龙",
                "同一花色的 1 到 9 各至少 1 张（一气通贯）",
                "伤害 +45%，暴击伤害 +30%",
                false, Set.of("wan_1", "wan_2", "wan_3", "wan_4", "wan_5", "wan_6", "wan_7", "wan_8", "wan_9",
                        "tong_1", "tong_2", "tong_3", "tong_4", "tong_5", "tong_6", "tong_7", "tong_8", "tong_9",
                        "tiao_1", "tiao_2", "tiao_3", "tiao_4", "tiao_5", "tiao_6", "tiao_7", "tiao_8", "tiao_9"),
                List.of(t(ModItems.WAN_1, 1), t(ModItems.WAN_2, 1), t(ModItems.WAN_3, 1),
                        t(ModItems.WAN_4, 1), t(ModItems.WAN_5, 1), t(ModItems.WAN_6, 1),
                        t(ModItems.WAN_7, 1), t(ModItems.WAN_8, 1), t(ModItems.WAN_9, 1))));

        l.add(new Pattern("sansetongshun", Kind.PATTERN, "三色同顺",
                "万、筒、条各有一组相同数字的连续三张",
                "伤害 +30%，移动速度 +12%",
                false, Set.of("wan_1", "wan_2", "wan_3", "wan_4", "wan_5", "wan_6", "wan_7", "wan_8", "wan_9",
                        "tong_1", "tong_2", "tong_3", "tong_4", "tong_5", "tong_6", "tong_7", "tong_8", "tong_9",
                        "tiao_1", "tiao_2", "tiao_3", "tiao_4", "tiao_5", "tiao_6", "tiao_7", "tiao_8", "tiao_9"),
                List.of(t(ModItems.WAN_1, 1), t(ModItems.WAN_2, 1), t(ModItems.WAN_3, 1),
                        t(ModItems.TONG_1, 1), t(ModItems.TONG_2, 1), t(ModItems.TONG_3, 1),
                        t(ModItems.TIAO_1, 1), t(ModItems.TIAO_2, 1), t(ModItems.TIAO_3, 1))));

        l.add(new Pattern("duanyao", Kind.PATTERN, "断幺九",
                "14 张以上，且全部是 2 到 8 的序数牌，不含幺九与字牌",
                "伤害 +22%，攻击速度 +10%",
                false, Set.of("wan_2", "wan_3", "wan_4", "wan_5", "wan_6", "wan_7", "wan_8",
                        "tong_2", "tong_3", "tong_4", "tong_5", "tong_6", "tong_7", "tong_8",
                        "tiao_2", "tiao_3", "tiao_4", "tiao_5", "tiao_6", "tiao_7", "tiao_8"),
                List.of(t(ModItems.WAN_2, 1), t(ModItems.WAN_3, 1), t(ModItems.WAN_4, 1),
                        t(ModItems.WAN_5, 1), t(ModItems.WAN_6, 1), t(ModItems.WAN_7, 1),
                        t(ModItems.WAN_8, 1), t(ModItems.TONG_2, 1), t(ModItems.TONG_3, 1),
                        t(ModItems.TONG_4, 1), t(ModItems.TONG_5, 1), t(ModItems.TONG_6, 1),
                        t(ModItems.TONG_7, 1), t(ModItems.TONG_8, 1))));

        l.add(new Pattern("lvyise", Kind.PATTERN, "绿一色",
                "14 张以上，只用二条、三条、四条、六条、八条与发财",
                "伤害 +35%，命中附带中毒 II",
                false, Set.of("tiao_2", "tiao_3", "tiao_4", "tiao_6", "tiao_8", "fa"),
                List.of(t(ModItems.TIAO_2, 3), t(ModItems.TIAO_3, 3), t(ModItems.TIAO_4, 3),
                        t(ModItems.TIAO_6, 3), t(ModItems.FA, 2))));

        l.add(new Pattern("xiaosanyuan", Kind.PATTERN, "小三元",
                "红中、发财、白板中两组各 3 张，第三组 2 张作将",
                "伤害 +18%，最大生命 +30%",
                false, Set.of("zhong", "fa", "bai"),
                List.of(t(ModItems.ZHONG, 3), t(ModItems.FA, 3), t(ModItems.BAI, 2))));

        l.add(new Pattern("sigangzi", Kind.PATTERN, "四杠子",
                "四种牌各凑满 4 张（即 4 个杠）",
                "最大生命 +80%，受到伤害 -25%",
                false, Set.of("wan_1", "wan_2", "wan_3", "wan_4", "wan_5", "wan_6", "wan_7", "wan_8", "wan_9",
                        "tong_1", "tong_2", "tong_3", "tong_4", "tong_5", "tong_6", "tong_7", "tong_8", "tong_9",
                        "tiao_1", "tiao_2", "tiao_3", "tiao_4", "tiao_5", "tiao_6", "tiao_7", "tiao_8", "tiao_9",
                        "dong", "nan", "xi", "bei", "zhong", "fa", "bai"),
                List.of(t(ModItems.DONG, 4), t(ModItems.NAN, 4), t(ModItems.XI, 4), t(ModItems.BEI, 4))));

        l.add(new Pattern("set_wan", Kind.SET, "万子成套",
                "一万到九万各装备 1 张",
                "暴击率 +50%，暴击伤害 +150%",
                false, Set.of("wan_1", "wan_2", "wan_3", "wan_4", "wan_5", "wan_6", "wan_7", "wan_8", "wan_9"),
                List.of(t(ModItems.WAN_1, 1), t(ModItems.WAN_2, 1), t(ModItems.WAN_3, 1),
                        t(ModItems.WAN_4, 1), t(ModItems.WAN_5, 1), t(ModItems.WAN_6, 1),
                        t(ModItems.WAN_7, 1), t(ModItems.WAN_8, 1), t(ModItems.WAN_9, 1))));

        l.add(new Pattern("set_tong", Kind.SET, "筒子成套",
                "一筒到九筒各装备 1 张",
                "护甲 ×2，最大生命 ×2，韧性 +75%，击退抗性 +85%",
                false, Set.of("tong_1", "tong_2", "tong_3", "tong_4", "tong_5", "tong_6", "tong_7", "tong_8", "tong_9"),
                List.of(t(ModItems.TONG_1, 1), t(ModItems.TONG_2, 1), t(ModItems.TONG_3, 1),
                        t(ModItems.TONG_4, 1), t(ModItems.TONG_5, 1), t(ModItems.TONG_6, 1),
                        t(ModItems.TONG_7, 1), t(ModItems.TONG_8, 1), t(ModItems.TONG_9, 1))));

        l.add(new Pattern("set_tiao", Kind.SET, "条子成套",
                "一条到九条各装备 1 张",
                "挖掘速度 +120%，移动速度 +40%，村庄英雄 I",
                false, Set.of("tiao_1", "tiao_2", "tiao_3", "tiao_4", "tiao_5", "tiao_6", "tiao_7", "tiao_8", "tiao_9"),
                List.of(t(ModItems.TIAO_1, 1), t(ModItems.TIAO_2, 1), t(ModItems.TIAO_3, 1),
                        t(ModItems.TIAO_4, 1), t(ModItems.TIAO_5, 1), t(ModItems.TIAO_6, 1),
                        t(ModItems.TIAO_7, 1), t(ModItems.TIAO_8, 1), t(ModItems.TIAO_9, 1))));

        return List.copyOf(l);
    }
}