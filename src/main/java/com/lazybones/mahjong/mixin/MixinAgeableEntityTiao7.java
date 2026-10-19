package com.lazybones.mahjong.mixin;

import com.lazybones.mahjong.event.MahjongEvents;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AgeableMob.class)
public abstract class MixinAgeableEntityTiao7 {

    @Inject(method = "ageUp", at = @At("TAIL"))
    private void mahjong$animalGrowAccelerate(int amount, boolean playParticles, CallbackInfo ci){
        AgeableMob mob = (AgeableMob)(Object)this;
        // 注意：这里需要你自己记录最近伤害源/交互玩家；简易实现：当附近存在装备tiao_7玩家时加速
        mob.level().getEntitiesOfClass(Player.class, mob.getBoundingBox().inflate(16)).forEach(player -> {
            var tiles = MahjongEvents.getEquippedTileIds(player);
            if(tiles.contains("tiao_7")){
                mob.ageUp((int)(amount * 0.35F), playParticles);
            }
        });
    }
}
