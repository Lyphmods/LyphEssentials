package io.github.lyphmods.essentials.module.trash;

import io.github.lyphmods.essentials.LyphEssentials;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

/** Client to server: what the player did with the trash slot. The server applies it to what it knows the player holds. */
public record TrashActionPayload(Action action) implements CustomPacketPayload {
	public enum Action {
		THROW_ALL,
		THROW_ONE,
		TAKE_BACK,
		CLOSE
	}

	public static final Type<TrashActionPayload> TYPE = new Type<>(LyphEssentials.id("trash_action"));
	public static final StreamCodec<FriendlyByteBuf, TrashActionPayload> CODEC =
			CustomPacketPayload.codec(TrashActionPayload::write, TrashActionPayload::read);

	private static TrashActionPayload read(FriendlyByteBuf buf) {
		return new TrashActionPayload(buf.readEnum(Action.class));
	}

	private void write(FriendlyByteBuf buf) {
		buf.writeEnum(action);
	}

	@Override
	public Type<TrashActionPayload> type() {
		return TYPE;
	}
}
