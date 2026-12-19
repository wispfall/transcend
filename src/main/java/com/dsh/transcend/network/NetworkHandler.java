package com.dsh.transcend.network;

import com.dsh.transcend.event.BreakHandler;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = "transcendence", bus = EventBusSubscriber.Bus.MOD)
public class NetworkHandler {

    @SubscribeEvent
    public static void onRegisterPayload(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(BreakProgressPayload.TYPE, BreakProgressPayload.STREAM_CODEC,
                (payload, context) -> BreakHandler.handleBreakRequest(payload, context));
    }
}
