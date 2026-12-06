package com.lazybones.mahjong.client;

import com.lazybones.mahjong.MahjongMod;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

/**
 * 麻将模组按键绑定。
 * 默认 ] 键（右方括号）：主流模组基本不占用，可在“选项-控制”中自行修改。
 */
@Mod.EventBusSubscriber(modid = MahjongMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class KeyBindings {

    /** 控制菜单里的分类名 */
    public static final String CATEGORY = "key.categories.mahjong";

    /** 打开麻将装备状态界面 */
    public static final KeyMapping OPEN_STATUS = new KeyMapping(
            "key.mahjong.open_status",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_BRACKET,
            CATEGORY
    );

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_STATUS);
    }
}
