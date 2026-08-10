package dev.halcon.tmbackpacks.item;

import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import org.jspecify.annotations.Nullable;

public class BackpackItem extends Item {
	// Cantidad de filas de 9 slots que tiene esta mochila (3 = cofre normal, 6 = doble).
	private final int rows;

	public BackpackItem(Properties properties, int rows) {
		super(properties);
		this.rows = rows;
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);

		// El menu solo se abre en el servidor; el cliente lo recibe via sync automatico.
		if (!level.isClientSide()) {
			// Mismo sonido de "pasar pagina" que usan los libros, a modo de sonido de apertura de la mochila.
			// Ojo: player.playSound(...) excluye a ese mismo jugador del broadcast (asi lo hace vanilla,
			// para no duplicar sonidos que el cliente ya predice localmente). Por eso usamos level.playSound
			// con "except" en null, para que tambien lo escuche quien abre la mochila.
			level.playSound(null, player.blockPosition(), SoundEvents.BOOK_PAGE_TURN, SoundSource.PLAYERS, 1.0f, 1.0f);
			player.openMenu(new BackpackMenuProvider(stack, rows));
		}

		return InteractionResult.SUCCESS;
	}

	// MenuProvider chiquito que arma el menu correcto segun el tier de la mochila, respaldado
	// por el propio ItemStack. Ambos tiers reusan ChestMenu de vanilla (threeRows/sixRows) porque
	// esas pantallas ya estan registradas por el juego.
	private record BackpackMenuProvider(ItemStack backpackStack, int rows) implements MenuProvider {
		@Override
		public Component getDisplayName() {
			return backpackStack.getHoverName();
		}

		@Override
		public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
			BackpackContainer container = new BackpackContainer(backpackStack, rows);
			return switch (rows) {
				case 3 -> ChestMenu.threeRows(containerId, playerInventory, container);
				case 6 -> ChestMenu.sixRows(containerId, playerInventory, container);
				default -> throw new IllegalStateException("Tier de mochila sin filas soportadas: " + rows);
			};
		}
	}
}
