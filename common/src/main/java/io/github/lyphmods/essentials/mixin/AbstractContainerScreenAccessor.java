package io.github.lyphmods.essentials.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Read-only access to where a container screen draws its frame, so the trash slot can follow it
 * (the recipe book moves it). Neither loader offers this on both sides (docs/COMPATIBILITY.md).
 */
@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {
	@Accessor("leftPos")
	int lyph$leftPos();

	@Accessor("topPos")
	int lyph$topPos();

	@Accessor("imageWidth")
	int lyph$imageWidth();

	@Accessor("imageHeight")
	int lyph$imageHeight();
}
