package com.lazybones.mahjong.util;

import java.util.*;

/**
 * 麻将胡牌判定工具类，输入tileId计数Map，输出匹配的全部胡牌番种
 * tileId示例：wan_1、tong_9、tiao_3、dong、nan、zhong、fa、bai
 */
public class MahjongHuUtil {

    public enum HuType {
        PING_HU("ping_hu"),
        DUI_DUI_HU("duiduihu"),
        QING_YI_SE("qingyise"),
        HUN_YI_SE("hunyise"),
        XIAO_QI_DUI("xiaoqidui"),
        DA_YUAN_SAN("dayuansan"),
        XIAO_SI_XI("xiaosixi"),
        DA_SI_XI("dasixi"),
        ZI_YI_SE("ziyise");

        public final String key;
        HuType(String key) { this.key = key; }
    }

    private static final Set<String> WAN = Set.of("wan_1","wan_2","wan_3","wan_4","wan_5","wan_6","wan_7","wan_8","wan_9");
    private static final Set<String> TONG = Set.of("tong_1","tong_2","tong_3","tong_4","tong_5","tong_6","tong_7","tong_8","tong_9");
    private static final Set<String> TIAO = Set.of("tiao_1","tiao_2","tiao_3","tiao_4","tiao_5","tiao_6","tiao_7","tiao_8","tiao_9");
    private static final Set<String> FENG = Set.of("dong","nan","xi","bei");
    private static final Set<String> JIAN = Set.of("zhong","fa","bai");
    private static final Set<String> ZI;
    static {
        ZI = new HashSet<>(FENG);
        ZI.addAll(JIAN);
    }

    /**
     * 对外入口
     * @param tileCount 牌:数量 Map，来自 MahjongEvents.countEquippedTiles(player)
     * @return 命中的胡牌番种集合
     */
    public static Set<HuType> checkAllHu(Map<String,Integer> tileCount){
        Set<HuType> ret = new HashSet<>();
        //拷贝副本，不修改入参
        Map<String,Integer> cnt = new HashMap<>(tileCount);
        //过滤掉0计数
        cnt.entrySet().removeIf(e->e.getValue()<=0);

        if(checkXiaoQiDui(new HashMap<>(cnt))){
            ret.add(HuType.XIAO_QI_DUI);
        }

        // ---------- 条件型番种：凑齐对应刻/杠即成立，不要求整手14张成立 ----------
        if(checkDaSiXi(cnt)) ret.add(HuType.DA_SI_XI);
        if(checkXiaoSiXi(cnt)) ret.add(HuType.XIAO_SI_XI);
        if(checkDaYuanSan(cnt)) ret.add(HuType.DA_YUAN_SAN);

        // ---------- 手牌型番种：需要 4面子+1将 整手成立（杠按4张算一个面子） ----------
        if(tryCheckBaseHu(new HashMap<>(cnt))){
            //平胡基础
            ret.add(HuType.PING_HU);
            if(checkDuiDuiHu(new HashMap<>(cnt))) ret.add(HuType.DUI_DUI_HU);
            if(checkQingYiSe(new HashMap<>(cnt))) ret.add(HuType.QING_YI_SE);
            if(checkHunYiSe(new HashMap<>(cnt))) ret.add(HuType.HUN_YI_SE);
            if(checkZiYiSe(new HashMap<>(cnt))) ret.add(HuType.ZI_YI_SE);
        }
        return ret;
    }

    // ====================== 判定实现 ======================

    /** 小七对：7个对子，每种恰好2张，总牌数14 */
    private static boolean checkXiaoQiDui(Map<String,Integer> cnt){
        int total =0;
        for(int v: cnt.values()) total +=v;
        if(total !=14) return false;
        for(int v : cnt.values()){
            if(v!=2) return false;
        }
        return true;
    }

    /** 标准胡牌：4面子 + 一对将；递归回溯尝试所有可能的将，然后消刻子/顺子 */
    private static boolean tryCheckBaseHu(Map<String,Integer> cntOrigin){
        List<String> tileList = new ArrayList<>(cntOrigin.keySet());
        //遍历每一张，尝试当做【将】（消耗2张）
        for(String jiangTile : tileList){
            Map<String,Integer> cnt = new HashMap<>(cntOrigin);
            if(cnt.getOrDefault(jiangTile,0)>=2){
                cnt.put(jiangTile, cnt.get(jiangTile)-2);
                if(cnt.get(jiangTile)==0) cnt.remove(jiangTile);
                //剩下的全部消面子(刻/顺/杠)，必须是4个面子
                if(tryClearMianZi(cnt, 4)){
                    return true;
                }
            }
        }
        return false;
    }

    /** 递归：消面子，恰好消掉 need 个面子且不剩牌才算成立；优先刻子，再杠，再顺子 */
    private static boolean tryClearMianZi(Map<String,Integer> cnt, int need){
        if(cnt.isEmpty()) return need == 0;
        if(need <= 0) return false;
        //关键：必须从“最小的那张牌”起手穷举。它一定属于某个面子，
        //要么做刻/杠，要么做顺子的头，否则整手不可能胡。
        String first = Collections.min(cnt.keySet(), Comparator.comparingInt(MahjongHuUtil::tileRank));
        int num = cnt.get(first);
        //优先刻子：消耗3张
        if(num >=3){
            Map<String,Integer> next = new HashMap<>(cnt);
            next.put(first, next.get(first)-3);
            if(next.get(first)==0) next.remove(first);
            if(tryClearMianZi(next, need-1)) return true;
        }
        //杠：4张同牌也当一个面子（否则四张的牌永远消不干净）
        if(num >=4){
            Map<String,Integer> next = new HashMap<>(cnt);
            next.put(first, next.get(first)-4);
            if(next.get(first)==0) next.remove(first);
            if(tryClearMianZi(next, need-1)) return true;
        }
        //尝试顺子，只允许万/筒/条序数牌；字牌不能顺子
        if(isShuPai(first)){
            int val = getNum(first);
            String t1 = makeTile(getSuit(first), val+1);
            String t2 = makeTile(getSuit(first), val+2);
            if(cnt.containsKey(t1) && cnt.containsKey(t2)){
                Map<String,Integer> next = new HashMap<>(cnt);
                decr(next,first);
                decr(next,t1);
                decr(next,t2);
                if(tryClearMianZi(next, need-1)) return true;
            }
        }
        return false;
    }

    private static final List<String> ZI_ORDER = List.of("dong","nan","xi","bei","zhong","fa","bai");

    /** 排序权重：万 < 筒 < 条 < 字 */
    private static int tileRank(String id){
        if(id.startsWith("wan_")) return getNum(id);
        if(id.startsWith("tong_")) return 100 + getNum(id);
        if(id.startsWith("tiao_")) return 200 + getNum(id);
        int i = ZI_ORDER.indexOf(id);
        return 300 + (i < 0 ? 99 : i);
    }

    private static void decr(Map<String,Integer> map,String tile){
        map.put(tile, map.get(tile)-1);
        if(map.get(tile)==0) map.remove(tile);
    }

    private static boolean isShuPai(String tid){
        return tid.startsWith("wan_") || tid.startsWith("tong_") || tid.startsWith("tiao_");
    }
    private static String getSuit(String tid){
        return tid.split("_")[0];
    }
    private static int getNum(String tid){
        return Integer.parseInt(tid.split("_")[1]);
    }
    private static String makeTile(String suit,int num){
        return suit+"_"+num;
    }

    /** 对对胡：全部面子都是刻子，**无顺子** */
    private static boolean checkDuiDuiHu(Map<String,Integer> cnt){
        if(!tryCheckBaseHu(cnt)) return false;
        //重新解析，不能有顺子，所有面子只能刻子
        List<String> tiles = new ArrayList<>(cnt.keySet());
        for(String j : tiles){
            Map<String,Integer> m = new HashMap<>(cnt);
            if(m.getOrDefault(j,0)>=2){
                m.put(j,m.get(j)-2);
                if(m.get(j)==0) m.remove(j);
                if(allIsKeZi(m)) return true;
            }
        }
        return false;
    }
    private static boolean allIsKeZi(Map<String,Integer> cnt){
        if(cnt.isEmpty()) return true;
        // 3张=刻子，4张=杠，两者都算“面子”，不允许出现2张或1张的零头
        for(int v: cnt.values()){
            if(v != 3 && v != 4) return false;
        }
        return true;
    }

    /** 清一色：全部牌同一个花色（万 OR 筒 OR 条，**不含字牌**） */
    private static boolean checkQingYiSe(Map<String,Integer> cnt){
        if(!tryCheckBaseHu(cnt)) return false;
        String suit = null;
        for(String tid : cnt.keySet()){
            if(ZI.contains(tid)) return false;
            String s = getSuit(tid);
            if(suit == null) suit = s;
            if(!suit.equals(s)) return false;
        }
        return true;
    }

    /** 混一色：单一序数花色 + 允许字牌 */
    private static boolean checkHunYiSe(Map<String,Integer> cnt){
        if(!tryCheckBaseHu(cnt)) return false;
        String suit = null;
        for(String tid : cnt.keySet()){
            if(ZI.contains(tid)) continue;
            String s = getSuit(tid);
            if(suit == null) suit = s;
            if(!suit.equals(s)) return false;
        }
        return suit != null;
    }

    /** 大三元：中、发、白全部≥3张（刻/杠），条件型番种，不要求整手成立 */
    private static boolean checkDaYuanSan(Map<String,Integer> cnt){
        return cnt.getOrDefault("zhong",0)>=3
                && cnt.getOrDefault("fa",0)>=3
                && cnt.getOrDefault("bai",0)>=3;
    }

    /** 大四喜：东南西北四风全部≥3张（刻/杠），条件型番种，不要求整手成立 */
    private static boolean checkDaSiXi(Map<String,Integer> cnt){
        return cnt.getOrDefault("dong",0)>=3
                && cnt.getOrDefault("nan",0)>=3
                && cnt.getOrDefault("xi",0)>=3
                && cnt.getOrDefault("bei",0)>=3;
    }

    /** 小四喜：四风3个刻/杠，剩下1个风做将(=2张)，条件型番种 */
    private static boolean checkXiaoSiXi(Map<String,Integer> cnt){
        int keCount=0;
        int jiangWind=0;
        for(String f : FENG){
            int v = cnt.getOrDefault(f,0);
            if(v>=3) keCount++;
            else if(v==2) jiangWind++;
        }
        return keCount ==3 && jiangWind ==1;
    }

    /** 字一色：只有风、箭牌，**没有万筒条数字牌** */
    private static boolean checkZiYiSe(Map<String,Integer> cnt){
        if(!tryCheckBaseHu(cnt)) return false;
        for(String tid : cnt.keySet()){
            if(isShuPai(tid)) return false;
        }
        return true;
    }
}
