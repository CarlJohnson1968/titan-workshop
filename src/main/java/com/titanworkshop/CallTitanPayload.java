package com.titanworkshop;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record CallTitanPayload() implements CustomPacketPayload {
    public static final CallTitanPayload INSTANCE = new CallTitanPayload();
    public static final Type<CallTitanPayload> TYPE = new Type<>(TitanWorkshop.id("call_titan"));
    public static final StreamCodec<RegistryFriendlyByteBuf, CallTitanPayload> CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
