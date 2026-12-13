package dev.hackfire.mobileshaderfix;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MobileShaderFix implements ModInitializer {
    public static final String MOD_ID = "mobile_shader_fix";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("MobileShaderFix loaded. Iris shader sources will be checked before pipeline creation.");
    }
}
