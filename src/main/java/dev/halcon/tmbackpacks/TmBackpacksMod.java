package dev.halcon.tmbackpacks;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import dev.halcon.tmbackpacks.item.ModItems;
import dev.halcon.tmbackpacks.menu.ModMenuTypes;
import dev.halcon.tmbackpacks.menu.TrinketBackSlotMenu;
import dev.halcon.tmbackpacks.networking.OpenTrinketsPayload;

public class TmBackpacksMod implements ModInitializer {
	// El mod id tiene que ser igual al "id" declarado en fabric.mod.json.
	public static final String MOD_ID = "tmbackpacks";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// El MenuType hay que tocarlo aca mismo o se registraria tarde.
		ModItems.initialize();
		ModMenuTypes.initialize();

		PayloadTypeRegistry.serverboundPlay().register(OpenTrinketsPayload.TYPE, OpenTrinketsPayload.CODEC);
		ServerPlayNetworking.registerGlobalReceiver(OpenTrinketsPayload.TYPE, (payload, context) ->
				context.player().openMenu(TrinketBackSlotMenu.PROVIDER));
	}

	// Helper para crear identifiers con el namespace de este mod sin repetir MOD_ID en todos lados.
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
