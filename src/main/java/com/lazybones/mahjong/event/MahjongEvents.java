package com.lazybones.mahjong.event;

import com.lazybones.mahjong.MahjongMod;
import com.lazybones.mahjong.effect.MahjongEffects;
import com.lazybones.mahjong.item.ModItems;
import com.lazybones.mahjong.item.custom.MahjongTrinketItem;
import com.lazybones.mahjong.util.MahjongHuUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.event.entity.player.CriticalHitEvent;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;
import java.util.*;

@Mod.EventBusSubscriber(modid = MahjongMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MahjongEvents {
    //胡牌番种NBT存储key
    private static final String NBT_HU_ACTIVE = "mahjong_hu_active";
    //破甲计时NBT key
    private static final String NBT_ARMOR_BREAK_TICK = "mahjong.armor_break_tick";
    public static final ThreadLocal<Player> CURRENT_MERCHANT_PLAYER = ThreadLocal.withInitial(() -> null);
    // ==================== 饰品套装常量 ====================
    private static final UUID UUID_SET_TONG_ARMOR = UUID.fromString("a1000000-0000-4000-8000-000000000001");
    private static final UUID UUID_SET_TONG_MAXHEALTH = UUID.fromString("a1000000-0000-4000-8000-000000000002");
    private static final UUID UUID_SET_TONG_TOUGHNESS = UUID.fromString("a1000000-0000-4000-8000-000000000003");
    private static final UUID UUID_SET_TONG_KNOCKBACK_RESIST = UUID.fromString("a1000000-0000-4000-8000-000000000004");
    private static final String NBT_SET_ACTIVE = "mahjong_set_active";
    private static final Set<String> SET_WAN_FULL = Set.of("wan_1","wan_2","wan_3","wan_4","wan_5","wan_6","wan_7","wan_8","wan_9");
    private static final Set<String> SET_TONG_FULL = Set.of("tong_1","tong_2","tong_3","tong_4","tong_5","tong_6","tong_7","tong_8","tong_9");
    private static final Set<String> SET_TIAO_FULL = Set.of("tiao_1","tiao_2","tiao_3","tiao_4","tiao_5","tiao_6","tiao_7","tiao_8","tiao_9");
    private static final Set<String> SET_BIG_THREE = Set.of("zhong","fa","bai");
    private static final Set<String> SET_BIG_FOUR = Set.of("dong","nan","xi","bei");
    // ==================== 碰杠 副露NBT键 ====================
    private static final String NBT_PONG_COUNT = "mahjong_fu_lo.pong_count";
    private static final String NBT_KANG_COUNT = "mahjong_fu_lo.kang_count";
    private static final int MAX_FU_LO_POWER_LVL = 10;
    //----- 条子成套属性（仅移速，挖掘速度由 BreakSpeed 事件处理） -----
    private static final UUID UUID_SET_TIAO_MOVE_SPEED = UUID.fromString("d1000000-0000-4000-a000-000000000002");
    //----- 碰杠副露属性 -----
    private static final UUID UUID_FULO_MOVE_SPEED = UUID.fromString("e1000000-0000-4000-b000-000000000001");
    //----- 胡牌番种属性 -----
    private static final UUID UUID_HU_HUNYISE_MOVE = UUID.fromString("f1000000-0000-4000-c000-000000000001");
    private static final UUID UUID_HU_DAYUANSAN_HP = UUID.fromString("f1000000-0000-4000-c000-000000000002");
    private static final UUID UUID_HU_XIAOSIXI_MOVE = UUID.fromString("f1000000-0000-4000-c000-000000000003");
    private static final UUID UUID_HU_DASIXI_MOVE = UUID.fromString("f1000000-0000-4000-c000-000000000004");
    private static final UUID UUID_HU_ZIYISE_HP = UUID.fromString("f1000000-0000-4000-c000-000000000005");
    private static final UUID UUID_HU_ZIYISE_KNOCK = UUID.fromString("f1000000-0000-4000-c000-000000000006");
    //新增番种
    private static final UUID UUID_HU_SHISANYAO_HP = UUID.fromString("f1000000-0000-4000-c000-000000000007");
    private static final UUID UUID_HU_SHISANYAO_KNOCK = UUID.fromString("f1000000-0000-4000-c000-000000000008");
    private static final UUID UUID_HU_XIAOSANYUAN_HP = UUID.fromString("f1000000-0000-4000-c000-000000000009");
    private static final UUID UUID_HU_SIGANG_HP = UUID.fromString("f1000000-0000-4000-c000-00000000000a");
    private static final UUID UUID_HU_SANSETONG_MOVE = UUID.fromString("f1000000-0000-4000-c000-00000000000b");
    private static final UUID UUID_HU_DUANYAO_ATKSPD = UUID.fromString("f1000000-0000-4000-c000-00000000000c");
    //----- 单牌属性 -----
    private static final UUID UUID_WAN8_MOVE = UUID.fromString("e1000000-0000-4000-b000-000000000008");
    private static final UUID UUID_TONG9_MAXHEALTH = UUID.fromString("e1000000-0000-4000-b000-000000000009");

    /**
     * 获取玩家mahjong_hand槽全部已装备牌id集合
     */
    public static Set<String> getEquippedTileIds(Player player) {
        Set<String> set = new HashSet<>();
        CuriosApi.getCuriosInventory(player).ifPresent(curioInventory -> {
            List<SlotResult> results = curioInventory.findCurios(ModItems.MAHJONG_HAND_SLOT);
            for (SlotResult res : results) {
                ItemStack stack = res.stack();
                if (stack.getItem() instanceof MahjongTrinketItem trinket) {
                    set.add(trinket.tileId);
                }
            }
        });
        return set;
    }

    /**
     * 统计玩家mahjong_hand槽每种牌的装备数量
     */
    private static Map<String, Integer> countEquippedTiles(Player player) {
        Map<String, Integer> counts = new HashMap<>();
        CuriosApi.getCuriosInventory(player).ifPresent(curioInventory -> {
            List<SlotResult> results = curioInventory.findCurios(ModItems.MAHJONG_HAND_SLOT);
            for (SlotResult res : results) {
                ItemStack stack = res.stack();
                if (stack.getItem() instanceof MahjongTrinketItem trinket) {
                    counts.merge(trinket.tileId, 1, Integer::sum);
                }
            }
        });
        return counts;
    }

    /**
     * 实时计算碰杠副露等级：3张同牌=碰(+1)，4张同牌=杠(+2)，可累加
     */
    private static int computeFuLoLevel(Player player){
        Map<String,Integer> tileCountRaw = countEquippedTiles(player);
        int pong = 0, kang = 0;
        for(int count : tileCountRaw.values()){
            kang += count / 4;
            if(count % 4 == 3) pong++;
        }
        return Math.min(pong + kang * 2, MAX_FU_LO_POWER_LVL);
    }

    /**
     * 判断主手是否近战武器（剑/斧）
     */
    private static boolean isMeleeWeapon(ItemStack stack){
        return stack.getItem() instanceof SwordItem || stack.getItem() instanceof AxeItem;
    }

    /**
     * 检测玩家是否集齐某一套牌
     */
    private static boolean checkHasAllTiles(Set<String> equipped, Set<String> require){
        return equipped.containsAll(require);
    }

    /**
     * 替代不存在的 LivingEntity#isLarge()，简单判断大型实体
     */
    private static boolean isLargeEntity(LivingEntity entity) {
        return entity.getBbWidth() >= 1.2F || entity.getBbHeight() >= 1.8F;
    }

    private static void clearTongSetAttributes(Player player){
        var attrArmor = player.getAttribute(Attributes.ARMOR);
        var attrMaxHp = player.getAttribute(Attributes.MAX_HEALTH);
        var attrTough = player.getAttribute(Attributes.ARMOR_TOUGHNESS);
        var attrKbResist = player.getAttribute(Attributes.KNOCKBACK_RESISTANCE);
        if(attrArmor != null) attrArmor.removeModifier(UUID_SET_TONG_ARMOR);
        if(attrMaxHp != null) attrMaxHp.removeModifier(UUID_SET_TONG_MAXHEALTH);
        if(attrTough != null) attrTough.removeModifier(UUID_SET_TONG_TOUGHNESS);
        if(attrKbResist != null) attrKbResist.removeModifier(UUID_SET_TONG_KNOCKBACK_RESIST);
    }

    private static void applyTongSetAttributes(Player player){
        clearTongSetAttributes(player);
        var attrArmor = player.getAttribute(Attributes.ARMOR);
        var attrMaxHp = player.getAttribute(Attributes.MAX_HEALTH);
        var attrTough = player.getAttribute(Attributes.ARMOR_TOUGHNESS);
        var attrKbResist = player.getAttribute(Attributes.KNOCKBACK_RESISTANCE);
        if(attrArmor != null){
            attrArmor.addTransientModifier(new AttributeModifier(UUID_SET_TONG_ARMOR,"set_tong_armor",1.0D, AttributeModifier.Operation.MULTIPLY_TOTAL));
        }
        if(attrMaxHp != null){
            attrMaxHp.addTransientModifier(new AttributeModifier(UUID_SET_TONG_MAXHEALTH,"set_tong_maxhp",1.0D, AttributeModifier.Operation.MULTIPLY_TOTAL));
        }
        if(attrTough != null){
            attrTough.addTransientModifier(new AttributeModifier(UUID_SET_TONG_TOUGHNESS,"set_tong_tough",0.75D, AttributeModifier.Operation.MULTIPLY_TOTAL));
        }
        if(attrKbResist != null){
            attrKbResist.addTransientModifier(new AttributeModifier(UUID_SET_TONG_KNOCKBACK_RESIST,"set_tong_kbresist",0.85D, AttributeModifier.Operation.MULTIPLY_TOTAL));
        }
    }

    // ========== 碰杠对外静态工具方法，供对局逻辑调用 ==========
    public static int getFuLoPowerLevel(Player player){
        CompoundTag nbt = player.getPersistentData();
        int pong = nbt.getInt(NBT_PONG_COUNT);
        int kang = nbt.getInt(NBT_KANG_COUNT);
        int lvl = pong *1 + kang *2;
        return Math.min(lvl, MAX_FU_LO_POWER_LVL);
    }
    public static void addPongCount(Player player){
        CompoundTag nbt = player.getPersistentData();
        int val = nbt.getInt(NBT_PONG_COUNT);
        nbt.putInt(NBT_PONG_COUNT, val +1);
    }
    public static void addKangCount(Player player){
        CompoundTag nbt = player.getPersistentData();
        int val = nbt.getInt(NBT_KANG_COUNT);
        nbt.putInt(NBT_KANG_COUNT, val +1);
    }
    public static void clearFuLo(Player player){
        CompoundTag nbt = player.getPersistentData();
        nbt.putInt(NBT_PONG_COUNT,0);
        nbt.putInt(NBT_KANG_COUNT,0);
    }

    /**
     * 解析"当前正在查看/进行村民交易的玩家"。
     * 服务端由 PlayerContainerEvent.Open 写入 ThreadLocal；客户端没有该事件，
     * 且 MerchantOffer 的底价是客户端本地重算的，所以客户端退回本地玩家，
     * 否则九条的打折只会在服务端生效、界面永远显示原价。
     */
    public static Player getMerchantViewer(){
        Player trading = CURRENT_MERCHANT_PLAYER.get();
        if(trading != null) return trading;
        if(net.minecraftforge.fml.loading.FMLEnvironment.dist.isClient()){
            return com.lazybones.mahjong.client.MahjongClientHooks.getLocalPlayer();
        }
        return null;
    }

    //==== 属性清理工具 ====
    private static void clearSetTiaoAttributes(Player player){
        var spd = player.getAttribute(Attributes.MOVEMENT_SPEED);
        if(spd != null) spd.removeModifier(UUID_SET_TIAO_MOVE_SPEED);
    }
    private static void clearFuLoAttributes(Player player){
        var spd = player.getAttribute(Attributes.MOVEMENT_SPEED);
        if(spd != null) spd.removeModifier(UUID_FULO_MOVE_SPEED);
    }
    private static void clearHuAttributeModifiers(Player player){
        var hpAttr = player.getAttribute(Attributes.MAX_HEALTH);
        var moveAttr = player.getAttribute(Attributes.MOVEMENT_SPEED);
        var knockAttr = player.getAttribute(Attributes.KNOCKBACK_RESISTANCE);
        var atkSpdAttr = player.getAttribute(Attributes.ATTACK_SPEED);
        if(hpAttr != null){
            hpAttr.removeModifier(UUID_HU_DAYUANSAN_HP);
            hpAttr.removeModifier(UUID_HU_ZIYISE_HP);
            hpAttr.removeModifier(UUID_HU_SHISANYAO_HP);
            hpAttr.removeModifier(UUID_HU_XIAOSANYUAN_HP);
            hpAttr.removeModifier(UUID_HU_SIGANG_HP);
        }
        if(moveAttr != null){
            moveAttr.removeModifier(UUID_HU_HUNYISE_MOVE);
            moveAttr.removeModifier(UUID_HU_XIAOSIXI_MOVE);
            moveAttr.removeModifier(UUID_HU_DASIXI_MOVE);
            moveAttr.removeModifier(UUID_HU_SANSETONG_MOVE);
        }
        if(knockAttr != null){
            knockAttr.removeModifier(UUID_HU_ZIYISE_KNOCK);
            knockAttr.removeModifier(UUID_HU_SHISANYAO_KNOCK);
        }
        if(atkSpdAttr != null){
            atkSpdAttr.removeModifier(UUID_HU_DUANYAO_ATKSPD);
        }
    }

    /**
     * 全生物tick：处理破甲NBT倒计时
     */
    @SubscribeEvent
    public static void onLivingEntityTick(LivingEvent.LivingTickEvent event){
        LivingEntity living = event.getEntity();
        CompoundTag nbt = living.getPersistentData();
        int brTick = nbt.getInt(NBT_ARMOR_BREAK_TICK);
        if(brTick >0){
            brTick--;
            nbt.putInt(NBT_ARMOR_BREAK_TICK, brTick);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        Player player = event.player;
        if (player.level().isClientSide()) return;
        if (event.phase != TickEvent.Phase.END) return;
        Set<String> tileIds = getEquippedTileIds(player);
        CompoundTag nbt = player.getPersistentData();
        //白板 冷却计时
        if (tileIds.contains("bai")) {
            int cd = nbt.getInt("mahjong_bai_cd");
            if (cd > 0) nbt.putInt("mahjong_bai_cd", cd - 1);
        }
        //南风 5秒无命中清空炽焰
        if (tileIds.contains("nan")) {
            int noHitTick = nbt.getInt("mahjong_nan_nohit");
            if (noHitTick > 0) {
                noHitTick--;
                nbt.putInt("mahjong_nan_nohit", noHitTick);
                if (noHitTick <= 0) {
                    nbt.putInt("mahjong_nan_stack", 0);
                }
            }
        }
        //北风护盾冷却
        if (tileIds.contains("bei")) {
            int cd = nbt.getInt("mahjong_feng_bei_cd");
            if (cd > 0) nbt.putInt("mahjong_feng_bei_cd", cd - 1);
            int shieldTick = nbt.getInt("mahjong_fengbei_shield");
            if (shieldTick > 0) {
                shieldTick--;
                nbt.putInt("mahjong_fengbei_shield", shieldTick);
            }
        }
        //五万战意脱离战斗计时
        if (tileIds.contains("wan_5")) {
            int outCombat = nbt.getInt("mahjong_wan5_outcombat");
            if (outCombat > 0) {
                outCombat--;
                nbt.putInt("mahjong_wan5_outcombat", outCombat);
                if (outCombat <= 0) {
                    nbt.putInt("mahjong_wan5_stack", 0);
                }
            }
        }
        //三筒免疫冷却
        if (tileIds.contains("tong_3")) {
            int cd = nbt.getInt("mahjong_tong3_cd");
            if (cd > 0) nbt.putInt("mahjong_tong3_cd", cd - 1);
        }
        //八筒回血冷却
        if (tileIds.contains("tong_8")) {
            int cd = nbt.getInt("mahjong_tong8_cd");
            if (cd > 0) nbt.putInt("mahjong_tong8_cd", cd - 1);
        }
        //一筒饥饿恢复 20tick=1s
        if (tileIds.contains("tong_1")) {
            if (player.tickCount % 20 == 0) {
                var food = player.getFoodData();
                if (food.getFoodLevel() < 20) {
                    food.eat(2, 1);
                }
            }
        }
        //四筒水下呼吸
        if (tileIds.contains("tong_4")) {
            player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, false, false));
        }
        //八条夜视、清除黑暗
        if (tileIds.contains("tiao_8")) {
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 40, 0, false, false));
            if (player.hasEffect(MobEffects.DARKNESS)) {
                player.removeEffect(MobEffects.DARKNESS);
            }
        }
        //======== tiao_6 六条：手持附魔书消耗经验升级附魔等级，8秒冷却 ========
        if(tileIds.contains("tiao_6")){
            int cd = nbt.getInt("mahjong_tiao6_cd");
            if(cd > 0){
                nbt.putInt("mahjong_tiao6_cd", cd -1);
            }else{
                ItemStack mainHand = player.getMainHandItem();
                if(mainHand.getItem() instanceof EnchantedBookItem){
                    Map<Enchantment,Integer> enchantMap = EnchantmentHelper.getEnchantments(mainHand);
                    boolean changed = false;
                    for(Map.Entry<Enchantment,Integer> entry : enchantMap.entrySet()){
                        Enchantment enc = entry.getKey();
                        int lv = entry.getValue();
                        int maxLv = enc.getMaxLevel();
                        if(lv < maxLv && player.totalExperience >=15){
                            enchantMap.put(enc, lv+1);
                            player.giveExperiencePoints(-15);
                            changed = true;
                            break;
                        }
                    }
                    if(changed){
                        EnchantmentHelper.setEnchantments(enchantMap, mainHand);
                        nbt.putInt("mahjong_tiao6_cd",160);
                    }
                }
            }
        }
        // ============ 饰品常驻套装检测逻辑 ============
        Set<String> equippedTiles = getEquippedTileIds(player);
        boolean hasWanFull = checkHasAllTiles(equippedTiles, SET_WAN_FULL);
        boolean hasTongFull = checkHasAllTiles(equippedTiles, SET_TONG_FULL);
        boolean hasTiaoFull = checkHasAllTiles(equippedTiles, SET_TIAO_FULL);
        //互斥优先级：万>筒>条
        int activeOrdinalSet = 0;
        if(hasWanFull) activeOrdinalSet =1;
        else if(hasTongFull) activeOrdinalSet =2;
        else if(hasTiaoFull) activeOrdinalSet =3;
        CompoundTag pNbt = player.getPersistentData();
        int prevActive = pNbt.getInt(NBT_SET_ACTIVE);
        pNbt.putInt(NBT_SET_ACTIVE, activeOrdinalSet);
        if(activeOrdinalSet ==2){
            if(prevActive !=2){
                applyTongSetAttributes(player);
            }
        }else{
            if(prevActive ==2){
                clearTongSetAttributes(player);
            }
        }
        //条子成套：属性Modifier；村庄英雄原版无属性保留药水
        //挖掘速度由 onDigSpeedEvent 处理，这里只加移速
        clearSetTiaoAttributes(player);
        if(activeOrdinalSet ==3){
            var spdAttr = player.getAttribute(Attributes.MOVEMENT_SPEED);
            if(spdAttr != null){
                spdAttr.addTransientModifier(new AttributeModifier(UUID_SET_TIAO_MOVE_SPEED,"set_tiao_speed",0.40D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
            player.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE,40,0,false,false));
        }
        //三万 wan_3：取消近战攻击冷却
        if(tileIds.contains("wan_3")){
            player.resetAttackStrengthTicker();
        }
        //八万 wan_8：空手状态移动速度+20%
        var wan8Move = player.getAttribute(Attributes.MOVEMENT_SPEED);
        if(wan8Move != null){
            if(tileIds.contains("wan_8") && player.getMainHandItem().isEmpty()){
                if(wan8Move.getModifier(UUID_WAN8_MOVE) == null)
                    wan8Move.addTransientModifier(new AttributeModifier(UUID_WAN8_MOVE,"mahjong_wan8_move",0.20D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }else{
                wan8Move.removeModifier(UUID_WAN8_MOVE);
            }
        }
        //九筒 tong_9：最大生命+25%
        var tong9Hp = player.getAttribute(Attributes.MAX_HEALTH);
        if(tong9Hp != null){
            if(tileIds.contains("tong_9")){
                if(tong9Hp.getModifier(UUID_TONG9_MAXHEALTH) == null)
                    tong9Hp.addTransientModifier(new AttributeModifier(UUID_TONG9_MAXHEALTH,"mahjong_tong9_maxhp",0.25D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }else{
                tong9Hp.removeModifier(UUID_TONG9_MAXHEALTH);
            }
        }
        //九条 tiao_9：加快附近村民交易补货
        if(tileIds.contains("tiao_9") && player.tickCount % 20 == 0){
            for(Villager v : player.level().getEntitiesOfClass(Villager.class, player.getBoundingBox().inflate(16.0D))){
                if(v.shouldRestock()) v.restock();
            }
        }
        // ==========碰杠副露属性 ==========
        int fuLoLevel = computeFuLoLevel(player);
        clearFuLoAttributes(player);
        if(fuLoLevel >0){
            var spdAttr = player.getAttribute(Attributes.MOVEMENT_SPEED);
            double mul = Math.pow(1.12D, fuLoLevel);
            if(spdAttr != null){
                spdAttr.addTransientModifier(new AttributeModifier(UUID_FULO_MOVE_SPEED,"mahjong_fulo_speed",mul-1.0D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
        }
        // ===================== 胡牌番种检测与属性应用 =====================
        Map<String,Integer> tileCount = countEquippedTiles(player);
        Set<MahjongHuUtil.HuType> huSet = MahjongHuUtil.checkAllHu(tileCount);
        List<String> huKeyList = new ArrayList<>();
        for(MahjongHuUtil.HuType t : huSet){
            huKeyList.add(t.key);
        }
        nbt.putString(NBT_HU_ACTIVE, String.join(",", huKeyList));
        clearHuAttributeModifiers(player);
        //混一色：移速+15%
        if(huSet.contains(MahjongHuUtil.HuType.HUN_YI_SE)){
            var sp = player.getAttribute(Attributes.MOVEMENT_SPEED);
            if(sp != null){
                sp.addTransientModifier(new AttributeModifier(UUID_HU_HUNYISE_MOVE,"hu_hunyise_speed",0.15D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
        }
        //大三元：最大生命值+50%
        if(huSet.contains(MahjongHuUtil.HuType.DA_YUAN_SAN)){
            var hp = player.getAttribute(Attributes.MAX_HEALTH);
            if(hp != null){
                hp.addTransientModifier(new AttributeModifier(UUID_HU_DAYUANSAN_HP,"hu_dayuansan_hp",0.50D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
        }
        //小四喜：移速+20%
        if(huSet.contains(MahjongHuUtil.HuType.XIAO_SI_XI)){
            var sp = player.getAttribute(Attributes.MOVEMENT_SPEED);
            if(sp != null){
                sp.addTransientModifier(new AttributeModifier(UUID_HU_XIAOSIXI_MOVE,"hu_xiaosixi_speed",0.20D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
        }
        //大四喜：移速+25%
        if(huSet.contains(MahjongHuUtil.HuType.DA_SI_XI)){
            var sp = player.getAttribute(Attributes.MOVEMENT_SPEED);
            if(sp != null){
                sp.addTransientModifier(new AttributeModifier(UUID_HU_DASIXI_MOVE,"hu_dasixi_speed",0.25D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
        }
        //字一色：最大生命+40%，击退抗性+0.4
        if(huSet.contains(MahjongHuUtil.HuType.ZI_YI_SE)){
            var hp = player.getAttribute(Attributes.MAX_HEALTH);
            var kr = player.getAttribute(Attributes.KNOCKBACK_RESISTANCE);
            if(hp != null){
                hp.addTransientModifier(new AttributeModifier(UUID_HU_ZIYISE_HP,"hu_ziyise_hp",0.40D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
            if(kr != null){
                kr.addTransientModifier(new AttributeModifier(UUID_HU_ZIYISE_KNOCK,"hu_ziyise_kr",0.40D, AttributeModifier.Operation.ADDITION));
            }
        }
        //小七对：原版没有幸运属性，只能药水
        if(huSet.contains(MahjongHuUtil.HuType.XIAO_QI_DUI)){
            player.addEffect(new MobEffectInstance(MobEffects.LUCK,40,2,false,false));
        }
        //十三幺：最大生命+60%，击退抗性+0.5
        if(huSet.contains(MahjongHuUtil.HuType.SHI_SAN_YAO)){
            var hp = player.getAttribute(Attributes.MAX_HEALTH);
            var kr = player.getAttribute(Attributes.KNOCKBACK_RESISTANCE);
            if(hp != null){
                hp.addTransientModifier(new AttributeModifier(UUID_HU_SHISANYAO_HP,"hu_shisanyao_hp",0.60D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
            if(kr != null){
                kr.addTransientModifier(new AttributeModifier(UUID_HU_SHISANYAO_KNOCK,"hu_shisanyao_kr",0.50D, AttributeModifier.Operation.ADDITION));
            }
        }
        //小三元：最大生命+30%
        if(huSet.contains(MahjongHuUtil.HuType.XIAO_SAN_YUAN)){
            var hp = player.getAttribute(Attributes.MAX_HEALTH);
            if(hp != null){
                hp.addTransientModifier(new AttributeModifier(UUID_HU_XIAOSANYUAN_HP,"hu_xiaosanyuan_hp",0.30D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
        }
        //四杠子：最大生命+80%
        if(huSet.contains(MahjongHuUtil.HuType.SI_GANG)){
            var hp = player.getAttribute(Attributes.MAX_HEALTH);
            if(hp != null){
                hp.addTransientModifier(new AttributeModifier(UUID_HU_SIGANG_HP,"hu_sigang_hp",0.80D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
        }
        //三色同顺：移速+12%
        if(huSet.contains(MahjongHuUtil.HuType.SAN_SE_TONG_SHUN)){
            var sp = player.getAttribute(Attributes.MOVEMENT_SPEED);
            if(sp != null){
                sp.addTransientModifier(new AttributeModifier(UUID_HU_SANSETONG_MOVE,"hu_sansetong_speed",0.12D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
        }
        //断幺九：攻击速度+10%
        if(huSet.contains(MahjongHuUtil.HuType.DUAN_YAO)){
            var atkSpd = player.getAttribute(Attributes.ATTACK_SPEED);
            if(atkSpd != null){
                atkSpd.addTransientModifier(new AttributeModifier(UUID_HU_DUANYAO_ATKSPD,"hu_duanyao_atkspd",0.10D, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
        }
    }

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {
        LivingEntity victim = event.getEntity();
        if (!(victim instanceof Player player)) return;
        Set<String> eq = getEquippedTileIds(player);
        boolean bigThree = checkHasAllTiles(eq, SET_BIG_THREE);
        CompoundTag nbt = player.getPersistentData();
        float originalDamage = event.getAmount();
        float dmg = originalDamage;

        //破甲NBT判定，模拟降低护甲韧性
        int brTick = victim.getPersistentData().getInt(NBT_ARMOR_BREAK_TICK);
        if(brTick > 0){
            float toughness = (float) victim.getAttributeValue(Attributes.ARMOR_TOUGHNESS);
            float lost = toughness * 0.30F;
            dmg += lost * 0.25F;
        }

        //白板 bai：抵挡致死伤害
        if (eq.contains("bai")) {
            int cd = nbt.getInt("mahjong_bai_cd");
            int baiMaxCd = bigThree ? 600 : 900;
            if (cd <= 0 && player.getHealth() - dmg <= 0) {
                event.setCanceled(true);
                player.setHealth(1.0F);
                nbt.putInt("mahjong_bai_cd", baiMaxCd);
                player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1, 1);
                return;
            }
        }
        //三筒 tong_3 10%免疫伤害，7s=140tick
        if (eq.contains("tong_3")) {
            int cd = nbt.getInt("mahjong_tong3_cd");
            if (cd <= 0 && player.getRandom().nextFloat() <= 0.10F) {
                event.setCanceled(true);
                nbt.putInt("mahjong_tong3_cd", 140);
                return;
            }
        }
        //北风 bei 受击开启护盾
        if (eq.contains("bei")) {
            int cd = nbt.getInt("mahjong_feng_bei_cd");
            int shieldTick = nbt.getInt("mahjong_fengbei_shield");
            boolean bigFour = checkHasAllTiles(eq, SET_BIG_FOUR);
            int beiCdMax = bigFour ? 100 : 140;
            int shieldMaxTick = bigFour ?90 :70;
            if (shieldTick > 0) {
                //护盾持续期内，每一次受击都享受15%减伤
                dmg *= 0.85F;
            } else if (cd <= 0) {
                //护盾已结束且冷却就绪，触发新护盾
                dmg *= 0.85F;
                nbt.putInt("mahjong_feng_bei_cd", beiCdMax);
                nbt.putInt("mahjong_fengbei_shield", shieldMaxTick);
            }
        }
        //七筒 tong_7 血量低于35% 25%减伤
        if (eq.contains("tong_7")) {
            if (player.getHealth() / player.getMaxHealth() < 0.35F) {
                dmg *= 0.75F;
            }
        }
        //五筒 tong_5 50%概率抵消25%伤害
        if (eq.contains("tong_5")) {
            if (player.getRandom().nextFloat() <= 0.50F) {
                dmg *= 0.75F;
            }
        }
        //二筒 tong_2：爆炸类伤害-25%
        if (eq.contains("tong_2")) {
            var src = event.getSource();
            if (src.is(DamageTypes.EXPLOSION) || src.is(DamageTypes.PLAYER_EXPLOSION)) {
                dmg *= 0.75F;
            }
        }
        //一条 tiao_1：跌落伤害-30%
        if (eq.contains("tiao_1") && event.getSource().is(DamageTypes.FALL)) {
            dmg *= 0.70F;
        }
        //八筒 tong_8：受到伤害回复本次伤害10%血量；10s=200tick
        if (eq.contains("tong_8")) {
            int cd = nbt.getInt("mahjong_tong8_cd");
            if (cd <= 0) {
                player.heal(originalDamage * 0.10F);
                nbt.putInt("mahjong_tong8_cd", 200);
            }
        }
        //大三元：玩家受到伤害‑15%
        if(bigThree){
            dmg *=0.85F;
        }
        //====胡牌番种 受击减伤 ====
        String huRaw = player.getPersistentData().getString(NBT_HU_ACTIVE);
        Set<String> huActive = new HashSet<>(Arrays.asList(huRaw.split(",")));
        float resistMul =1.0F;
        if(huActive.contains("ping_hu")) resistMul *=0.85F;
        if(huActive.contains("qingyise")) resistMul *=0.60F;
        if(huActive.contains("dasixi")) resistMul *=0.78F;
        if(huActive.contains("ziyise")) resistMul *=0.65F;
        if(huActive.contains("sigangzi")) resistMul *=0.75F;
        dmg *= resistMul;
        event.setAmount(dmg);
    }

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        LivingEntity target = event.getEntity();
        var source = event.getSource();
        //攻击者是玩家
        if(source.getEntity() instanceof Player attacker){
            Set<String> eqAttacker = getEquippedTileIds(attacker);
            boolean bigThree = checkHasAllTiles(eqAttacker, SET_BIG_THREE);
            float dmg = event.getAmount();
            if(bigThree){
                dmg *=1.25F;
            }
            //红中 zhong：全部伤害+10%
            if(eqAttacker.contains("zhong")) dmg *=1.10F;
            //一万 wan_1：对血量高于自身最大血量的敌对生物伤害+20%
            if(eqAttacker.contains("wan_1") && target.getHealth() > attacker.getMaxHealth()) dmg *=1.20F;
            //四万 wan_4：对亡灵+25%
            if(eqAttacker.contains("wan_4") && target.getMobType() == MobType.UNDEAD) dmg *=1.25F;
            //六万 wan_6：对节肢+25%
            if(eqAttacker.contains("wan_6") && target.getMobType() == MobType.ARTHROPOD) dmg *=1.25F;
            //八万 wan_8：手持武器近战+25%
            if(eqAttacker.contains("wan_8") && isMeleeWeapon(attacker.getMainHandItem())) dmg *=1.25F;
            //九万 wan_9：血量>70%全伤害+20%
            if(eqAttacker.contains("wan_9") && attacker.getHealth() / attacker.getMaxHealth() > 0.70F) dmg *=1.20F;
            //南风 nan：每层炽焰+5%全伤害
            int nanStack = attacker.getPersistentData().getInt("mahjong_nan_stack");
            if(nanStack > 0) dmg *= (1.0F + nanStack * 0.05F);
            //五万 wan_5：战意每层+6%近战伤害（仅近战，投射物不吃）
            int wan5Stack = attacker.getPersistentData().getInt("mahjong_wan5_stack");
            if(eqAttacker.contains("wan_5") && wan5Stack > 0 && source.getDirectEntity() == attacker){
                dmg *= (1.0F + wan5Stack * 0.06F);
            }
            //西风 xi：投射物伤害+20%
            if(eqAttacker.contains("xi") && source.getDirectEntity() instanceof Projectile) dmg *=1.20F;
            //碰杠伤害倍率
            int fuLv = computeFuLoLevel(attacker);
            if(fuLv>0){
                dmg *= Math.pow(1.12F, fuLv);
            }
            //胡牌番种攻击倍率
            String huRaw = attacker.getPersistentData().getString(NBT_HU_ACTIVE);
            Set<String> huActive = new HashSet<>(Arrays.asList(huRaw.split(",")));
            float atkMul =1.0F;
            if(huActive.contains("ping_hu")) atkMul *=1.20F;
            if(huActive.contains("duiduihu")) atkMul *=1.40F;
            if(huActive.contains("qingyise")) atkMul *=1.60F;
            if(huActive.contains("hunyise")) atkMul *=1.35F;
            if(huActive.contains("dayuansan")) atkMul *=1.25F;
            if(huActive.contains("xiaosixi")) atkMul *=1.30F;
            if(huActive.contains("dasixi")) atkMul *=1.90F;
            if(huActive.contains("ziyise")) atkMul *=2.00F;
            if(huActive.contains("shisanyao")) atkMul *=2.10F;
            if(huActive.contains("jiulian")) atkMul *=2.20F;
            if(huActive.contains("qinglong")) atkMul *=1.45F;
            if(huActive.contains("sansetongshun")) atkMul *=1.30F;
            if(huActive.contains("duanyao")) atkMul *=1.22F;
            if(huActive.contains("lvyise")) atkMul *=1.35F;
            if(huActive.contains("xiaosanyuan")) atkMul *=1.18F;
            dmg *= atkMul;
            event.setAmount(dmg);
        }
        //受击者是玩家，六筒免疫火焰伤害
        if (target instanceof Player player) {
            Set<String> tileIds = getEquippedTileIds(player);
            if (tileIds.contains("tong_6")) {
                var src = event.getSource();
                if (src.is(DamageTypes.IN_FIRE) || src.is(DamageTypes.LAVA) || src.is(DamageTypes.ON_FIRE)) {
                    event.setCanceled(true);
                }
            }
        }
        //西风蚀骨：目标受到伤害+15%
        if (target.hasEffect(MahjongEffects.CORRODE.get())) {
            event.setAmount(event.getAmount() * 1.15F);
        }
    }

    //近战命中事件 LivingAttackEvent（仅做特效、标记，不修改伤害）
    @SubscribeEvent
    public static void onPlayerAttackHit(LivingAttackEvent event) {
        Entity sourceEntity = event.getSource().getEntity();
        if (!(sourceEntity instanceof Player player)) return;
        LivingEntity target = event.getEntity();
        Set<String> tileIds = getEquippedTileIds(player);
        Set<String> eq = getEquippedTileIds(player);
        boolean bigFour = checkHasAllTiles(eq, SET_BIG_FOUR);
        CompoundTag nbt = player.getPersistentData();
        //东风 dong：20%概率击退，大四喜延长缓慢2.5s
        if (tileIds.contains("dong")) {
            if (player.getRandom().nextFloat() <= 0.20F) {
                float knock = isLargeEntity(target) ? 0.3F : 0.6F;
                target.knockback(knock, player.getX() - target.getX(), player.getZ() - target.getZ());
                int slowTick = bigFour ? 110 : 60;
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, slowTick, 3));
            }
        }
        //南风 nan：命中计数，每3次命中叠一层炽焰
        if (tileIds.contains("nan")) {
            int hits = nbt.getInt("mahjong_nan_hits") + 1;
            if (hits >= 3) {
                hits = 0;
                int stack = Math.min(nbt.getInt("mahjong_nan_stack") + 1, 5);
                nbt.putInt("mahjong_nan_stack", stack);
            }
            nbt.putInt("mahjong_nan_hits", hits);
            nbt.putInt("mahjong_nan_nohit", 100);
        }
        //二万 wan_2 施加破甲标记2.5秒50tick
        if (tileIds.contains("wan_2")) {
            target.getPersistentData().putInt(NBT_ARMOR_BREAK_TICK,50);
            target.addEffect(new MobEffectInstance(MahjongEffects.ARMOR_BREAK.get(),50,0,false,false));
        }
        //红中 zhong：5%概率点燃目标3秒
        if (tileIds.contains("zhong") && player.getRandom().nextFloat() <= 0.05F) {
            target.setSecondsOnFire(3);
        }
        //胡牌绿一色：命中附加中毒II 3秒
        String huRawA = nbt.getString(NBT_HU_ACTIVE);
        if (huRawA.contains("lvyise")) {
            target.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 1, false, false));
        }
    }

    //投射物命中，西风蚀骨，大四喜延长持续时间+10s
    @SubscribeEvent
    public static void onProjectileImpact(ProjectileImpactEvent event) {
        Projectile proj = event.getProjectile();
        if (!(proj.getOwner() instanceof Player player)) return;
        var hitResult = event.getRayTraceResult();
        if (!(hitResult instanceof net.minecraft.world.phys.EntityHitResult entityHit)) {
            return;
        }
        if (!(entityHit.getEntity() instanceof LivingEntity target)) return;
        Set<String> tileIds = getEquippedTileIds(player);
        Set<String> eq = getEquippedTileIds(player);
        boolean bigFour = checkHasAllTiles(eq, SET_BIG_FOUR);
        if (tileIds.contains("xi")) {
            int corrodeTick = bigFour ? 240 :40;
            target.addEffect(new MobEffectInstance(MahjongEffects.CORRODE.get(), corrodeTick,0));
        }
    }

    //发财fa额外战利品
    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent event){
        var source = event.getSource();
        if(!(source.getEntity() instanceof Player player)) return;
        Set<String> eq = getEquippedTileIds(player);
        boolean bigThree = checkHasAllTiles(eq, SET_BIG_THREE);
        if(eq.contains("fa")){
            float faChance = bigThree ? 0.75F :0.52F;
            if(player.getRandom().nextFloat() <= faChance){
                for(var drop : event.getDrops()){
                    event.getEntity().spawnAtLocation(drop.getItem().copy());
                }
            }
        }
    }

    //生物死亡事件：五万战意
    @SubscribeEvent
    public static void onEntityDeath(LivingDeathEvent event) {
        LivingEntity dead = event.getEntity();
        var src = dead.getLastDamageSource();
        if (src == null || !(src.getEntity() instanceof Player player)) return;
        Set<String> tileIds = getEquippedTileIds(player);
        CompoundTag nbt = player.getPersistentData();
        if (tileIds.contains("wan_5") && dead instanceof Monster) {
            int stack = nbt.getInt("mahjong_wan5_stack");
            stack = Math.min(stack + 1, 5);
            nbt.putInt("mahjong_wan5_stack", stack);
            nbt.putInt("mahjong_wan5_outcombat", 140);
        }
    }

    //五条tiao_5 敌对生物经验翻倍
    @SubscribeEvent
    public static void onDropXp(LivingExperienceDropEvent event) {
        LivingEntity dead = event.getEntity();
        Player attackingPlayer = event.getAttackingPlayer();
        if(attackingPlayer == null) return;
        Set<String> tileIds = getEquippedTileIds(attackingPlayer);
        if(tileIds.contains("tiao_5") && dead instanceof Monster){
            event.setDroppedExperience(event.getDroppedExperience() * 2);
        }
    }

    //三条 tiao_3：挖掘方块15%不消耗耐久
    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        Set<String> tileIds = getEquippedTileIds(player);
        if (tileIds.contains("tiao_3")) {
            if (player.getRandom().nextFloat() <= 0.15F) {
                event.setCanceled(true);
                BlockState state = event.getState();
                player.level().destroyBlock(event.getPos(), true, player);
            }
        }
    }

    /**
     * 挖掘速度事件：整合四条与条子成套的挖掘速度加成
     * 1.20.1 Forge 没有可编辑的挖掘速度属性，只能在此事件中修改
     */
    @SubscribeEvent
    public static void onDigSpeedEvent(PlayerEvent.BreakSpeed event){
        Player player = event.getEntity();
        Set<String> tileIds = getEquippedTileIds(player);
        float speed = event.getNewSpeed();
        //四条：挖掘速度 +18%，取消空中挖掘减速惩罚
        if(tileIds.contains("tiao_4")){
            speed *= 1.18F;
            if(!player.onGround()){
                speed /= 0.3F;
            }
        }
        //条子成套：额外挖掘速度 +120%（与界面说明一致）
        boolean hasTiaoFull = checkHasAllTiles(tileIds, SET_TIAO_FULL);
        if(hasTiaoFull){
            speed *= 2.20F;
        }
        event.setNewSpeed(speed);
    }

    /**
     * tiao_2 二条：游泳速度+20%
     */
    @SubscribeEvent
    public static void onPlayerSwimBoost(LivingEvent.LivingTickEvent event){
        LivingEntity living = event.getEntity();
        if(!(living instanceof Player player)) return;
        if(player.level().isClientSide()) return;
        Set<String> tileIds = getEquippedTileIds(player);
        if(tileIds.contains("tiao_2") && player.isInWater() && !player.onGround()){
            var vec = player.getDeltaMovement();
            player.setDeltaMovement(vec.x * 1.20F, vec.y, vec.z *1.20F);
        }
    }

    @SubscribeEvent
    public static void onMerchantOpen(PlayerContainerEvent.Open event){
        if(event.getContainer() instanceof MerchantMenu){
            CURRENT_MERCHANT_PLAYER.set(event.getEntity());
        }
    }
    @SubscribeEvent
    public static void onMerchantClose(PlayerContainerEvent.Close event){
        if(event.getContainer() instanceof MerchantMenu){
            CURRENT_MERCHANT_PLAYER.remove();
        }
    }

    /**
     * 万子成套：暴击几率+50%，暴击伤害+150%
     */
    @SubscribeEvent
    public static void onCriticalHit(CriticalHitEvent event){
        Player player = null;
        try {
            java.lang.reflect.Method m = CriticalHitEvent.class.getMethod("getPlayer");
            player = (Player) m.invoke(event);
        } catch (Exception ex) {
            if (event.getTarget() instanceof Player p) {
                player = p;
            }
        }
        if (player == null) return;
        Set<String> equipped = getEquippedTileIds(player);
        boolean hasWanFull = checkHasAllTiles(equipped, SET_WAN_FULL);
        //万子成套：暴击几率+50%，暴击伤害+150%
        if(hasWanFull){
            if(!event.isVanillaCritical()){
                if(player.getRandom().nextFloat() <=0.50F){
                    event.setResult(Event.Result.ALLOW);
                }
            }
            if(event.isVanillaCritical()){
                float oldMul = event.getDamageModifier();
                event.setDamageModifier(oldMul + 1.50F);
            }
        }
        //七万 wan_7：暴击伤害+25%（不提升暴击几率）
        if(equipped.contains("wan_7") && event.isVanillaCritical()){
            float oldMul = event.getDamageModifier();
            event.setDamageModifier(oldMul + 0.25F);
        }
        //胡牌番种：九莲宝灯暴击几率+25%、清龙暴击伤害+30%
        String huRawC = player.getPersistentData().getString(NBT_HU_ACTIVE);
        if(!huRawC.isEmpty()){
            Set<String> huActiveC = new HashSet<>(Arrays.asList(huRawC.split(",")));
            if(huActiveC.contains("qinglong") && event.isVanillaCritical()){
                event.setDamageModifier(event.getDamageModifier() + 0.30F);
            }
            if(huActiveC.contains("jiulian") && !event.isVanillaCritical()){
                if(player.getRandom().nextFloat() <= 0.25F){
                    event.setResult(Event.Result.ALLOW);
                }
            }
        }
    }

    /**
     * 九筒 tong_9：受到的治疗效果+20%
     */
    @SubscribeEvent
    public static void onLivingHeal(LivingHealEvent event){
        if(event.getEntity() instanceof Player player && getEquippedTileIds(player).contains("tong_9")){
            event.setAmount(event.getAmount() * 1.20F);
        }
    }

    /**
     * curios槽校验：每种麻将牌最多装备4张，多余弹出回背包
     */
    @SubscribeEvent
    public static void validateMaxTileCount(TickEvent.PlayerTickEvent event) {
        Player player = event.player;
        if(player.level().isClientSide()) return;
        if(event.phase != TickEvent.Phase.END) return;
        CuriosApi.getCuriosInventory(player).ifPresent(curioInventory -> {
            List<SlotResult> results = curioInventory.findCurios(ModItems.MAHJONG_HAND_SLOT);
            Map<String, List<SlotResult>> tileGroups = new HashMap<>();
            for(SlotResult sr : results){
                ItemStack stack = sr.stack();
                if(stack.getItem() instanceof MahjongTrinketItem trinket){
                    tileGroups.computeIfAbsent(trinket.tileId, k->new ArrayList<>()).add(sr);
                }
            }
            for(var entry : tileGroups.entrySet()){
                List<SlotResult> list = entry.getValue();
                if(list.size() >4){
                    for(int i=4;i<list.size();i++){
                        SlotResult removeSr = list.get(i);
                        ItemStack popStack = removeSr.stack().copy();
                        curioInventory.getStacksHandler(ModItems.MAHJONG_HAND_SLOT).ifPresent(slotHandler -> {
                            int slotIndex = removeSr.slotContext().index();
                            slotHandler.getStacks().setStackInSlot(slotIndex, ItemStack.EMPTY);
                        });
                        player.addItem(popStack);
                    }
                }
            }
        });
    }
}
