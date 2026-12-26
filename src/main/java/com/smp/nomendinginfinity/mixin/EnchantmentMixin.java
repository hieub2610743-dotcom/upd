package com.smp.nomendinginfinity.mixin;

import com.smp.nomendinginfinity.BannedEnchantments;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Enchantment.class)
public abstract class EnchantmentMixin {

    @Inject(method = "isAvailableForRandomSelection", at = @At("HEAD"), cancellable = true)
    private void nmi$blockRandomSelection(CallbackInfoReturnable<Boolean> cir) {
        if (BannedEnchantments.isBanned((Enchantment) (Object) this)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "isAvailableForEnchantedBookOffer", at = @At("HEAD"), cancellable = true)
    private void nmi$blockVillagerBookOffer(CallbackInfoReturnable<Boolean> cir) {
        if (BannedEnchantments.isBanned((Enchantment) (Object) this)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "isAcceptableItem", at = @At("HEAD"), cancellable = true)
    private void nmi$blockAcceptableItem(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (BannedEnchantments.isBanned((Enchantment) (Object) this)) {
            cir.setReturnValue(false);
        }
    }
}
