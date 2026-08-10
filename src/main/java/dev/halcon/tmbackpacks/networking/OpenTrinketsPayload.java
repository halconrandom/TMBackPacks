package dev.halcon.tmbackpacks.networking;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import dev.halcon.tmbackpacks.TmBackpacksMod;

/**
 * Paquete cliente->servidor sin datos: "el jugador quiere abrir la pantalla del slot
 * chest/back de Trinkets". No hace falta mandar ningun dato, solo la señal.
 */
public record OpenTrinketsPayload() implements CustomPacketPayload {
	public static final Identifier ID = TmBackpacksMod.id("open_trinkets");
	public static final CustomPacketPayload.Type<OpenTrinketsPayload> TYPE = new CustomPacketPayload.Type<>(ID);
	public static final StreamCodec<RegistryFriendlyByteBuf, OpenTrinketsPayload> CODEC = StreamCodec.unit(new OpenTrinketsPayload());

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
