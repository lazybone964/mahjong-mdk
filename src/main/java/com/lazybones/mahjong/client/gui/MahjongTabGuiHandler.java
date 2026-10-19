package com.lazybones.mahjong.client.gui;

import com.lazybones.mahjong.MahjongMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import static net.minecraftforge.api.distmarker.Dist.CLIENT;

@Mod.EventBusSubscriber(modid = MahjongMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = CLIENT)
public class MahjongTabGuiHandler {

    @SubscribeEvent
    public static void onInventoryInit(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof InventoryScreen invScreen)) return;
        // 按钮坐标，放在Curios标签旁边；20×20大小，替换原来文字按钮
        int btnX = invScreen.getGuiLeft() + 150;
        int btnY = invScreen.getGuiTop() - 14;

        Button iconBtn = new ItemIconButton(btnX, btnY, btn -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null) {
                mc.setScreen(new MahjongHuScreen(mc.player));
            }
        });
        event.addListener(iconBtn);
    }
}
