package com.lazybones.mahjong.client.gui;

import com.lazybones.mahjong.item.ModItems;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class ItemIconButton extends Button {
    private static final ItemStack ICON_STACK = new ItemStack(ModItems.TIAO_1.get());

    public ItemIconButton(int x, int y, OnPress onPress) {
        super(x, y, 20, 20, Component.empty(), onPress, Button.DEFAULT_NARRATION);
        // 用原版机制设置 Tooltip，替代手动重写 renderTooltip
        this.setTooltip(Tooltip.create(Component.translatable("tooltip.mahjong.status_button")));
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.renderItem(ICON_STACK, getX() + 2, getY() + 2);
    }
}