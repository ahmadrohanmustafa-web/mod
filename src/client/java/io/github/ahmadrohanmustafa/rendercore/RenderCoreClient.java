package io.github.ahmadrohanmustafa.rendercore;

import io.github.ahmadrohanmustafa.rendercore.mixin.LevelRendererAccessor;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.device.DeviceInfo;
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
                DeviceInfo deviceInfo = RenderSystem.getDevice().getDeviceInfo();

                LOGGER.info("RenderCore diagnostic: Minecraft multiDrawIndirect setting = {}",
                        client.multiDrawIndirect);
                LOGGER.info("RenderCore diagnostic: MultiDrawIndirect available = {}", available);
                LOGGER.info("RenderCore diagnostic: device maxDrawIndirectDrawCount = {}",
                        deviceInfo.limits().maxDrawIndirectDrawCount());
                LOGGER.info("RenderCore diagnostic: device nonZeroFirstInstance = {}",
                        deviceInfo.features().nonZeroFirstInstance());
                LOGGER.info("RenderCore diagnostic: device multiDrawIndirect feature = {}",
                        deviceInfo.features().multiDrawIndirect());
                LOGGER.info("RenderCore diagnostic: driver multiDrawIndirect known issues = {}",
                        deviceInfo.hintsAndWorkarounds().multiDrawIndirectHasKnownIssues());
                LOGGER.info("RenderCore diagnostic: active terrain renderer = {}",
                        active ? "multidrawindirect" : "naive");
            }
        });
    }
}
