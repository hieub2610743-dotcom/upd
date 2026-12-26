package com.smp.nomendinginfinity.mixin;

import net.minecraft.item.EnchantedBookItem;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.item.ItemGroup$EntriesImpl")
public abstract class ItemGroupEntriesImplMixin {

    @Inject(
        method = "add(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemGroup$StackVisibility;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void nmi$skipEmptyEnchantedBook(
            ItemStack stack,
            ItemGroup.StackVisibility visibility,
            CallbackInfo ci
    ) {
        if (stack != null && stack.isOf(Items.ENCHANTED_BOOK) && EnchantedBookItem.getEnchantmentNbt(stack).isEmpty()) {
            ci.cancel();
        }
    }
}
