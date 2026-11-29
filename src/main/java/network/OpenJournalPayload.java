package io.uhap.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record OpenJournalPayload() implements CustomPacketPayload {

    public static final Type<OpenJournalPayload> TYPE =
            new Type<>(
                    Identifier.fromNamespaceAndPath(
                            "ultra-hardcore-advancement-pack",
                            "open_journal"
                    )
            );

    public static final StreamCodec<RegistryFriendlyByteBuf, OpenJournalPayload> CODEC =
            CustomPacketPayload.codec(
                    (payload, buf) -> {},
                    buf -> new OpenJournalPayload()
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}