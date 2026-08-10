package dev.halcon.tmbackpacks.item;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import eu.pb4.trinkets.api.DefaultTrinketSlots;
import eu.pb4.trinkets.api.component.TrinketDataComponents;
import eu.pb4.trinkets.api.component.TrinketEquippable;

import dev.halcon.tmbackpacks.TmBackpacksMod;

public class ModItems {
	public static final ResourceKey<Item> BACKPACK_KEY = create("backpack");
	public static final ResourceKey<Item> BACKPACK_DOUBLE_KEY = create("backpack_double");

	// Tier 1: 27 slots (un cofre), reusa ChestMenu.threeRows de vanilla.
	public static final Item BACKPACK = register(BACKPACK_KEY, props -> new BackpackItem(props, 3), baseProps());
	// Tier 2: 54 slots (cofre doble), reusa ChestMenu.sixRows de vanilla.
	public static final Item BACKPACK_DOUBLE = register(BACKPACK_DOUBLE_KEY, props -> new BackpackItem(props, 6), baseProps());

	private static Item.Properties baseProps() {
		return new Item.Properties()
				// Una mochila no deberia apilarse: si se apilaran, dos mochilas con contenido
				// distinto se fusionarian en un solo stack y perderiamos inventario.
				.stacksTo(1)
				// Valor por defecto para que el item nunca tenga el componente CONTAINER ausente.
				.component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
				// Equipable en el slot "chest/back" de Trinkets. Por ahora no hay render propio
				// en la espalda (fase 2 pendiente), asi que equiparla solo libera un slot de
				// inventario/hotbar -- no cambia nada visualmente todavia.
				.component(TrinketDataComponents.EQUIPMENT, TrinketEquippable.DEFAULT.withSlots(DefaultTrinketSlots.CHEST_BACK));
	}

	private static ResourceKey<Item> create(String name) {
		return ResourceKey.create(Registries.ITEM, TmBackpacksMod.id(name));
	}

	private static <T extends Item> T register(ResourceKey<Item> itemKey, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
		T item = itemFactory.apply(settings.setId(itemKey));
		Registry.register(BuiltInRegistries.ITEM, itemKey, item);
		return item;
	}

	// Usado por BackpackContainer para evitar que cualquier tier de mochila se meta
	// dentro de si misma o de otro tier (misma restriccion que vanilla con shulker box).
	public static boolean isAnyBackpack(ItemStack stack) {
		return stack.is(BACKPACK) || stack.is(BACKPACK_DOUBLE);
	}

	public static void initialize() {
		// Agrega las mochilas a la pestana de herramientas/utilidades del inventario creativo.
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
				.register(tab -> {
					tab.accept(ModItems.BACKPACK);
					tab.accept(ModItems.BACKPACK_DOUBLE);
				});
	}
}
