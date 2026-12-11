package io.github.lyphmods.essentials.platform;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

/** What the common code needs from the loader; each loader module implements it. */
public interface Platform {
	/** Sends {@code payload} to {@code player}, if the player's client runs LyphEssentials. */
	void sendToPlayer(ServerPlayer player, CustomPacketPayload payload);

	/** Sends {@code payload} from the client to its server. Client only. */
	void sendToServer(CustomPacketPayload payload);
}
