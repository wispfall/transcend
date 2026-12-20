package com.dsh.transcend.item;

import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
        DeferredRegister.createItems("transcendence");

    // ===== 超越盔甲材质（下界合金上位，附魔亲和 25 > 15，效率/保护更容易出高级）=====
    public static final ArmorMaterial TRANSCEND_MATERIAL = new ArmorMaterial(
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.HELMET, 4);      // 下界合金 3
            map.put(ArmorItem.Type.CHESTPLATE, 10); // 下界合金 8
            map.put(ArmorItem.Type.LEGGINGS, 8);    // 下界合金 6
            map.put(ArmorItem.Type.BOOTS, 4);       // 下界合金 3
            map.put(ArmorItem.Type.BODY, 10);
        }),
        25,
        SoundEvents.ARMOR_EQUIP_NETHERITE,
        () -> Ingredient.of(net.minecraft.world.item.Items.DIAMOND),
        List.of(),
        0.15F
    );

    private static Item.Properties props(String name) {
        return new Item.Properties().setId(ResourceKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("transcendence", name)));
    }

    // ===== 材料（原有）=====
    public static final DeferredItem<Item> TRANSCENDENCE_FRAGMENT =
        ITEMS.registerSimpleItem("transcendence_fragment");

    public static final DeferredItem<Item> SOMETHING_BEYOND =
        ITEMS.registerSimpleItem("something_beyond");

    public static final DeferredItem<Item> TRANSCENDENCE_SMITHING =
        ITEMS.registerSimpleItem("transcendence_smithing");

    // ===== 工具（原有镐子）=====
    public static final DeferredItem<Item> TRANSCEND_PICKAXE =
        ITEMS.register("transcendence_pickaxe", () ->
            new Item(props("transcendence_pickaxe")
                .pickaxe(ToolMaterial.NETHERITE, 1.0F, 1.0F)
                .durability(6767)));

    // ===== 超越斧头 =====
    public static final DeferredItem<Item> TRANSCEND_AXE =
        ITEMS.register("transcendence_axe", () ->
            new Item(props("transcendence_axe")
                .axe(ToolMaterial.NETHERITE, 5.0F, -3.0F)
                .durability(6767)));

    // ===== 超越铲子 =====
    public static final DeferredItem<Item> TRANSCEND_SHOVEL =
        ITEMS.register("transcendence_shovel", () ->
            new Item(props("transcendence_shovel")
                .shovel(ToolMaterial.NETHERITE, 1.5F, -3.0F)
                .durability(6767)));

    // ===== 超越锄头 =====
    public static final DeferredItem<Item> TRANSCEND_HOE =
        ITEMS.register("transcendence_hoe", () ->
            new Item(props("transcendence_hoe")
                .hoe(ToolMaterial.NETHERITE, 0.0F, -3.0F)
                .durability(6767)));

    // ===== 超越头盔 =====
    public static final DeferredItem<Item> TRANSCEND_HELMET =
        ITEMS.register("transcendence_helmet", () ->
            new Item(props("transcendence_helmet")
                .humanoidArmor(TRANSCEND_MATERIAL, ArmorItem.Type.HELMET)
                .durability(512)));

    // ===== 超越胸甲 =====
    public static final DeferredItem<Item> TRANSCEND_CHESTPLATE =
        ITEMS.register("transcendence_chestplate", () ->
            new Item(props("transcendence_chestplate")
                .humanoidArmor(TRANSCEND_MATERIAL, ArmorItem.Type.CHESTPLATE)
                .durability(704)));

    // ===== 超越护腿 =====
    public static final DeferredItem<Item> TRANSCEND_LEGGINGS =
        ITEMS.register("transcendence_leggings", () ->
            new Item(props("transcendence_leggings")
                .humanoidArmor(TRANSCEND_MATERIAL, ArmorItem.Type.LEGGINGS)
                .durability(640)));

    // ===== 超越靴子 =====
    public static final DeferredItem<Item> TRANSCEND_BOOTS =
        ITEMS.register("transcendence_boots", () ->
            new Item(props("transcendence_boots")
                .humanoidArmor(TRANSCEND_MATERIAL, ArmorItem.Type.BOOTS)
                .durability(448)));
}
