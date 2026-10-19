package com.lazybones.mahjong.mixin;

import com.lazybones.mahjong.event.MahjongEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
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
    private void mahjong$cropGrowTick(BlockState state, ServerLevel level, BlockPos pos, net.minecraft.util.RandomSource random, CallbackInfo ci){
        if(level.isClientSide()) return;
        level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(16.0D)).forEach(player -> {
            var tiles = MahjongEvents.getEquippedTileIds(player);
            if(tiles.contains("tiao_7")){
                CropBlock crop = (CropBlock)(Object)this;
                if(crop.isValidBonemealTarget(level, pos, state, true)){
                    crop.performBonemeal(level, random, pos, state);
                }
            }
        });
    }
}
