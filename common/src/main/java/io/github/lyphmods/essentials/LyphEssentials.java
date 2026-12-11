package io.github.lyphmods.essentials;

import io.github.lyphmods.core.api.LyphConfigs;
import io.github.lyphmods.essentials.module.trash.TrashServer;
import io.github.lyphmods.essentials.platform.Platform;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Loader-independent entry point: each loader module calls {@link #init(Platform)} once at
 * startup. Registers the configuration (every module's options) with LyphCore.
 */
public final class LyphEssentials {
	public static final String MOD_ID = "lyph_essentials";
	public static final Logger LOG = LoggerFactory.getLogger(MOD_ID);

	private static Platform platform;

	private LyphEssentials() {
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static Platform platform() {
		if (platform == null) {
			throw new IllegalStateException("LyphEssentials is not initialised yet");
		}
		return platform;
	}

	public static void init(Platform loaderPlatform) {
		platform = loaderPlatform;
		LyphConfigs.register(EssentialsConfig.CONFIG);
		TrashServer.init();
		LOG.info("LyphEssentials loaded");
	}
}
