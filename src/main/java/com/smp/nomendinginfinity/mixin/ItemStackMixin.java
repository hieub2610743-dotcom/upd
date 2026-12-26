package com.smp.nomendinginfinity.mixin;

import com.smp.nomendinginfinity.BannedEnchantments;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {

    @Inject(method = "addEnchantment", at = @At("HEAD"), cancellable = true)
    private void nmi$blockAddEnchantment(Enchantment enchantment, int level, CallbackInfo ci) {
        if (BannedEnchantments.isBanned(enchantment)) {
            ci.cancel();
        }
    }
}
