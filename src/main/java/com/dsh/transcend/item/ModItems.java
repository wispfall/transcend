package com.dsh.transcend.item;

import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.EquipmentAsset;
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
        25,
        Util.make(new EnumMap<ArmorType, Integer>(ArmorType.class), map -> {
            map.put(ArmorType.HELMET, 4);
            map.put(ArmorType.CHESTPLATE, 10);
            map.put(ArmorType.LEGGINGS, 8);
            map.put(ArmorType.BOOTS, 4);
            map.put(ArmorType.BODY, 10);
        }),
        25,
        SoundEvents.ARMOR_EQUIP_NETHERITE,
        0.15F,
        0.0F,
        ItemTags.REPAIRS_DIAMOND_ARMOR,
        ResourceKey.create(EquipmentAssets.ROOT_ID,
            ResourceLocation.fromNamespaceAndPath("transcendence", "transcendence"))
    );

    private static Item.Properties props(String name) {
        return new Item.Properties().setId(ResourceKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("transcendence", name)));
    }

    // ===== 材料（原有）=====
    public static final DeferredItem<Item> TRANSCENDENCE_FRAGMENT =
        ITEMS.registerSimpleItem("transcendence_fragment");

    public static final DeferredItem<Item> SOMETHING_BEYOND =
        ITEMS.registerSimpleItem("transcendence_things");

    public static final DeferredItem<Item> TRANSCENDENCE_SMITHING =
        ITEMS.registerSimpleItem("transcendence_smithing");

    // ===== 超越工具材料：下界合金全属性 ×1.5 =====
    public static final ToolMaterial TRANSCEND_TOOL_MATERIAL = new ToolMaterial(
        BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
        3047,          // 耐久 2031×1.5≈3047
        13.5F,         // 挖掘速度 9×1.5
        6.0F,          // 攻击伤害加成 4×1.5
        22,            // 附魔亲和 15×1.5
        ItemTags.REPAIRS_NETHERITE_ARMOR
    );

    // ===== 工具（镐子保持独立数值，不吃1.5倍）=====
    public static final DeferredItem<Item> TRANSCEND_PICKAXE =
        ITEMS.register("transcendence_pickaxe", () ->
            new Item(props("transcendence_pickaxe")
                .pickaxe(ToolMaterial.NETHERITE, 1.0F, 1.0F)
                .durability(6767)));

    // ===== 超越之剑（下界合金×1.5）=====
    public static final DeferredItem<Item> TRANSCEND_SWORD =
        ITEMS.register("transcendence_sword", () ->
            new TranscendToolItem(props("transcendence_sword")
                .sword(TRANSCEND_TOOL_MATERIAL, 4.5F, -3.6F)
                .durability(3047), 1.5F));

    // ===== 超越斧头 =====
    public static final DeferredItem<Item> TRANSCEND_AXE =
        ITEMS.register("transcendence_axe", () ->
            new TranscendToolItem(props("transcendence_axe")
                .axe(TRANSCEND_TOOL_MATERIAL, 7.5F, -4.5F)
                .durability(3047), 1.5F));

    // ===== 超越铲子 =====
    public static final DeferredItem<Item> TRANSCEND_SHOVEL =
        ITEMS.register("transcendence_shovel", () ->
            new TranscendToolItem(props("transcendence_shovel")
                .shovel(TRANSCEND_TOOL_MATERIAL, 2.25F, -4.5F)
                .durability(3047), 1.5F));

    // ===== 超越锄头 =====
    public static final DeferredItem<Item> TRANSCEND_HOE =
        ITEMS.register("transcendence_hoe", () ->
            new TranscendToolItem(props("transcendence_hoe")
                .hoe(TRANSCEND_TOOL_MATERIAL, 0.0F, -4.5F)
                .durability(3047), 1.5F));


    // ===== 超越头盔 =====
    public static final DeferredItem<Item> TRANSCEND_HELMET =
        ITEMS.register("transcendence_helmet", () ->
            new Item(props("transcendence_helmet")
                .humanoidArmor(TRANSCEND_MATERIAL, ArmorType.HELMET)
                .durability(512)));

    // ===== 超越胸甲 =====
    public static final DeferredItem<Item> TRANSCEND_CHESTPLATE =
        ITEMS.register("transcendence_chestplate", () ->
            new Item(props("transcendence_chestplate")
                .humanoidArmor(TRANSCEND_MATERIAL, ArmorType.CHESTPLATE)
                .durability(704)));

    // ===== 超越护腿 =====
    public static final DeferredItem<Item> TRANSCEND_LEGGINGS =
        ITEMS.register("transcendence_leggings", () ->
            new Item(props("transcendence_leggings")
                .humanoidArmor(TRANSCEND_MATERIAL, ArmorType.LEGGINGS)
                .durability(640)));

    // ===== 超越靴子 =====
    public static final DeferredItem<Item> TRANSCEND_BOOTS =
        ITEMS.register("transcendence_boots", () ->
            new Item(props("transcendence_boots")
                .humanoidArmor(TRANSCEND_MATERIAL, ArmorType.BOOTS)
                .durability(448)));
}
