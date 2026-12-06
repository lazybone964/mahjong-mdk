package com.lazybones.mahjong.mixin;

import com.lazybones.mahjong.event.MahjongEvents;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

/**
 * 七条 tiao_7：附近幼崽年龄增长加速35%。
 * 原来的实现直接在 ageUp 的 TAIL 里再次调用 ageUp，会无限递归导致 StackOverflow，
 * 这里用 @Unique 标记位打断递归，并且只对最近的第一个 tiao_7 玩家生效一次。
 */
@Mixin(AgeableMob.class)
public abstract class MixinAgeableEntityTiao7 {

    @Unique
    private boolean mahjong$agingBoosted = false;

    @Inject(method = "ageUp", at = @At("TAIL"))
    private void mahjong$animalGrowAccelerate(int amount, boolean playParticles, CallbackInfo ci){
        if (mahjong$agingBoosted) return;
        AgeableMob mob = (AgeableMob)(Object)this;
        if (!mob.isBaby() || amount <= 0) return;

        List<Player> nearby = mob.level().getEntitiesOfClass(Player.class, mob.getBoundingBox().inflate(16.0D));
        for (Player player : nearby) {
            if (MahjongEvents.getEquippedTileIds(player).contains("tiao_7")) {
                mahjong$agingBoosted = true;
                try {
                    mob.ageUp((int)(amount * 0.35F), playParticles);
                } finally {
                    mahjong$agingBoosted = false;
                }
                break;
            }
        }
    }
}
