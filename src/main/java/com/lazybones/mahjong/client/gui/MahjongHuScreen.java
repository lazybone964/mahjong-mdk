package com.lazybones.mahjong.client.gui;

import com.lazybones.mahjong.item.ModItems;
import com.lazybones.mahjong.item.custom.MahjongTrinketItem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Player;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 独立的胡牌状态界面：全屏暗色遮罩 + 居中文字，不含任何物品格子或玩家模型。
 */
public class MahjongHuScreen extends Screen {
    private final List<Component> lines;

    public MahjongHuScreen(Player player) {
        super(Component.literal("麻将装备状态"));
        this.lines = buildLines(player);
    }

    private List<Component> buildLines(Player player) {
        List<Component> out = new ArrayList<>();
        CompoundTag nbt = player.getPersistentData();

        out.add(colored("=== 麻将装备状态 ===", 0xFFFFFF));
        out.add(Component.empty());

        // 套装
        int setId = nbt.getInt("mahjong_set_active");
        String setText = switch (setId) {
            case 1 -> "▷ 万子成套：暴击+50%，爆伤+150%";
            case 2 -> "▷ 筒子成套：护甲×2，生命×2，韧性+75%，击退抗性+85%";
            case 3 -> "▷ 条子成套：挖掘速度+120%，移速+40%，村庄英雄I";
            default -> "▷ 未激活套装";
        };
        out.add(colored(setText, 0xFFDD44));

        // 碰杠等级（客户端实时统计装备）
        int fuLoLvl = computeFuLoLevelClient(player);
        double mul = Math.pow(1.12, fuLoLvl);
        out.add(colored(String.format("▷ 碰杠等级：%d | 伤害×%.2f，移速×%.2f", fuLoLvl, mul, mul), 0xFFAA66));

        out.add(Component.empty());
        out.add(colored("=== 激活胡牌番种 ===", 0x88DDFF));

        String huRaw = nbt.getString("mahjong_hu_active");
        List<String> huList = new ArrayList<>();
        if (!huRaw.isBlank()) huList.addAll(Arrays.asList(huRaw.split(",")));

        if (huList.isEmpty()) {
            out.add(colored("无激活胡牌番种", 0xAAAAAA));
        } else {
            for (String huKey : huList) {
                out.add(colored(getHuDesc(huKey), 0xFFFFFF));
            }
        }
        return out;
    }

    private static Component colored(String text, int color) {
        return Component.literal(text).withStyle(Style.EMPTY.withColor(color));
    }

    private static String getHuDesc(String key) {
        return switch (key) {
            case "ping_hu" -> "• 平胡：攻击+20%，受到伤害-15%";
            case "duiduihu" -> "• 对对胡：近战伤害+40%";
            case "qingyise" -> "• 清一色：全伤害+60%，减伤40%";
            case "hunyise" -> "• 混一色：伤害+35%，移速+15%";
            case "xiaoqidui" -> "• 小七对：幸运III";
            case "dayuansan" -> "• 大三元：全伤+25%，减伤15%，生命+50%";
            case "xiaosixi" -> "• 小四喜：伤害+30%，移速+20%";
            case "dasixi" -> "• 大四喜：伤害+90%，减伤22%，移速+25%";
            case "ziyise" -> "• 字一色：伤害+100%，减伤35%，生命+40%，击退抗性+0.4";
            default -> "• " + key;
        };
    }

    /** 客户端实时统计碰杠等级：3张同牌=碰(+1)，4张同牌=杠(+2) */
    private static int computeFuLoLevelClient(Player player) {
        Map<String, Integer> counts = new HashMap<>();
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            List<SlotResult> results = inv.findCurios(ModItems.MAHJONG_HAND_SLOT);
            for (SlotResult res : results) {
                if (res.stack().getItem() instanceof MahjongTrinketItem trinket) {
                    counts.merge(trinket.tileId, 1, Integer::sum);
                }
            }
        });
        int pong = 0, kang = 0;
        for (int c : counts.values()) {
            kang += c / 4;
            if (c % 4 == 3) pong++;
        }
        return Math.min(pong + kang * 2, 10);
    }

    @Override
    public void render(GuiGraphics gui, int mouseX, int mouseY, float partialTick) {
        // 全屏暗色遮罩，完全遮住世界与人物
        gui.fill(0, 0, this.width, this.height, 0xE0101010);

        int lineHeight = 12;
        int totalHeight = lines.size() * lineHeight;
        int y = (this.height - totalHeight) / 2;

        for (Component line : lines) {
            int x = (this.width - this.font.width(line)) / 2;
            gui.drawString(this.font, line, x, y, 0xFFFFFF);
            y += lineHeight;
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
