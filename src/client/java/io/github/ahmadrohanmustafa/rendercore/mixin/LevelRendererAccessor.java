package io.github.ahmadrohanmustafa.rendercore.mixin;

import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LevelRenderer.class)
public interface LevelRendererAccessor {
    @Accessor("multiDrawIndirectAvailable")
    boolean rendercore$isMultiDrawIndirectAvailable();
}
