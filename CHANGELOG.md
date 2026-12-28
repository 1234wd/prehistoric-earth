# Changelog

All notable changes to PREHISTORIC EARTH are recorded here. Each entry distinguishes implementation, verification, and delivery.

## Unreleased

### Phase 1 - Build foundation (2026-12-27 to 2026-12-28)

Added:
- A Fabric mod project under `mod/` targeting **Minecraft Java Edition 26.4** exactly.
- Pinned starting toolchain: Java 25, Fabric Loader 0.20.1, Fabric Loom 1.19.7, Gradle wrapper 9.8.0.
- Server-only entrypoint `com.prehistoricearth.PrehistoricEarth` with no client entrypoint or client class references.
- Fabric metadata declaring `environment: "server"`.
- Root and mod-level ignore rules protecting local caches, build outputs, world saves, secrets, Minecraft binaries, and generated/decompiled game sources.
- Build and project-status documentation.

Reported build verification (from the Phase 1 package's verification report):
- A clean Linux sandbox build using Temurin JDK 25.0.5.1 and Gradle 9.8.0 completed successfully.
- Reported output: `prehistoric-earth-0.1.0.jar`.
- Reported JAR inspection found the original mod entrypoint, Fabric metadata, and manifest only; no `net/minecraft/client` reference was found.
- Reported artifact SHA-256: `7afe01588c52b812450dbf910eac319fcf047897cebb1fa8843bcc277477871b`.

Delivery:
- Phase 1 source files were supplied in `PREHISTORIC-EARTH-PHASE-01-BUILD-FOUNDATION-GITHUB-PUSH.zip`.
- On 2026-12-28, following the owner's explicit request, the reviewed Phase 1 repository changes were committed and pushed to the GitHub `main` branch.
- The commit updates the project build foundation; it does not include the compiled mod JAR or any proprietary Minecraft files.

Not yet verified:
- Dedicated server startup with the mod installed.
- Successful login from a clean, unmodified vanilla Minecraft 26.4 client.
- Any PREHISTORIC EARTH terrain or biome generation. World generation is not implemented in Phase 1.
