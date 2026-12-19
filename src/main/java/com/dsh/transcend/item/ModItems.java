package com.dsh.transcend.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import com.dsh.transcend.TranscendMod;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TranscendMod.MOD_ID);

    public static final DeferredHolder<Item, PickaxeItem> TRANSCEND_PICKAXE =
        ITEMS.register("transcendence_pickaxe", () -> new PickaxeItem(
            Tiers.NETHERITE,
            new Item.Properties()
                .attributes(PickaxeItem.createAttributes(Tiers.NETHERITE, 8, -3.0f))
                .durability(6767)
        ));

    public static final DeferredHolder<Item, Item> TRANSCEND_FRAGMENT =
        ITEMS.registerSimpleItem("transcendence_fragment");

    public static final DeferredHolder<Item, Item> SOMETHING_BEYOND =
        ITEMS.registerSimpleItem("something_beyond");
    public static final DeferredHolder<Item, Item> TRANSCENDENCE_SMITHING_TEMPLATE =
        ITEMS.registerSimpleItem("transcendence_smithing_template");
}
