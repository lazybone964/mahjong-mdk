package com.lazybones.mahjong.datagen;

import com.lazybones.mahjong.MahjongMod;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModEnUsLangProvider extends LanguageProvider {
    public ModEnUsLangProvider(PackOutput output) {
        super(output, MahjongMod.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("tooltip.mahjong.tile_hint", "Mahjong tile, place into mahjong‑hand curios slot");
        add("curios.identifier.mahjong_hand", "Mahjong Hand");
        add("curios.modifiers.mahjong_hand", "When worn as Mahjong Hand:");
        add("curios.mahjong_hand", "Mahjong Hand");
        add("tag.item.curios.mahjong_hand", "Mahjong Hand");
        add("gui.jei.category.tagInformation.mahjong_hand", "Mahjong Hand");
        add("jei.mahjong.pattern", "Mahjong Pattern Guide");

        //万子 Wan
        add("item.mahjong.wan_1", "1‑Man");
        add("item.mahjong.wan_2", "2‑Man");
        add("item.mahjong.wan_3", "3‑Man");
        add("item.mahjong.wan_4", "4‑Man");
        add("item.mahjong.wan_5", "5‑Man");
        add("item.mahjong.wan_6", "6‑Man");
        add("item.mahjong.wan_7", "7‑Man");
        add("item.mahjong.wan_8", "8‑Man");
        add("item.mahjong.wan_9", "9‑Man");
        //筒子 Pin
        add("item.mahjong.tong_1", "1‑Pin");
        add("item.mahjong.tong_2", "2‑Pin");
        add("item.mahjong.tong_3", "3‑Pin");
        add("item.mahjong.tong_4", "4‑Pin");
        add("item.mahjong.tong_5", "5‑Pin");
        add("item.mahjong.tong_6", "6‑Pin");
        add("item.mahjong.tong_7", "7‑Pin");
        add("item.mahjong.tong_8", "8‑Pin");
        add("item.mahjong.tong_9", "9‑Pin");
        //条子 Sou
        add("item.mahjong.tiao_1", "1‑Sou");
        add("item.mahjong.tiao_2", "2‑Sou");
        add("item.mahjong.tiao_3", "3‑Sou");
        add("item.mahjong.tiao_4", "4‑Sou");
        add("item.mahjong.tiao_5", "5‑Sou");
        add("item.mahjong.tiao_6", "6‑Sou");
        add("item.mahjong.tiao_7", "7‑Sou");
        add("item.mahjong.tiao_8", "8‑Sou");
        add("item.mahjong.tiao_9", "9‑Sou");
        //风牌 Wind
        add("item.mahjong.dong", "East Wind");
        add("item.mahjong.nan", "South Wind");
        add("item.mahjong.xi", "West Wind");
        add("item.mahjong.bei", "North Wind");
        //箭牌 Dragon
        add("item.mahjong.zhong", "Red Dragon");
        add("item.mahjong.fa", "Green Dragon");
        add("item.mahjong.bai", "White Dragon");

        add("itemGroup.mahjong.mahjong_tab", "Mahjong");

        //==== Tooltip effects ====
        add("tooltip.mahjong.zhong", "+10% all damage, 5% chance to ignite target for 3s");
        add("tooltip.mahjong.fa", "52% chance to drop extra basic loot on kill, excludes boss rare drops");
        add("tooltip.mahjong.bai", "Blocks fatal damage every 45s, sets health to 1 on trigger");

        add("tooltip.mahjong.dong", "20% knockback + Slowness IV 3s on melee‑hit, reduced knockback for large mobs");
        add("tooltip.mahjong.nan", "Stack Blaze on every 3 hits, +5% all‑damage per stack, max 5 stacks; clears after 5s no‑hit");
        add("tooltip.mahjong.xi", "+20% projectile damage; apply Corrode(+15% incoming damage) for 2s on projectile hit");
        add("tooltip.mahjong.bei", "On‑hit gain 15% damage reduction for 3.5s, 7s cooldown");

        add("tooltip.mahjong.wan_1", "+20% damage vs enemies whose HP higher than your max health");
        add("tooltip.mahjong.wan_2", "Melee‑hit apply Armor‑Break:‑30% armor toughness for 2.5s");
        add("tooltip.mahjong.wan_3", "Removes melee attack cooldown, every click deals full‑power attack");
        add("tooltip.mahjong.wan_4", "+25% damage against undead mobs");
        add("tooltip.mahjong.wan_5", "Gain Fighting‑Spirit on kill, +6% melee‑damage per stack, max5; clear after 7s out‑of‑combat");
        add("tooltip.mahjong.wan_6", "+25% damage against arthropod mobs");
        add("tooltip.mahjong.wan_7", "+25% critical‑hit damage, does not raise crit chance");
        add("tooltip.mahjong.wan_8", "Wield weapon:+25% melee damage; bare‑hand:+20% movement speed");
        add("tooltip.mahjong.wan_9", "+20% all‑damage when HP>70%, bonus deactivate below threshold");

        add("tooltip.mahjong.tong_1", "Restore 1 saturation,2 hunger per second, cannot exceed hunger cap");
        add("tooltip.mahjong.tong_2", "‑25% incoming explosion damage");
        add("tooltip.mahjong.tong_3", "10% chance to completely negate incoming damage,7s cooldown");
        add("tooltip.mahjong.tong_4", "Permanent water‑breathing effect");
        add("tooltip.mahjong.tong_5", "50% chance to negate 25% of incoming damage");
        add("tooltip.mahjong.tong_6", "Full immunity to fire/lava damage, cannot be ignited");
        add("tooltip.mahjong.tong_7", "+25% damage‑reduction while HP <35%, bonus vanish when HP recovers");
        add("tooltip.mahjong.tong_8", "Heal 10% of taken damage when hurt, 10s cooldown");
        add("tooltip.mahjong.tong_9", "+25% max health, +20% incoming healing effectiveness");

        add("tooltip.mahjong.tiao_1", "+3 block & entity reach,‑30% fall damage");
        add("tooltip.mahjong.tiao_2", "+20% running speed, +20% swimming speed");
        add("tooltip.mahjong.tiao_3", "15% chance to prevent tool durability cost upon block‑break");
        add("tooltip.mahjong.tiao_4", "+18% mining speed; no mining‑slowdown penalty while airborne");
        add("tooltip.mahjong.tiao_5", "Double experience dropped from killing hostile mobs");
        add("tooltip.mahjong.tiao_6", "Consume XP to upgrade enchanted‑book in main‑hand, cannot exceed vanilla max‑level, 8s cooldown");
        add("tooltip.mahjong.tiao_7", "+35% growth‑speed for nearby crops, saplings & baby‑animals");
        add("tooltip.mahjong.tiao_8", "Permanent night‑vision, complete immunity to Darkness debuff");
        add("tooltip.mahjong.tiao_9", "20% discount on villager trades, speeds‑up villager trade‑cooldown refresh");
        add("hu.ping_hu","[Hu‑All Sequences] +20% damage,‑15% incoming damage");
        add("hu.duiduihu","[Hu‑All Triplets] Greatly increase melee damage");
        add("hu.qingyise","[Hu‑One Suit] Huge boost to damage & defense");
        add("hu.hunyise","[Hu‑Mixed Suit] Damage boost and speed boost");
        add("hu.xiaoqidui","[Hu‑Seven Pairs] Great luck boost");
        add("hu.dayuansan","[Hu‑Big Three Dragons] High damage & max health");
        add("hu.xiaosixi","[Hu‑Small Four Winds] Damage & movement speed");
        add("hu.dasixi","[Hu‑Big Four Winds] Massive damage, resistance, speed");
        add("hu.ziyise","[Hu‑All Honors] Devastating damage and heavy damage resistance");
        add("effect.mahjong.armor_break", "Armor Break");
        add("effect.mahjong.corrode", "Corrode");
        add("effect.mahjong.armor_break.description", "Reduces armor toughness by 30%, incoming physical damage increased");
        add("effect.mahjong.corrode.description", "Take 15% extra damage from all sources");
        //Key bindings
        add("key.categories.mahjong", "Mahjong");
        add("key.mahjong.open_status", "Open Mahjong Status");
    }
}
