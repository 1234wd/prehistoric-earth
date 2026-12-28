# PREHISTORIC EARTH - Roadmap

The implementation agent should choose and refine the most efficient engineering phases after inspecting the live repository, exact Minecraft 26.4 sources, current Fabric documentation, and comparable projects. The outline below records the project's broad objectives, not a mandatory implementation sequence.

| Area | Goal | Status |
|---|---|---|
| Build foundation | Pinned Minecraft 26.4 / Fabric toolchain, server-only skeleton entrypoint, reproducible Gradle wrapper, and reported clean build. | **Complete; committed to main (2026-12-28)** |
| Source audit and architecture proof | Inspect exact Minecraft 26.4 sources and prove the automatic default world preset, dedicated-server loading, and vanilla-client compatibility before committing to a generator architecture. | Next |
| Geography | Deterministic continents, ocean basins, shelves, coasts, mountain belts, plateaus, and multi-scale relief. | Not started |
| Climate and ecology | Coherent climate fields, vanilla biome mapping, surface materials, and vegetation distribution. | Not started |
| Hydrology | Connected drainage, tributaries, trunk rivers, lakes, wetlands, floodplains, and deltas. | Not started |
| Glacial systems | Regionally coherent ice sheets, glaciers, moraines, outwash, drumlins, eskers, kettle lakes, and permafrost terrain. | Not started |
| Integration and release | Compatibility, performance, save/restart safety, server/client testing, documentation, release JAR, and checksums. | Not started |

A phase is not complete merely because the code compiles. Keep the acceptance evidence and known limitations in [docs/PROJECT_STATUS.md](docs/PROJECT_STATUS.md).