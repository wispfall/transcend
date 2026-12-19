package com.dsh.transcend.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record BreakProgressPayload(BlockPos pos) implements CustomPacketPayload {
    public static final Type<BreakProgressPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath("transcendence", "break_progress"));

    public static final StreamCodec<ByteBuf, BreakProgressPayload> STREAM_CODEC =
            StreamCodec.composite(BlockPos.STREAM_CODEC, BreakProgressPayload::pos, BreakProgressPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
