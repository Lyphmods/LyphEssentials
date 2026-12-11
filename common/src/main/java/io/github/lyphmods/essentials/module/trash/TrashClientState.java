package io.github.lyphmods.essentials.module.trash;

import net.minecraft.world.item.ItemStack;

/**
 * What the client knows from the server: whether the trash slot is available, and what it holds.
 * Uses no client-only class, so the loaders can register its handler from common code.
 */
public final class TrashClientState {
	private static volatile boolean available;
	private static volatile ItemStack content = ItemStack.EMPTY;

	private TrashClientState() {
	}

	public static boolean available() {
		return available;
	}

	public static ItemStack content() {
		return content;
	}

	public static void receive(TrashStatePayload payload) {
		available = payload.enabled();
		content = payload.content();
	}

	public static void onDisconnect() {
		available = false;
		content = ItemStack.EMPTY;
	}
}
