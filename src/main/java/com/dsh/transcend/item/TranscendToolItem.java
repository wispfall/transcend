package com.dsh.transcend.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.core.Holder;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;

public class TranscendToolItem extends Item {
    private final float bonusMultiplier;

    public TranscendToolItem(Properties properties, float bonusMultiplier) {
        super(properties);
        this.bonusMultiplier = bonusMultiplier;
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        float base = super.getDestroySpeed(stack, state);
        if (base <= 1.0F) return base;
        int eff = getEfficiencyLevel(stack);
        return base * bonusMultiplier * (1.0F + eff * 0.12F);
    }

    private int getEfficiencyLevel(ItemStack stack) {
        ItemEnchantments ench = stack.getOrDefault(DataComponents.ENCHANTMENTS,
            ItemEnchantments.EMPTY);
        for (Holder<Enchantment> h : ench.keySet()) {
            if (h.is(Enchantments.EFFICIENCY)) return ench.getLevel(h);
        }
        return 0;
    }
}
