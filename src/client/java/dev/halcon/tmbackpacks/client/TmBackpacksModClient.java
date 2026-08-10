package dev.halcon.tmbackpacks.client;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.resources.Identifier;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

import dev.halcon.tmbackpacks.TmBackpacksMod;
import dev.halcon.tmbackpacks.menu.ModMenuTypes;
import dev.halcon.tmbackpacks.networking.OpenTrinketsPayload;

public class TmBackpacksModClient implements ClientModInitializer {
	private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
			Identifier.fromNamespaceAndPath(TmBackpacksMod.MOD_ID, "general")
	);

	// Tecla K por defecto -- se puede rebindear desde Opciones > Controles como cualquier otra.
	private static final KeyMapping OPEN_TRINKETS_KEY = KeyMappingHelper.registerKeyMapping(
			new KeyMapping(
					"key.tmbackpacks.open_trinkets",
					InputConstants.Type.KEYSYM,
					InputConstants.KEY_K,
					CATEGORY
			)
	);

	@Override
	public void onInitializeClient() {
		MenuScreens.register(ModMenuTypes.TRINKET_BACK_SLOT, TrinketBackSlotScreen::new);

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (OPEN_TRINKETS_KEY.consumeClick()) {
				ClientPlayNetworking.send(new OpenTrinketsPayload());
			}
		});
	}
}
