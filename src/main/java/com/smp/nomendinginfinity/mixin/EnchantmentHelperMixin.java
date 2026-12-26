package com.smp.nomendinginfinity.mixin;

import com.smp.nomendinginfinity.BannedEnchantments;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnchantmentLevelEntry;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Mixin(EnchantmentHelper.class)
public abstract class EnchantmentHelperMixin {

    @Inject(method = "getPossibleEntries", at = @At("RETURN"), cancellable = true)
    private static void nmi$removeBannedEntries(
            int power,
            ItemStack stack,
            boolean treasureAllowed,
            CallbackInfoReturnable<List<EnchantmentLevelEntry>> cir
    ) {
        List<EnchantmentLevelEntry> entries = cir.getReturnValue();
        if (entries == null || entries.isEmpty()) {
            return;
        }
        boolean hasBanned = false;
        for (EnchantmentLevelEntry entry : entries) {
            if (entry != null && BannedEnchantments.isBanned(entry.enchantment)) {
                hasBanned = true;
                break;
            }
        }
        if (!hasBanned) {
            return;
        }
        List<EnchantmentLevelEntry> filtered = new ArrayList<>(entries.size());
        for (EnchantmentLevelEntry entry : entries) {
            if (entry == null || !BannedEnchantments.isBanned(entry.enchantment)) {
                filtered.add(entry);
            }
        }
        cir.setReturnValue(filtered);
    }

    @ModifyVariable(method = "set", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private static Map<Enchantment, Integer> nmi$filterEnchantmentMap(Map<Enchantment, Integer> enchantments) {
        if (enchantments == null || enchantments.isEmpty()) {
            return enchantments;
        }
        boolean hasBanned = false;
        for (Enchantment enchantment : enchantments.keySet()) {
            if (BannedEnchantments.isBanned(enchantment)) {
                hasBanned = true;
                break;
            }
        }
        if (!hasBanned) {
            return enchantments;
        }
        Map<Enchantment, Integer> filtered = new LinkedHashMap<>();
        for (Map.Entry<Enchantment, Integer> entry : enchantments.entrySet()) {
            if (!BannedEnchantments.isBanned(entry.getKey())) {
                filtered.put(entry.getKey(), entry.getValue());
            }
        }
        return filtered;
    }
}
