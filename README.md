# PREHISTORIC EARTH

A scientifically inspired Pleistocene world-generation engine for Minecraft Java Edition 26.4 using Fabric.

PREHISTORIC EARTH aims to turn the Minecraft Overworld into one vast, connected, Late Pleistocene / Last Glacial Maximum-inspired landscape: continental-scale landmasses and ocean basins, exposed continental shelves, mountain systems, ice sheets and glaciers, connected river networks, lakes and wetlands, and climate-controlled tundra, cold steppe, boreal forest and temperate zones.

## Product rules

- **Minecraft Java Edition 26.4**, Fabric, **dedicated server only**; unmodified vanilla 26.4 clients must be able to join without installing anything.
- **One fixed, built-in default Overworld preset.** No config files, preset picker, commands, or settings. The normal world seed still changes the world.
- Vanilla blocks and vanilla registries only unless a later, documented compatibility proof establishes a safe alternative.
- No custom mobs, dinosaurs, items, tools, blocks, or client content.
- Deterministic, seam-free generation driven by global coordinates and suitable for multiplayer servers.

## Current status

**Phase 1 (build foundation) is committed to the GitHub `main` branch. World generation is not implemented yet.**

The current mod is a minimal server-side Fabric entrypoint. It logs that the mod loaded; it does not yet change terrain, biomes, rivers, glaciers, or any other world-generation behaviour.

See [docs/PROJECT_STATUS.md](docs/PROJECT_STATUS.md) for the verified state record and [ROADMAP.md](ROADMAP.md) for the project's implementation roadmap.

## Phase 1 build toolchain

| Component | Pinned value |
|---|---|
| Minecraft Java Edition | `26.4` |
| Java | `25` |
| Fabric Loader | `0.20.1` |
| Fabric Loom | `1.19.7` |
| Gradle wrapper | `9.8.0` |
| Fabric API | Not included yet; add only if a real feature requires it |

The exact dependencies must be re-checked before each later phase. Avoid snapshots and dynamic version selectors in reproducible builds.

## Repository layout

| Path | Contents |
|---|---|
| `mod/` | Fabric mod Gradle project, original Java source, and Fabric metadata. See [mod/README.md](mod/README.md). |
| `docs/` | Project status and design documents populated as engineering work progresses. |
| `research/` | Source-linked scientific and technical research notes. |
| `source_references/` | Notes on Minecraft 26.4, Fabric, and comparable projects. |
| `datasets/` | Reserved for properly licensed datasets. Empty placeholders do not imply that real geospatial data is present. |
| `testing/` | Test plans, benchmarks, and recorded test results. |

## Build

Requirements: a **JDK 25** and internet access for the first build.

Windows PowerShell, from the repository root:

```powershell
Set-Location .\mod
.\gradlew.bat build
```

Linux/macOS, from the repository root:

```sh
cd mod
chmod +x gradlew
./gradlew build
```

The output JAR is written to `mod/build/libs/prehistoric-earth-<version>.jar`. Fabric Loom downloads Minecraft and its libraries into the local Gradle cache for compilation; proprietary game files and generated Minecraft source must not be committed.

The Phase 1 JAR is only a skeleton. It does not yet change world generation. Do not use this phase's JAR as a release of the promised prehistoric world generator.

## Delivery and GitHub workflow

The project uses a **ZIP-first hand-off by default**: the coding agent prepares a complete, push-ready ZIP for each completed phase, preserving repository paths and including a manifest, verification report, and deletion list. The owner can apply and push that package using Visual Studio or VS Code.

The owner may also explicitly request a direct GitHub push when an authorised GitHub connection is available. Phase 1 was pushed to `main` on 2026-12-28 after the owner supplied the package and explicitly requested the push.

Do not commit Minecraft server/client JARs, decompiled Minecraft source, proprietary game assets, generated caches, world saves, secrets, or access tokens.
