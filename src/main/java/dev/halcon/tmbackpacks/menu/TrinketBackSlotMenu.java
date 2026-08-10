package dev.halcon.tmbackpacks.menu;

import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import eu.pb4.trinkets.api.DefaultTrinketSlots;
import eu.pb4.trinkets.api.TrinketAttachment;
import eu.pb4.trinkets.api.TrinketsApi;

/**
 * Pantalla minima para acceder al slot chest/back de Trinkets. Hace falta porque, a la fecha,
 * Trinkets Updated no trae ninguna pantalla propia para ver/usar sus slots (confirmado por el
 * propio autor) -- asi que cada mod que quiera usar un slot tiene que dar su propia forma de
 * llegar a el. Esta es la nuestra: un slot solo, respaldado directamente por el TrinketInventory
 * real del jugador (que ya es un Container de vanilla, mismo patron que el resto del mod).
 */
public class TrinketBackSlotMenu extends AbstractContainerMenu {
	private static final int TRINKET_SLOT_X = 80;
	private static final int TRINKET_SLOT_Y = 20;
	private static final int INVENTORY_START_X = 8;
	private static final int INVENTORY_START_Y = TRINKET_SLOT_Y + SLOT_SIZE + 14;

	private static final int TRINKET_SLOT_INDEX = 0;
	private static final int INVENTORY_START = 1;
	private static final int INVENTORY_END = INVENTORY_START + Inventory.INVENTORY_SIZE;

	private final Container trinketInventory;

	public TrinketBackSlotMenu(int containerId, Inventory inventory) {
		this(containerId, inventory, new SimpleContainer(1));
	}

	public TrinketBackSlotMenu(int containerId, Inventory inventory, Container trinketInventory) {
		super(ModMenuTypes.TRINKET_BACK_SLOT, containerId);
		this.trinketInventory = trinketInventory;

		this.addSlot(new Slot(this.trinketInventory, TRINKET_SLOT_INDEX, TRINKET_SLOT_X, TRINKET_SLOT_Y));
		this.addStandardInventorySlots(inventory, INVENTORY_START_X, INVENTORY_START_Y);
	}

	@Override
	public ItemStack quickMoveStack(Player player, int slotIndex) {
		Slot slot = this.slots.get(slotIndex);

		if (!slot.hasItem()) {
			return ItemStack.EMPTY;
		}

		ItemStack stack = slot.getItem();
		ItemStack clicked = stack.copy();

		if (slotIndex == TRINKET_SLOT_INDEX) {
			if (!this.moveItemStackTo(stack, INVENTORY_START, INVENTORY_END, true)) {
				return ItemStack.EMPTY;
			}
		} else {
			if (!this.moveItemStackTo(stack, TRINKET_SLOT_INDEX, INVENTORY_START, false)) {
				return ItemStack.EMPTY;
			}
		}

		if (stack.isEmpty()) {
			slot.setByPlayer(ItemStack.EMPTY);
		} else {
			slot.setChanged();
		}

		return clicked;
	}

	@Override
	public boolean stillValid(Player player) {
		return true;
	}

	// MenuProvider que resuelve el TrinketInventory real del jugador que abre el menu.
	public static final MenuProvider PROVIDER = new MenuProvider() {
		@Override
		public Component getDisplayName() {
			return Component.translatable("container.tmbackpacks.trinkets_back");
		}

		@Override
		public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
			TrinketAttachment attachment = TrinketsApi.getAttachment(player);
			Container backSlot = attachment.getInventory(DefaultTrinketSlots.CHEST_BACK);
			return new TrinketBackSlotMenu(containerId, inventory, backSlot);
		}
	};
}
