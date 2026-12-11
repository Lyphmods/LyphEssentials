package io.github.lyphmods.essentials.module.trash.client;

import io.github.lyphmods.essentials.EssentialsConfig;
import io.github.lyphmods.essentials.LyphEssentials;
import io.github.lyphmods.essentials.module.trash.TrashActionPayload;
import io.github.lyphmods.essentials.module.trash.TrashClientState;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;

/** Screen hooks of the trash slot, called by each loader's screen events. */
public final class TrashScreens {
	private TrashScreens() {
	}

	/** Adds the slot to the survival inventory (never the creative one) when the server offers it. */
	public static void onInit(Screen screen, Consumer<AbstractWidget> add) {
		if (!(screen instanceof InventoryScreen inventory) || !TrashClientState.available() || !EssentialsConfig.TRASH_VISIBLE.get()) {
			return;
		}
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft.player == null || minecraft.player.isSpectator()) {
			return;
		}
		add.accept(new TrashSlotWidget(inventory));
	}

	/** Closing the inventory destroys the content for good: tell the server. */
	public static void onClosed(Screen screen) {
		if (screen instanceof InventoryScreen && TrashClientState.available() && !TrashClientState.content().isEmpty()) {
			LyphEssentials.platform().sendToServer(new TrashActionPayload(TrashActionPayload.Action.CLOSE));
		}
	}
}
