package io.github.lyphmods.essentials.module.trash;

import io.github.lyphmods.essentials.EssentialsConfig;
import io.github.lyphmods.essentials.LyphEssentials;
import io.github.lyphmods.essentials.core.trash.TrashCan;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

/**
 * Server side of the trash slot (docs/SPEC.md §2, "Le serveur décide"): one can per player, kept
 * in memory only, applied to the stack the player really holds on the server.
 */
public final class TrashServer {
	/** A can belongs to one player object: a respawned player (after death) gets an empty one. */
	private record Owned(ServerPlayer owner, TrashCan<ItemStack> can) {
	}

	private static final Map<UUID, Owned> CANS = new ConcurrentHashMap<>();
	private static volatile MinecraftServer server;

	private TrashServer() {
	}

	public static void init() {
		EssentialsConfig.TRASH_ENABLED.onChange(enabled -> {
			MinecraftServer current = server;
			if (current != null) {
				current.execute(() -> current.getPlayerList().getPlayers().forEach(TrashServer::sendState));
			}
		});
	}

	public static void onServerStarted(MinecraftServer started) {
		server = started;
	}

	public static void onServerStopped() {
		server = null;
		CANS.clear();
	}

	public static void onPlayerJoin(ServerPlayer player) {
		sendState(player);
	}

	public static void onPlayerLeave(ServerPlayer player) {
		CANS.remove(player.getUUID());
	}

	public static void onAction(ServerPlayer player, TrashActionPayload.Action action) {
		TrashCan<ItemStack> can = can(player);
		if (action == TrashActionPayload.Action.CLOSE) {
			can.clear();
			return;
		}
		AbstractContainerMenu menu = player.containerMenu;
		if (!EssentialsConfig.TRASH_ENABLED.get() || player.isSpectator() || menu != player.inventoryMenu) {
			LyphEssentials.LOG.debug("Trash action {} refused for {}", action, player.getName().getString());
			sendState(player);
			return;
		}
		ItemStack held = menu.getCarried();
		ItemStack after = switch (action) {
			case THROW_ALL -> can.throwAway(held, false);
			case THROW_ONE -> can.throwAway(held, true);
			case TAKE_BACK -> can.takeBack(held);
			case CLOSE -> held;
		};
		menu.setCarried(after);
		menu.broadcastChanges();
		sendState(player);
	}

	private static TrashCan<ItemStack> can(ServerPlayer player) {
		Owned owned = CANS.get(player.getUUID());
		if (owned == null || owned.owner() != player) {
			owned = new Owned(player, new TrashCan<>(ItemStackOps.INSTANCE));
			CANS.put(player.getUUID(), owned);
		}
		return owned.can();
	}

	private static void sendState(ServerPlayer player) {
		LyphEssentials.platform().sendToPlayer(player, new TrashStatePayload(EssentialsConfig.TRASH_ENABLED.get(), can(player).content().copy()));
	}
}
