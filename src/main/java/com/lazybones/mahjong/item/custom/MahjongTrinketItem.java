package com.lazybones.mahjong.item.custom;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeMod;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

public class MahjongTrinketItem extends Item implements ICurioItem {
    private final String slotId;
    private final String[] descLines;
    private final Consumer<Multimap<Attribute, AttributeModifier>> attributeSupplier;
    public final String tileId;
    //只保留：二条奔跑移速，MOVEMENT_SPEED是1.20.1原版存在属性
    private static final UUID UUID_TIAO2_MOVE = UUID.fromString("535f2680-1111-4000-aaaa-000000000002");

    public MahjongTrinketItem(Item.Properties properties,
                              String slotId,
                              String[] descLines,
                              Consumer<Multimap<Attribute, AttributeModifier>> attributeSupplier,
                              String tileId) {
        super(properties);
        this.slotId = slotId;
        this.descLines = descLines;
        this.attributeSupplier = attributeSupplier;
        this.tileId = tileId;
    }

    @Override
    public boolean canEquip(SlotContext slotContext, ItemStack stack) {
        return slotContext.identifier().equals(slotId);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(SlotContext slotContext, UUID uuid, ItemStack stack) {
        Multimap<Attribute, AttributeModifier> map = LinkedHashMultimap.create();
        if (attributeSupplier != null) {
            attributeSupplier.accept(map);
        }
        // 一条 tiao_1：方块触及距离与攻击距离 +3
        if ("tiao_1".equals(tileId)) {
            map.put(ForgeMod.BLOCK_REACH.get(),
                    new AttributeModifier(uuid, "mahjong_tiao1_block_reach", 3.0D, AttributeModifier.Operation.ADDITION));
            map.put(ForgeMod.ENTITY_REACH.get(),
                    new AttributeModifier(uuid, "mahjong_tiao1_entity_reach", 3.0D, AttributeModifier.Operation.ADDITION));
        }
        return map;
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        LivingEntity living = slotContext.entity();
        if(!(living instanceof net.minecraft.world.entity.player.Player player)) return;
        Level level = player.level();
        if(level.isClientSide) return;
        // 二条：奔跑移动速度（原版MOVEMENT_SPEED有效）
        net.minecraft.world.entity.ai.attributes.AttributeInstance moveAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if("tiao_2".equals(tileId)){
            if(moveAttr != null && moveAttr.getModifier(UUID_TIAO2_MOVE) == null){
                moveAttr.addTransientModifier(new AttributeModifier(UUID_TIAO2_MOVE,"mahjong_tiao2_move",0.20, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
        }else{
            if(moveAttr != null && moveAttr.getModifier(UUID_TIAO2_MOVE) != null){
                moveAttr.removeModifier(UUID_TIAO2_MOVE);
            }
        }
    }

    @Override
    public boolean canUnequip(SlotContext slotContext, ItemStack stack) {
        return true;
    }

    @Override
    public ICurio.DropRule getDropRule(SlotContext slotContext, DamageSource source, int lootingLevel, boolean recentlyHit, ItemStack stack) {
        return ICurio.DropRule.ALWAYS_KEEP;
    }

    @Override
    public ICurio.DropRule getDropRule(LivingEntity livingEntity, ItemStack stack) {
        return ICurio.DropRule.ALWAYS_KEEP;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        //基础提示
        for (String lineKey : descLines) {
            tooltip.add(Component.translatable(lineKey).withStyle(ChatFormatting.GRAY));
        }
        //单件效果提示，自动拼接tileId生成翻译key
        String effectKey = "tooltip.mahjong." + tileId;
        tooltip.add(Component.translatable(effectKey).withStyle(ChatFormatting.AQUA));
    }
}
