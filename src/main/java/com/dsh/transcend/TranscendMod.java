package com.dsh.transcend;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import com.dsh.transcend.item.ModItems;

@Mod(TranscendMod.MOD_ID)
public class TranscendMod {
    public static final String MOD_ID = "transcendence";

    public TranscendMod(IEventBus modEventBus) {
        ModItems.ITEMS.register(modEventBus);
    }
}
