package dev.halcon.tmbackpacks.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

/**
 * Inventario respaldado por el ItemStack de la mochila en vez de por un bloque.
 * Cada vez que el inventario cambia (setChanged, que Container llama internamente
 * en cada setItem/removeItem/etc.) se reescribe el componente CONTAINER del stack,
 * asi que el contenido nunca se pierde aunque el jugador cierre el menu de golpe.
 */
public class BackpackContainer extends SimpleContainer {
	private final ItemStack backpackStack;

	public BackpackContainer(ItemStack backpackStack, int rows) {
		super(rows * 9);
		this.backpackStack = backpackStack;

		ItemContainerContents contents = backpackStack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY);
		contents.copyInto(this.getItems());
	}

	@Override
	public void setChanged() {
		super.setChanged();
		backpackStack.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(this.getItems()));
	}

	@Override
	public boolean canPlaceItem(int slot, ItemStack stack) {
		// Misma restriccion que vanilla le pone a los shulker box: no se puede meter una mochila
		// (de ningun tier) dentro de otra mochila. Sin esto, arrastrar la mochila hacia uno de
		// sus propios slots deja el ItemStack en un estado inconsistente y termina desapareciendo.
		return !ModItems.isAnyBackpack(stack);
	}
}
