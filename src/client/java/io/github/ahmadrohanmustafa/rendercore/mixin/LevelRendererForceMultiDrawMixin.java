package io.github.ahmadrohanmustafa.rendercore.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.device.DeviceInfo;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Experimental opt-in for Minecraft's existing MultiDrawIndirect terrain path.
 * Disabled unless -Drendercore.forceMultiDraw=true is supplied.
 */
@Mixin(LevelRenderer.class)
public abstract class LevelRendererForceMultiDrawMixin {
    @Shadow
    @Final
    @Mutable
    private boolean multiDrawIndirectAvailable;

    @Unique
    private boolean rendercore$checked;

    @Unique
    private boolean rendercore$originalAvailable;

    @Unique
    private boolean rendercore$deviceSupportsRequiredFeatures;

    @Inject(method = "render", at = @At("HEAD"))
    private void rendercore$applyExperimentalMultiDraw(CallbackInfo ci) {
        if (!this.rendercore$checked) {
            this.rendercore$checked = true;
            this.rendercore$originalAvailable = this.multiDrawIndirectAvailable;
            DeviceInfo info = RenderSystem.getDevice().getDeviceInfo();
            this.rendercore$deviceSupportsRequiredFeatures =
                    info.limits().maxDrawIndirectDrawCount() > 0
                    && info.features().nonZeroFirstInstance();
        }

        boolean force = Boolean.getBoolean("rendercore.forceMultiDraw");
        this.multiDrawIndirectAvailable = this.rendercore$originalAvailable
                || (force && this.rendercore$deviceSupportsRequiredFeatures);
    }
}
