package com.smp.nomendinginfinity;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.InfinityEnchantment;
import net.minecraft.enchantment.MendingEnchantment;

public final class BannedEnchantments {
    private BannedEnchantments() {
    }

    public static boolean isBanned(Enchantment enchantment) {
        return enchantment instanceof MendingEnchantment
                || enchantment instanceof InfinityEnchantment;
    }
}
