package com.dsh.transcend;

import com.dsh.transcend.item.ModCreativeTabs;
import com.dsh.transcend.item.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(TranscendMod.MOD_ID)
public class TranscendMod {
    public static final String MOD_ID = "transcendence";

    public TranscendMod(IEventBus modEventBus) {
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
    }
}
