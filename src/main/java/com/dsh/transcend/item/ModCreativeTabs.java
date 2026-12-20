package com.dsh.transcend.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "transcendence");

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN =
            TABS.register("transcendence", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.transcendence"))
                    .icon(() -> ModItems.TRANSCEND_PICKAXE.get().getDefaultInstance())
                    .displayItems((params, output) -> {
                        output.accept(ModItems.TRANSCENDENCE_FRAGMENT.get());
                        output.accept(ModItems.SOMETHING_BEYOND.get());
                        output.accept(ModItems.TRANSCENDENCE_SMITHING.get());
                        output.accept(ModItems.TRANSCEND_PICKAXE.get());
                        output.accept(ModItems.TRANSCEND_AXE.get());
                        output.accept(ModItems.TRANSCEND_SWORD.get());
                        output.accept(ModItems.TRANSCEND_SHOVEL.get());
                        output.accept(ModItems.TRANSCEND_HOE.get());
                        output.accept(ModItems.TRANSCEND_HELMET.get());
                        output.accept(ModItems.TRANSCEND_CHESTPLATE.get());
                        output.accept(ModItems.TRANSCEND_LEGGINGS.get());
                        output.accept(ModItems.TRANSCEND_BOOTS.get());
                    })
                    .build());
}
