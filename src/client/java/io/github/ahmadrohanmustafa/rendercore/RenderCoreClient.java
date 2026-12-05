package io.github.ahmadrohanmustafa.rendercore;

import io.github.ahmadrohanmustafa.rendercore.mixin.LevelRendererAccessor;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RenderCoreClient implements ClientModInitializer {
    public static final String MOD_ID = "rendercore";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static boolean terrainDiagnosticsLogged;

    @Override
    public void onInitializeClient() {
        LOGGER.info("RenderCore initialized. Read-only renderer diagnostics enabled.");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (!terrainDiagnosticsLogged && client.level != null) {
                terrainDiagnosticsLogged = true;
                boolean available = ((LevelRendererAccessor) client.levelRenderer)
                        .rendercore$isMultiDrawIndirectAvailable();
                boolean active = client.levelRenderer.isChunkRenderingUsingMultiDrawIndirect();

                LOGGER.info("RenderCore diagnostic: Minecraft multiDrawIndirect setting = {}",
                        client.multiDrawIndirect);
                LOGGER.info("RenderCore diagnostic: MultiDrawIndirect available = {}", available);
                LOGGER.info("RenderCore diagnostic: active terrain renderer = {}",
                        active ? "multidrawindirect" : "naive");
            }
        });
    }
}