package com.dsh.transcend.event;

import com.dsh.transcend.item.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

/**
 * 超越盔甲"吃保护加成"：
 * - 每件超越盔甲自身：最终伤害 -5%
 * - 穿满四件套：额外 -10%（即全套减伤 30%）
 * - 与保护附魔、盔甲值正常叠加
 */
@EventBusSubscriber(modid = "transcendence")
public class TranscendArmorEvents {

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        LivingEntity entity = event.getEntity();
        int count = 0;
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            if (isTranscendArmor(entity.getItemBySlot(slot))) count++;
        }
        if (count == 0) return;

        float reduction = count * 0.05F + (count >= 4 ? 0.10F : 0.0F);
        var dmg = event.getAmount();
        event.setAmount(dmg * (1.0F - Math.min(reduction, 0.5F)));
    }

    private static boolean isTranscendArmor(ItemStack st) {
        return st.is(ModItems.TRANSCEND_HELMET.get())
            || st.is(ModItems.TRANSCEND_CHESTPLATE.get())
            || st.is(ModItems.TRANSCEND_LEGGINGS.get())
            || st.is(ModItems.TRANSCEND_BOOTS.get());
    }
}
