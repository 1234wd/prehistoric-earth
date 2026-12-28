package com.prehistoricearth;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * PREHISTORIC EARTH - server-only entrypoint.
 *
 * <p>Phase 1 skeleton: this class only proves that the mod loads on a dedicated
 * Fabric server for Minecraft 26.4. World generation itself is added in later
 * phases. This mod never references {@code net.minecraft.client}; it must stay
 * installable on a dedicated server only.</p>
 */
public final class PrehistoricEarth implements ModInitializer {
	public static final String MOD_ID = "prehistoric_earth";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("PREHISTORIC EARTH loaded (server-only, single fixed default preset)");
	}
}
