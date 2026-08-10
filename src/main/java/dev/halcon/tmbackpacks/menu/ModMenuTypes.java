package dev.halcon.tmbackpacks.menu;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

import dev.halcon.tmbackpacks.TmBackpacksMod;

public class ModMenuTypes {
	public static final MenuType<TrinketBackSlotMenu> TRINKET_BACK_SLOT = register("trinket_back_slot", TrinketBackSlotMenu::new);

	private static <T extends AbstractContainerMenu> MenuType<T> register(String name, MenuType.MenuSupplier<T> constructor) {
		return Registry.register(BuiltInRegistries.MENU, TmBackpacksMod.id(name), new MenuType<>(constructor, FeatureFlagSet.of()));
	}

	public static void initialize() {
	}
}
