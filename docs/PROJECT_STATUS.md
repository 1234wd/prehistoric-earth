# PREHISTORIC EARTH - Project status record

Last updated: 2026-12-28, after the Phase 1 GitHub push.

This file distinguishes the contents of the repository from results reported by the external coding workspace. A reported build is not the same as an independently repeated build or a successful Minecraft gameplay test.

## Repository state

| Item | State |
|---|---|
| Repository | `1234wd/prehistoric-earth` |
| Default branch | `main` |
| Visibility | Public at the time of the Phase 1 inspection; owner may change this in GitHub settings. |
| Phase 1 source | Committed to `main` on 2026-12-28 after the owner supplied a reviewed ZIP and explicitly requested a direct push. |
| Obsolete Minecraft source-workspace directory | Absent; it was removed in the prior commits and was not recreated. |
| `mod/` | Contains the Gradle wrapper, build files, Fabric metadata, original Java entrypoint, and project README. |
| Local generated Minecraft sources | Not included. These must remain local and must not be committed unless redistribution rights are independently established. |

## Phase summary

| Phase | Status |
|---|---|
| 1 - Build foundation | Source committed to GitHub; build success is reported by the package's verification report. |
| 2 - Exact 26.4 source audit and architecture proof | Not started. |
| Later world-generation work | Not started. |

## Phase 1 - What is in the repository

- Root `.gitignore`: protection for build output, caches, proprietary Minecraft binaries and generated source, world saves, and secrets. The standard Gradle wrapper JAR is explicitly allowed.
- `mod/.gitignore`: local Gradle/Loom state and generated output exclusions.
- `mod/settings.gradle`, `mod/build.gradle`, `mod/gradle.properties`: pinned Fabric Loom project.
- `mod/gradlew`, `mod/gradlew.bat`, `mod/gradle/wrapper/gradle-wrapper.properties`, `mod/gradle/wrapper/gradle-wrapper.jar`: Gradle 9.8.0 wrapper.
- `mod/src/main/java/com/prehistoricearth/PrehistoricEarth.java`: original server-side entrypoint.
- `mod/src/main/resources/fabric.mod.json`: Fabric mod metadata with `environment: "server"`.
- `mod/README.md`: build instructions and project layout.

The ZIP manifest identified `mod/.gitkeep` as the only deletion. The unrelated research, dataset, design, and testing placeholder files were preserved.

## Phase 1 - Toolchain recorded by the builder

| Component | Recorded value |
|---|---|
| Minecraft | `26.4` |
| Java | `25` |
| Fabric Loader | `0.20.1` |
| Fabric Loom | `1.19.7` |
| Gradle wrapper distribution | `9.8.0` |
| Fabric API | Not used by the minimal skeleton |

Re-check all versions and APIs against official metadata and the exact 26.4 sources before implementing world generation.

## Phase 1 - Build evidence reported in the supplied package

The ZIP's `VERIFICATION-REPORT.md` reports a clean Linux build with Temurin JDK 25.0.5.1 and Gradle 9.8.0, with Fabric Loom 1.19.7, ending in `BUILD SUCCESSFUL`.

The report says the generated `prehistoric-earth-0.1.0.jar` contained:
- `META-INF/MANIFEST.MF`
- `com/prehistoricearth/PrehistoricEarth.class`
- `fabric.mod.json`

Reported artifact SHA-256:

`7afe01588c52b812450dbf910eac319fcf047897cebb1fa8843bcc277477871b`

These build and artifact-inspection claims are package-reported results. They were not independently reproduced as part of the GitHub push operation.

## Important limitations

- **No prehistoric world generation exists yet.** The entrypoint only logs a startup message. No continents, ocean basins, mountains, climate fields, biome selection, rivers, lakes, glaciers, or glacial landforms have been implemented.
- **Dedicated-server startup has not been verified.** The package explicitly lists this as a pending test.
- **Vanilla-client join compatibility has not been verified.** It requires a clean Minecraft Java 26.4 client joining a server with the mod installed.
- **Minecraft 26.4 generated source has not yet been audited.** Use Fabric Loom's `genSources` locally and keep decompiled/generated game code outside Git.
- **No performance benchmark has been run for world generation.** There is no implemented world generator to benchmark.
- **No new-world/default-preset proof exists yet.** Phase 1 does not register or activate the final world preset.
- **Nether and End behaviour has not been changed or tested.**

## Delivery workflow

ZIP-first delivery remains the default for future phases. Every package should preserve repository-relative paths and include a manifest, checksums, verification report, and deletion list. The owner normally applies and pushes the ZIP using a local Git client.

A direct GitHub push may be performed only when the owner explicitly requests it and the authorised GitHub integration supports the action. Phase 1 was pushed after such an explicit request. Never ask the owner to paste passwords, access tokens, or other secrets into chat.

## Next engineering objective

Inspect the live 26.4 repository/toolchain state, generate and inspect the exact Minecraft 26.4 sources locally, verify world preset and dedicated-server lifecycle behaviour, and produce a minimal architecture proof before large-scale world-generation implementation begins.
