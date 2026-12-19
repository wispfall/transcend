package com.dsh.transcend.network;

import com.dsh.transcend.event.BreakHandler;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = "transcendence")
public class NetworkHandler {

    @SubscribeEvent
    public static void onRegisterPayload(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(BreakProgressPayload.TYPE, BreakProgressPayload.STREAM_CODEC,
                (payload, context) -> {
                    // context 的类型由编译器自动推断，无需写出
                    Player player = context.player();
                    if (player.level() instanceof ServerLevel level) {
                        // 切回主线程执行破坏
                        level.getServer().execute(() ->
                                BreakHandler.tryBreak(player, level, payload.pos()));
                    }
                });
    }
}
