package com.lazybones.mahjong.mixin;

import com.lazybones.mahjong.event.MahjongEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CropBlock.class)
public abstract class MixinCropBlockTiao7 {

    @Inject(method = "randomTick", at = @At("HEAD"))
    private void mahjong$cropGrowTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci){
        if(level.isClientSide()) return;
        //七条：16格内 35% 概率额外催熟一次，对应“成长速度提升35%”
        if(random.nextFloat() > 0.35F) return;

        for(Player player : level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(16.0D))){
            if(!MahjongEvents.getEquippedTileIds(player).contains("tiao_7")) continue;
            CropBlock crop = (CropBlock)(Object)this;
            if(!crop.isValidBonemealTarget(level, pos, state, true)) return;
            crop.performBonemeal(level, random, pos, state);
            mahjong$growthParticles(level, pos);
            return;
        }
    }

    /** 触发时撒一把骨粉粒子，方便肉眼确认七条真的在生效 */
    private static void mahjong$growthParticles(ServerLevel level, BlockPos pos){
        level.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                pos.getX() + 0.5D, pos.getY() + 0.4D, pos.getZ() + 0.5D,
                4, 0.3D, 0.2D, 0.3D, 0.0D);
    }
}
