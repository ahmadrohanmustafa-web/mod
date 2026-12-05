# RenderCore

A standalone Fabric client mod for Minecraft 26.3.

## Goals

- Improve vanilla terrain rendering using repeatable Spark client profiles.
- Preserve vanilla visual quality.
- Do not require Sodium or replace the renderer blindly.
- Benchmark every change against a controlled baseline.

## Target environment

- Minecraft 26.3
- Fabric Loader 0.20.1
- Fabric API 0.166.0+26.3
- Java 25
- Fabric Loom 1.19-SNAPSHOT

## Current status

This is the initial project scaffold. It contains the build configuration, mod metadata, client entrypoint, and CI build workflow. It does not yet contain renderer optimizations and makes no FPS-improvement claims.

## Initial investigation

The supplied Spark profiles show substantial time under vanilla opaque terrain rendering, chunk-section rendering, and OpenGL draw submission. Those percentages are nested profiler samples, not additive costs. They identify a promising area to investigate, but do not by themselves prove whether CPU submission or GPU execution is the limiting factor.

## Engineering rules

1. Inspect the exact Minecraft 26.3 implementation before modifying it.
2. Preserve visual correctness and vanilla graphics settings.
3. Make one isolated change at a time.
4. Compare repeated runs in the same world, camera position, render distance, and warm-up state.
5. Keep an optimization only when measurements show a repeatable improvement.
