package io.github.lyphmods.essentials.core.trash;

/** Which stacks ask for a confirmation before being thrown away (docs/SPEC.md §2). */
public final class Valuables {
	private Valuables() {
	}

	/**
	 * @param rarityLevel 0 common, 1 uncommon, 2 rare, 3 epic (Minecraft's {@code Rarity} order)
	 */
	public static boolean isValuable(boolean enchanted, boolean renamed, int rarityLevel, boolean holdsItems) {
		return enchanted || renamed || rarityLevel >= 2 || holdsItems;
	}
}
