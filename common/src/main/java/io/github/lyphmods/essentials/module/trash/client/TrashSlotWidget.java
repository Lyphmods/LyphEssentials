package io.github.lyphmods.essentials.module.trash.client;

import io.github.lyphmods.essentials.EssentialsConfig;
import io.github.lyphmods.essentials.LyphEssentials;
import io.github.lyphmods.essentials.core.trash.Confirmation;
import io.github.lyphmods.essentials.mixin.AbstractContainerScreenAccessor;
import io.github.lyphmods.essentials.module.trash.ItemStackOps;
import io.github.lyphmods.essentials.module.trash.TrashActionPayload;
import io.github.lyphmods.essentials.module.trash.TrashActionPayload.Action;
import io.github.lyphmods.essentials.module.trash.TrashClientState;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

/**
 * The trash slot (docs/SPEC.md §2): drawn under the inventory frame, under the last hotbar slot,
 * following the frame when the recipe book moves it. It only sends requests: the server throws
 * and gives back, and its answer updates {@link TrashClientState}.
 */
final class TrashSlotWidget extends AbstractWidget {
	static final int SIZE = 22;
	private static final int ITEM_OFFSET = 3;
	/** The last hotbar slot of the survival inventory, relative to the frame. */
	private static final int LAST_HOTBAR_SLOT_X = 152;
	private static final Identifier PANEL = LyphEssentials.id("trash/panel");
	private static final Identifier ICON = LyphEssentials.id("trash/icon");
	private static final int HOVER = 0x80FFFFFF;
	private static final int ARMED = 0xA0E02020;

	private final AbstractContainerScreen<?> screen;
	private final Confirmation<ItemStack> confirmation = new Confirmation<>(ItemStackOps.INSTANCE);

	TrashSlotWidget(AbstractContainerScreen<?> screen) {
		super(0, 0, SIZE, SIZE, Component.translatable("lyph_essentials.trash"));
		this.screen = screen;
		place();
	}

	/** Under the frame, centred on the last hotbar slot; at the bottom right of the frame if the screen is too short. */
	private void place() {
		AbstractContainerScreenAccessor frame = (AbstractContainerScreenAccessor) screen;
		int x = frame.lyph$leftPos() + LAST_HOTBAR_SLOT_X - ITEM_OFFSET + 1;
		int y = frame.lyph$topPos() + frame.lyph$imageHeight();
		if (y + SIZE > screen.height) {
			x = frame.lyph$leftPos() + frame.lyph$imageWidth();
			y = frame.lyph$topPos() + frame.lyph$imageHeight() - SIZE - 4;
		}
		setPosition(x, y);
	}

	private static ItemStack held() {
		Minecraft minecraft = Minecraft.getInstance();
		return minecraft.player == null ? ItemStack.EMPTY : minecraft.player.containerMenu.getCarried();
	}

	@Override
	protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
		place();
		Font font = Minecraft.getInstance().font;
		int itemX = getX() + ITEM_OFFSET;
		int itemY = getY() + ITEM_OFFSET;
		ItemStack held = held();
		ItemStack content = TrashClientState.content();
		boolean armed = confirmation.isArmed(held, System.currentTimeMillis());

		graphics.blitSprite(RenderPipelines.GUI_TEXTURED, PANEL, getX(), getY(), SIZE, SIZE);
		if (armed) {
			graphics.fill(itemX, itemY, itemX + 16, itemY + 16, ARMED);
		}
		if (content.isEmpty()) {
			graphics.blitSprite(RenderPipelines.GUI_TEXTURED, ICON, itemX, itemY, 16, 16);
		} else {
			graphics.item(content, itemX, itemY);
			graphics.itemDecorations(font, content, itemX, itemY);
		}
		if (isHovered()) {
			graphics.fill(itemX, itemY, itemX + 16, itemY + 16, HOVER);
			if (held.isEmpty() && !content.isEmpty()) {
				graphics.setTooltipForNextFrame(font, content, mouseX, mouseY);
			} else {
				Component text = armed
						? Component.translatable("lyph_essentials.trash.confirm").withStyle(ChatFormatting.RED)
						: Component.translatable("lyph_essentials.trash");
				graphics.setTooltipForNextFrame(font, font.split(text, 200), mouseX, mouseY);
			}
		}
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
		if (!visible || !active || !isMouseOver(event.x(), event.y()) || event.button() > 1) {
			return false;
		}
		ItemStack held = held();
		if (held.isEmpty()) {
			if (!TrashClientState.content().isEmpty()) {
				send(Action.TAKE_BACK);
			}
			return true;
		}
		if (EssentialsConfig.TRASH_CONFIRM_VALUABLE.get() && ItemStackOps.isValuable(held)
				&& !confirmation.confirm(held, System.currentTimeMillis())) {
			return true;
		}
		send(event.button() == 1 ? Action.THROW_ONE : Action.THROW_ALL);
		return true;
	}

	private static void send(Action action) {
		LyphEssentials.platform().sendToServer(new TrashActionPayload(action));
	}

	@Override
	protected void updateWidgetNarration(NarrationElementOutput output) {
		output.add(NarratedElementType.TITLE, getMessage());
	}
}
