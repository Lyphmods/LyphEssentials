package io.github.lyphmods.essentials.fabric;

import io.github.lyphmods.essentials.LyphEssentials;
import io.github.lyphmods.essentials.module.trash.TrashActionPayload;
import io.github.lyphmods.essentials.module.trash.TrashServer;
import io.github.lyphmods.essentials.module.trash.TrashStatePayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

/** Fabric entry point (both sides): payloads, server lifecycle and players, then the common code. */
public final class LyphEssentialsFabric implements ModInitializer {
	@Override
	public void onInitialize() {
		PayloadTypeRegistry.clientboundPlay().register(TrashStatePayload.TYPE, TrashStatePayload.CODEC);
		PayloadTypeRegistry.serverboundPlay().register(TrashActionPayload.TYPE, TrashActionPayload.CODEC);
		ServerPlayNetworking.registerGlobalReceiver(TrashActionPayload.TYPE, (payload, context) -> TrashServer.onAction(context.player(), payload.action()));
		ServerLifecycleEvents.SERVER_STARTED.register(TrashServer::onServerStarted);
		ServerLifecycleEvents.SERVER_STOPPED.register(server -> TrashServer.onServerStopped());
		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> TrashServer.onPlayerJoin(handler.player));
		ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> TrashServer.onPlayerLeave(handler.player));
		LyphEssentials.init(new FabricPlatform());
	}
}
