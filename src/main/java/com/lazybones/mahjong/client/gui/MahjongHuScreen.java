package com.lazybones.mahjong.client.gui;

import com.lazybones.mahjong.item.ModItems;
import com.lazybones.mahjong.item.custom.MahjongTrinketItem;
import com.lazybones.mahjong.util.MahjongHuUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Player;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 独立的胡牌状态界面：全屏暗色遮罩 + 居中文字，不含任何物品格子或玩家模型。
 * 所有数据都在客户端按“当前实际装备的牌”实时统计，不读服务端 NBT，
 * 避免出现“服务端算出来了、界面显示不出来”的情况。
 */
public class MahjongHuScreen extends Screen {

    private static final List<String> WAN = List.of("wan_1","wan_2","wan_3","wan_4","wan_5","wan_6","wan_7","wan_8","wan_9");
    private static final List<String> TONG = List.of("tong_1","tong_2","tong_3","tong_4","tong_5","tong_6","tong_7","tong_8","tong_9");
    private static final List<String> TIAO = List.of("tiao_1","tiao_2","tiao_3","tiao_4","tiao_5","tiao_6","tiao_7","tiao_8","tiao_9");
    private static final List<String> ZI = List.of("dong","nan","xi","bei","zhong","fa","bai");

    private final List<Component> lines;

    public MahjongHuScreen(Player player) {
        super(Component.literal("麻将装备状态"));
        this.lines = buildLines(player);
    }

    private List<Component> buildLines(Player player) {
        List<Component> out = new ArrayList<>();
        Map<String, Integer> counts = collectTileCounts(player);

        out.add(colored("=== 麻将装备状态 ===", 0xFFFFFF));
        out.add(Component.empty());

        // 套装（客户端按实际装备判定，互斥优先级 万 > 筒 > 条，与服务端一致）
        String setText;
        if (counts.keySet().containsAll(WAN)) {
            setText = "▷ 万子成套：暴击+50%，爆伤+150%";
        } else if (counts.keySet().containsAll(TONG)) {
            setText = "▷ 筒子成套：护甲×2，生命×2，韧性+75%，击退抗性+85%";
        } else if (counts.keySet().containsAll(TIAO)) {
            setText = "▷ 条子成套：挖掘速度+120%，移速+40%，村庄英雄I";
        } else {
            setText = "▷ 未激活套装";
        }
        out.add(colored(setText, 0xFFDD44));

        // 碰杠等级：3张=碰(+1)，4张=杠(+2)
        int fuLoLvl = computeFuLoLevel(counts);
        double mul = Math.pow(1.12, fuLoLvl);
        out.add(colored(String.format("▷ 碰杠等级：%d | 伤害×%.2f，移速×%.2f", fuLoLvl, mul, mul), 0xFFAA66));

        int total = 0;
        for (int v : counts.values()) total += v;
        out.add(colored(String.format("▷ 手牌：%d 张（标准胡牌 14 张，每个杠额外 +1 张）", total), 0xAAAAAA));

        out.add(Component.empty());
        out.add(colored("=== 牌型明细 ===", 0x99FF99));
        List<String> shown = new ArrayList<>();
        for (String id : sortedIds(counts)) {
            int c = counts.get(id);
            if (c >= 2) shown.add(tileName(id) + "×" + c + "（" + (c >= 4 ? "杠" : c == 3 ? "刻子" : "对子") + "）");
        }
        if (shown.isEmpty()) {
            out.add(colored("未装备麻将牌", 0xAAAAAA));
        } else {
            out.add(colored(String.join("  ", shown), 0xFFFFFF));
        }

        out.add(Component.empty());
        out.add(colored("=== 激活胡牌番种 ===", 0x88DDFF));
        Set<MahjongHuUtil.HuType> huSet = MahjongHuUtil.checkAllHu(counts);
        if (huSet.isEmpty()) {
            out.add(colored("无激活胡牌番种", 0xAAAAAA));
        } else {
            for (MahjongHuUtil.HuType t : huSet) {
                out.add(colored(getHuDesc(t.key), 0xFFFFFF));
            }
        }
        return out;
    }

    private static Map<String, Integer> collectTileCounts(Player player) {
        Map<String, Integer> counts = new HashMap<>();
        CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
            List<SlotResult> results = inv.findCurios(ModItems.MAHJONG_HAND_SLOT);
            for (SlotResult res : results) {
                if (res.stack().getItem() instanceof MahjongTrinketItem trinket) {
                    counts.merge(trinket.tileId, 1, Integer::sum);
                }
            }
        });
        return counts;
    }

    /** 3张同牌=碰(+1)，4张同牌=杠(+2)，上限10级 */
    private static int computeFuLoLevel(Map<String, Integer> counts) {
        int pong = 0, kang = 0;
        for (int c : counts.values()) {
            kang += c / 4;
            if (c % 4 == 3) pong++;
        }
        return Math.min(pong + kang * 2, 10);
    }

    private static List<String> sortedIds(Map<String, Integer> counts) {
        List<String> ids = new ArrayList<>(counts.keySet());
        ids.sort(Comparator.comparingInt(MahjongHuScreen::tileOrder));
        return ids;
    }

    private static int tileOrder(String id) {
        int i = WAN.indexOf(id);
        if (i >= 0) return i;
        i = TONG.indexOf(id);
        if (i >= 0) return 10 + i;
        i = TIAO.indexOf(id);
        if (i >= 0) return 20 + i;
        i = ZI.indexOf(id);
        if (i >= 0) return 30 + i;
        return 99;
    }

    private static String tileName(String id) {
        String[] parts = id.split("_");
        if (parts.length == 2) {
            int n = Integer.parseInt(parts[1]);
            String num = switch (n) {
                case 1 -> "一"; case 2 -> "二"; case 3 -> "三"; case 4 -> "四"; case 5 -> "五";
                case 6 -> "六"; case 7 -> "七"; case 8 -> "八"; default -> "九";
            };
            return switch (parts[0]) {
                case "wan" -> num + "万";
                case "tong" -> num + "筒";
                case "tiao" -> num + "条";
                default -> id;
            };
        }
        return switch (id) {
            case "dong" -> "东风";
            case "nan" -> "南风";
            case "xi" -> "西风";
            case "bei" -> "北风";
            case "zhong" -> "红中";
            case "fa" -> "发财";
            case "bai" -> "白板";
            default -> id;
        };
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
            case "shisanyao" -> "• 十三幺：伤害+110%，生命+60%，击退抗性+0.5";
            case "jiulian" -> "• 九莲宝灯：伤害+120%，暴击率+25%";
            case "qinglong" -> "• 清龙：伤害+45%，暴击伤害+30%";
            case "sansetongshun" -> "• 三色同顺：伤害+30%，移速+12%";
            case "duanyao" -> "• 断幺九：伤害+22%，攻击速度+10%";
            case "lvyise" -> "• 绿一色：伤害+35%，命中附中毒II";
            case "xiaosanyuan" -> "• 小三元：伤害+18%，生命+30%";
            case "sigangzi" -> "• 四杠子：生命+80%，减伤25%";
            default -> "• " + key;
        };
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
