package io.github.lyphmods.essentials;

import io.github.lyphmods.core.api.ConfigOption;
import io.github.lyphmods.core.api.LyphConfig;
import io.github.lyphmods.core.api.Scope;

/**
 * Every module's options, in one LyphCore configuration (one per mod), each module under its own
 * key prefix (docs/SPEC.md §1). Keys never change once released: players would lose their value.
 */
public final class EssentialsConfig {
	private static final LyphConfig.Builder BUILDER = LyphConfig.builder(LyphEssentials.MOD_ID);

	// Trash slot (docs/SPEC.md §2)
	public static final ConfigOption<Boolean> TRASH_ENABLED = BUILDER.bool("trash.enabled", true, Scope.SERVER);
	public static final ConfigOption<Boolean> TRASH_VISIBLE = BUILDER.bool("trash.visible", true, Scope.CLIENT);
	public static final ConfigOption<Boolean> TRASH_CONFIRM_VALUABLE = BUILDER.bool("trash.confirm_valuable", true, Scope.CLIENT);

	public static final LyphConfig CONFIG = BUILDER.build();

	private EssentialsConfig() {
	}
}
