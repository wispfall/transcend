package com.dsh.transcend.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
        DeferredRegister.createItems("transcendence");

    public static final DeferredItem<Item> TRANSCEND_PICKAXE =
        ITEMS.register("transcendence_pickaxe", () ->
            new Item(new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM,
                    ResourceLocation.fromNamespaceAndPath("transcendence", "transcendence_pickaxe")))
                .pickaxe(net.minecraft.world.item.ToolMaterial.NETHERITE, 1.0F, 1.0F)
                .durability(6767)
        ));

    public static final DeferredHolder<Item, Item> TRANSCENDENCE_FRAGMENT =
        ITEMS.registerSimpleItem("transcendence_fragment");

    public static final DeferredHolder<Item, Item> SOMETHING_BEYOND =
        ITEMS.registerSimpleItem("something_beyond");

    public static final DeferredHolder<Item, Item> TRANSCENDENCE_SMITHING =
        ITEMS.registerSimpleItem("transcendence_smithing");
}
