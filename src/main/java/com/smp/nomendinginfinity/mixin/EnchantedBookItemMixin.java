package com.smp.nomendinginfinity.mixin;

import com.smp.nomendinginfinity.BannedEnchantments;
import net.minecraft.enchantment.EnchantmentLevelEntry;
import net.minecraft.item.EnchantedBookItem;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnchantedBookItem.class)
public abstract class EnchantedBookItemMixin {

    @Inject(method = "addEnchantment", at = @At("HEAD"), cancellable = true)
    private static void nmi$blockAddStoredEnchantment(ItemStack stack, EnchantmentLevelEntry entry, CallbackInfo ci) {
        if (entry != null && BannedEnchantments.isBanned(entry.enchantment)) {
            ci.cancel();
        }
    }
}
