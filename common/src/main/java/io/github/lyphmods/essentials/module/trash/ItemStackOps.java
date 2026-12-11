package io.github.lyphmods.essentials.module.trash;

import io.github.lyphmods.essentials.core.trash.StackOps;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;

/** {@link StackOps} for Minecraft's ItemStack, plus the valuable test of docs/SPEC.md §2. */
public final class ItemStackOps implements StackOps<ItemStack> {
	public static final ItemStackOps INSTANCE = new ItemStackOps();

	private ItemStackOps() {
	}

	@Override
	public ItemStack empty() {
		return ItemStack.EMPTY;
	}

	@Override
	public boolean isEmpty(ItemStack stack) {
		return stack.isEmpty();
	}

	@Override
	public int count(ItemStack stack) {
		return stack.getCount();
	}

	@Override
	public int maxCount(ItemStack stack) {
		return stack.getMaxStackSize();
	}

	@Override
	public boolean sameItem(ItemStack a, ItemStack b) {
		return ItemStack.isSameItemSameComponents(a, b);
	}

	@Override
	public ItemStack withCount(ItemStack stack, int count) {
		return count <= 0 ? ItemStack.EMPTY : stack.copyWithCount(count);
	}

	/** Enchanted, renamed, rare or better, or able to hold items. */
	public static boolean isValuable(ItemStack stack) {
		return io.github.lyphmods.essentials.core.trash.Valuables.isValuable(
				stack.isEnchanted(),
				stack.has(DataComponents.CUSTOM_NAME),
				stack.getRarity().ordinal(),
				stack.has(DataComponents.CONTAINER) || stack.has(DataComponents.BUNDLE_CONTENTS));
	}
}
