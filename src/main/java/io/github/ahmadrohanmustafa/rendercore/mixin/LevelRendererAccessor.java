package io.github.ahmadrohanmustafa.rendercore.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Uses a string target so this accessor can live in the common source set
 * without importing client-only Minecraft classes at compile time.
 */
@Mixin(targets = "net.minecraft.client.renderer.LevelRenderer")
public interface LevelRendererAccessor {
    @Accessor("multiDrawIndirectAvailable")
    boolean rendercore$isMultiDrawIndirectAvailable();
}
