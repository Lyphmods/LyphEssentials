package io.github.lyphmods.essentials.fabric;

import io.github.lyphmods.essentials.module.trash.TrashClientState;
import io.github.lyphmods.essentials.module.trash.TrashStatePayload;
import io.github.lyphmods.essentials.module.trash.client.TrashScreens;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;

/** Fabric client entry point: the trash slot in the inventory screen. */
public final class LyphEssentialsFabricClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientPlayNetworking.registerGlobalReceiver(TrashStatePayload.TYPE, (payload, context) -> TrashClientState.receive(payload));
		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> TrashClientState.onDisconnect());
		ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
			TrashScreens.onInit(screen, Screens.getWidgets(screen)::add);
			ScreenEvents.remove(screen).register(TrashScreens::onClosed);
		});
	}
}
