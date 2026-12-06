package com.lazybones.mahjong.client;

import com.lazybones.mahjong.MahjongMod;
import com.lazybones.mahjong.client.gui.MahjongHuScreen;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * 按键处理：游戏中按 ] 打开麻将装备状态界面。
 * 只在没有打开任何界面（mc.screen == null）时响应，避免和背包、聊天、其它模组界面抢按键。
 */
@Mod.EventBusSubscriber(modid = MahjongMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MahjongKeyHandler {

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        while (KeyBindings.OPEN_STATUS.consumeClick()) {
            if (mc.player == null) continue;
            // 已有界面打开时不抢占，交给原界面自己处理
            if (mc.screen != null) continue;
            if (mc.player.isDeadOrDying()) continue;
            mc.setScreen(new MahjongHuScreen(mc.player));
            break;
        }
    }
}
