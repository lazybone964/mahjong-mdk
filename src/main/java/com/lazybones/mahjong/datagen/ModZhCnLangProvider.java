package com.lazybones.mahjong.datagen;

import com.lazybones.mahjong.MahjongMod;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModZhCnLangProvider extends LanguageProvider {
    public ModZhCnLangProvider(PackOutput output) {
        super(output, MahjongMod.MOD_ID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        add("tooltip.mahjong.tile_hint", "麻将牌，放入麻将手牌饰品槽生效");
        add("curios.identifier.mahjong_hand", "麻将手牌槽");
        add("curios.modifiers.mahjong_hand", "佩戴麻将手牌时：");
        add("curios.mahjong_hand", "麻将手牌");
        add("tag.item.curios.mahjong_hand", "麻将手牌");
        add("gui.jei.category.tagInformation.mahjong_hand", "麻将手牌");
        add("jei.mahjong.pattern", "麻将牌型图鉴");

        //===== 物品名称 =====
        //万子
        add("item.mahjong.wan_1", "一万");
        add("item.mahjong.wan_2", "二万");
        add("item.mahjong.wan_3", "三万");
        add("item.mahjong.wan_4", "四万");
        add("item.mahjong.wan_5", "五万");
        add("item.mahjong.wan_6", "六万");
        add("item.mahjong.wan_7", "七万");
        add("item.mahjong.wan_8", "八万");
        add("item.mahjong.wan_9", "九万");
        //筒子
        add("item.mahjong.tong_1", "一筒");
        add("item.mahjong.tong_2", "二筒");
        add("item.mahjong.tong_3", "三筒");
        add("item.mahjong.tong_4", "四筒");
        add("item.mahjong.tong_5", "五筒");
        add("item.mahjong.tong_6", "六筒");
        add("item.mahjong.tong_7", "七筒");
        add("item.mahjong.tong_8", "八筒");
        add("item.mahjong.tong_9", "九筒");
        //条子
        add("item.mahjong.tiao_1", "一条");
        add("item.mahjong.tiao_2", "二条");
        add("item.mahjong.tiao_3", "三条");
        add("item.mahjong.tiao_4", "四条");
        add("item.mahjong.tiao_5", "五条");
        add("item.mahjong.tiao_6", "六条");
        add("item.mahjong.tiao_7", "七条");
        add("item.mahjong.tiao_8", "八条");
        add("item.mahjong.tiao_9", "九条");
        //风牌
        add("item.mahjong.dong", "东风");
        add("item.mahjong.nan", "南风");
        add("item.mahjong.xi", "西风");
        add("item.mahjong.bei", "北风");
        //箭牌
        add("item.mahjong.zhong", "红中");
        add("item.mahjong.fa", "发财");
        add("item.mahjong.bai", "白板");

        add("itemGroup.mahjong.mahjong_tab", "麻将");

        //===== 单件牌效果Tooltip =====
        //箭牌
        add("tooltip.mahjong.zhong", "全部伤害+10%，攻击有5%概率点燃目标3秒");
        add("tooltip.mahjong.fa", "击杀生物有52%概率获得一份额外基础战利品，不会复制Boss稀有掉落");
        add("tooltip.mahjong.bai", "每45秒抵挡一次致命伤害，触发后将血量锁至1点");

        //风牌
        add("tooltip.mahjong.dong", "近战命中20%概率击退敌人，并施加3秒缓慢IV；大型生物击退力度减半");
        add("tooltip.mahjong.nan", "每3次命中叠加一层【炽焰】，每层+5%全伤害；最多5层；5秒无命中清空层数");
        add("tooltip.mahjong.xi", "投射物伤害+20%；投射物命中施加【蚀骨】，目标受到伤害+15%，持续2秒");
        add("tooltip.mahjong.bei", "受到攻击获得朔风护盾：15%伤害减免，持续3.5秒；能力拥有7秒冷却");

        //万子
        add("tooltip.mahjong.wan_1", "对血量高于自身最大血量的敌对生物伤害+20%");
        add("tooltip.mahjong.wan_2", "近战命中必定施加【破甲】，降低目标30%护甲韧性，持续2.5秒");
        add("tooltip.mahjong.wan_3", "取消近战攻击冷却，每次鼠标点击均可打出满威力攻击");
        add("tooltip.mahjong.wan_4", "对亡灵类生物伤害+25%");
        add("tooltip.mahjong.wan_5", "击杀敌对生物叠加【战意】，每层+6%近战伤害；最多5层；脱离战斗7秒清空");
        add("tooltip.mahjong.wan_6", "对节肢类生物伤害+25%");
        add("tooltip.mahjong.wan_7", "暴击伤害+25%，不提升暴击触发几率");
        add("tooltip.mahjong.wan_8", "手持武器：近战伤害+25%；空手状态：移动速度+20%");
        add("tooltip.mahjong.wan_9", "自身血量高于70%时全部伤害+20%，血量低于阈值增益失效");

        //筒子
        add("tooltip.mahjong.tong_1", "每秒恢复1点饱和度、2点饥饿值，不可超出饥饿上限");
        add("tooltip.mahjong.tong_2", "受到爆炸类伤害降低25%");
        add("tooltip.mahjong.tong_3", "受到伤害时有10%概率完全免疫本次伤害，拥有7秒冷却");
        add("tooltip.mahjong.tong_4", "常驻获得水下呼吸效果");
        add("tooltip.mahjong.tong_5", "受到任意伤害，50%概率抵消本次伤害的25%");
        add("tooltip.mahjong.tong_6", "完全免疫火焰与熔岩伤害，不会被点燃");
        add("tooltip.mahjong.tong_7", "血量低于35%获得25%伤害减免，血量回升增益消失");
        add("tooltip.mahjong.tong_8", "每次受到伤害回复该次伤害10%的生命值，效果10秒冷却");
        add("tooltip.mahjong.tong_9", "最大生命值提升25%，受到的全部治疗效果提升20%");

        //条子
        add("tooltip.mahjong.tiao_1", "方块与实体交互距离+3格，跌落伤害降低30%");
        add("tooltip.mahjong.tiao_2", "奔跑移动速度+20%，游泳移动速度+20%");
        add("tooltip.mahjong.tiao_3", "挖掘方块时有15%概率不消耗工具耐久");
        add("tooltip.mahjong.tiao_4", "挖掘速度+18%；空中挖掘不再承受挖掘减速惩罚");
        add("tooltip.mahjong.tiao_5", "击杀敌对生物获得的经验翻倍");
        add("tooltip.mahjong.tiao_6", "主手手持附魔书可消耗经验提升附魔等级；不可超过原版附魔上限，拥有8秒冷却");
        add("tooltip.mahjong.tiao_7", "周围作物、树苗、动物幼崽成长速度提升35%");
        add("tooltip.mahjong.tiao_8", "常驻夜视效果，完全免疫黑暗debuff");
        add("tooltip.mahjong.tiao_9", "和村民交易时购买价格降低20%，加快村民交易冷却刷新");
        //胡牌番种提示
        add("hu.ping_hu","【胡‑平胡】4组顺子+将牌：攻击伤害+20%，受到伤害‑15%");
        add("hu.duiduihu","【胡‑对对胡】4刻子+将牌：近战伤害大幅提升");
        add("hu.qingyise","【胡‑清一色】单一花色胡牌：全伤害、防御巨额提升");
        add("hu.hunyise","【胡‑混一色】序数花色+字牌：伤害提升，移动加速");
        add("hu.xiaoqidui","【胡‑小七对】七对子：幸运大幅提升");
        add("hu.dayuansan","【胡‑大三元】中发白三刻：高额攻击，提升最大生命");
        add("hu.xiaosixi","【胡‑小四喜】三风刻+风将：攻击、移速提升");
        add("hu.dasixi","【胡‑大四喜】四风全刻：巨额攻击，高额减伤，移速提升");
        add("hu.ziyise","【胡‑字一色】仅字牌胡牌：毁灭性攻击，高额伤害减免");
        //debuff效果翻译
        add("effect.mahjong.armor_break", "破甲");
        add("effect.mahjong.corrode", "蚀骨");
        add("effect.mahjong.armor_break.description", "护甲韧性降低30%，受到物理伤害提高");
        add("effect.mahjong.corrode.description", "受到所有伤害增加15%");
        //按键绑定
        add("key.categories.mahjong", "麻将");
        add("key.mahjong.open_status", "打开麻将装备状态");
    }
}
