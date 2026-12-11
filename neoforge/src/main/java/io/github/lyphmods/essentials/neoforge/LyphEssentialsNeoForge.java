package io.github.lyphmods.essentials.neoforge;

import io.github.lyphmods.essentials.LyphEssentials;
import io.github.lyphmods.essentials.module.trash.TrashActionPayload;
import io.github.lyphmods.essentials.module.trash.TrashClientState;
import io.github.lyphmods.essentials.module.trash.TrashServer;
import io.github.lyphmods.essentials.module.trash.TrashStatePayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/**
 * NeoForge entry point (both sides): payloads, server lifecycle and players, then the common
 * code. The channels are optional, so players and servers without the mod still connect.
 */
@Mod(LyphEssentials.MOD_ID)
public final class LyphEssentialsNeoForge {
	public LyphEssentialsNeoForge(IEventBus modBus) {
		modBus.addListener(LyphEssentialsNeoForge::registerPayloads);
		NeoForge.EVENT_BUS.addListener((ServerStartedEvent event) -> TrashServer.onServerStarted(event.getServer()));
		NeoForge.EVENT_BUS.addListener((ServerStoppedEvent event) -> TrashServer.onServerStopped());
		NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerLoggedInEvent event) -> {
			if (event.getEntity() instanceof ServerPlayer player) {
				TrashServer.onPlayerJoin(player);
			}
		});
		NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerLoggedOutEvent event) -> {
			if (event.getEntity() instanceof ServerPlayer player) {
				TrashServer.onPlayerLeave(player);
			}
		});
		LyphEssentials.init(new NeoForgePlatform());
	}

	private static void registerPayloads(RegisterPayloadHandlersEvent event) {
		event.registrar("1").optional()
				.playToClient(TrashStatePayload.TYPE, TrashStatePayload.CODEC, (payload, context) -> TrashClientState.receive(payload))
				.playToServer(TrashActionPayload.TYPE, TrashActionPayload.CODEC,
						(payload, context) -> TrashServer.onAction((ServerPlayer) context.player(), payload.action()));
	}
}
