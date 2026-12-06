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
        // 服务端取正在交易的玩家，客户端取本地玩家（客户端价格是本地重算的）
        Player player = MahjongEvents.getMerchantViewer();
        if(player == null) return;
        var tiles = MahjongEvents.getEquippedTileIds(player);
        if(tiles.contains("tiao_9") && !originalStack.isEmpty()){
            int newCount = (int)Math.max(1, Math.floor(originalStack.getCount() * 0.8D));
            if(newCount >= originalStack.getCount()) return;
            ItemStack copy = originalStack.copy();
            copy.setCount(newCount);
            cir.setReturnValue(copy);
        }
    }
}
