package com.lazybones.mahjong.mixin;

import com.lazybones.mahjong.event.MahjongEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.MerchantOffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MerchantOffer.class)
public abstract class MixinMerchantOfferTiao9 {

    @Inject(method = "getCostA", at = @At("RETURN"), cancellable = true)
    private void mahjong$discountCostA(CallbackInfoReturnable<ItemStack> cir){
        ItemStack originalStack = cir.getReturnValue();
        Player player = MahjongEvents.CURRENT_MERCHANT_PLAYER.get();
        if(player == null) return;
        var tiles = MahjongEvents.getEquippedTileIds(player);
        if(tiles.contains("tiao_9") && !originalStack.isEmpty()){
            int newCount = (int)Math.max(1, originalStack.getCount() * 0.8D);
            ItemStack copy = originalStack.copy();
            copy.setCount(newCount);
            cir.setReturnValue(copy);
        }
    }
}
