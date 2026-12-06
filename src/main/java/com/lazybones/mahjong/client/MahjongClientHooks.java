package com.lazybones.mahjong.client;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

/**
 * 客户端侧的取玩家工具，避免在公共代码里直接引用客户端类。
 */
public final class MahjongClientHooks {

    private MahjongClientHooks() {}

    /** 客户端本地玩家；未进世界或界面中也可能为空 */
    public static Player getLocalPlayer() {
        Minecraft mc = Minecraft.getInstance();
        return mc == null ? null : mc.player;
    }
}
