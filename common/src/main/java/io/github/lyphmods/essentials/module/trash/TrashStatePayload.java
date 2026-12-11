package io.github.lyphmods.essentials.module.trash;

import io.github.lyphmods.essentials.LyphEssentials;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.ItemStack;

/**
 * Server to client: whether the trash slot is available on this server, and what it holds. Sent
 * on join, after each action, and when the module is switched on or off.
 */
public record TrashStatePayload(boolean enabled, ItemStack content) implements CustomPacketPayload {
	public static final Type<TrashStatePayload> TYPE = new Type<>(LyphEssentials.id("trash_state"));
	public static final StreamCodec<RegistryFriendlyByteBuf, TrashStatePayload> CODEC = StreamCodec.composite(
			ByteBufCodecs.BOOL, TrashStatePayload::enabled,
			ItemStack.OPTIONAL_STREAM_CODEC, TrashStatePayload::content,
			TrashStatePayload::new);

	@Override
	public Type<TrashStatePayload> type() {
		return TYPE;
	}
}
