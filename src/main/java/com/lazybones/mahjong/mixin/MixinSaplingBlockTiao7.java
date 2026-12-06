package com.lazybones.mahjong.mixin;

import com.lazybones.mahjong.event.MahjongEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 七条 tiao_7：16 格内树苗 35% 概率额外催熟一次。
 * 之前的实现只覆盖作物和动物幼崽，树苗没有任何加成。
 */
@Mixin(SaplingBlock.class)
public abstract class MixinSaplingBlockTiao7 {

    @Inject(method = "randomTick", at = @At("HEAD"))
    private void mahjong$saplingGrowTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci){
        if (level.isClientSide()) return;
        if (random.nextFloat() > 0.35F) return;

        for (Player player : level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(16.0D))) {
            if (!MahjongEvents.getEquippedTileIds(player).contains("tiao_7")) continue;
            if (!(state.getBlock() instanceof BonemealableBlock bonemeal)) return;
            if (!bonemeal.isValidBonemealTarget(level, pos, state, false)) return;
            bonemeal.performBonemeal(level, random, pos, state);
            level.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                    pos.getX() + 0.5D, pos.getY() + 0.4D, pos.getZ() + 0.5D,
                    4, 0.3D, 0.2D, 0.3D, 0.0D);
            return;
        }
    }
}
