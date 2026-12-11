package io.github.lyphmods.essentials.neoforge;

import io.github.lyphmods.essentials.platform.Platform;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.PacketDistributor;

/** {@link Platform} on NeoForge. */
final class NeoForgePlatform implements Platform {
	@Override
	public void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
		if (player.connection.hasChannel(payload)) {
			PacketDistributor.sendToPlayer(player, payload);
		}
	}

	@Override
	public void sendToServer(CustomPacketPayload payload) {
		var connection = Minecraft.getInstance().getConnection();
		if (connection != null && connection.hasChannel(payload)) {
			ClientPacketDistributor.sendToServer(payload);
		}
	}
}
