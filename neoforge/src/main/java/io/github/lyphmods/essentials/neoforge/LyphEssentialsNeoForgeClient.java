package io.github.lyphmods.essentials.neoforge;

import io.github.lyphmods.essentials.LyphEssentials;
import io.github.lyphmods.essentials.module.trash.TrashClientState;
import io.github.lyphmods.essentials.module.trash.client.TrashScreens;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;

/** NeoForge client entry point: the trash slot in the inventory screen. */
@Mod(value = LyphEssentials.MOD_ID, dist = Dist.CLIENT)
public final class LyphEssentialsNeoForgeClient {
	public LyphEssentialsNeoForgeClient() {
		NeoForge.EVENT_BUS.addListener((ScreenEvent.Init.Post event) -> TrashScreens.onInit(event.getScreen(), event::addListener));
		NeoForge.EVENT_BUS.addListener((ScreenEvent.Closing event) -> TrashScreens.onClosed(event.getScreen()));
		NeoForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingOut event) -> TrashClientState.onDisconnect());
	}
}
