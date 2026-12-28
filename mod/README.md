# PREHISTORIC EARTH - mod project

Fabric mod for **Minecraft: Java Edition 26.4**, dedicated server only.

> Phase 1 skeleton: the mod compiles and loads, but does not change world generation yet.

## Pinned toolchain

| Component | Version |
|---|---|
| Minecraft | `26.4` |
| Java | `25` |
| Fabric Loader | `0.20.1` |
| Fabric Loom | `1.19.7` |
| Gradle wrapper | `9.8.0` |
| Fabric API | not used yet |

All versions live in `gradle.properties`; none is a snapshot or dynamic version.

## Build

You need a **JDK 25** installed (for example Eclipse Temurin 25) and internet access on the first build.

- Windows (PowerShell or Command Prompt), inside the `mod` folder: `gradlew.bat build`
- Linux / macOS, inside the `mod` folder: `chmod +x gradlew && ./gradlew build`

Result: `build/libs/prehistoric-earth-0.1.0.jar`.

The first build downloads Minecraft 26.4 and its libraries through Fabric Loom into the local Gradle cache for compilation only; nothing from Minecraft is stored in this repository.

## Useful Loom tasks (used from Phase 2 onward)

- `gradlew genSources` - generates local Minecraft 26.4 sources for inspection (kept in the Gradle cache, never committed).

## Layout

- `src/main/java/com/prehistoricearth/` - original mod source.
- `src/main/resources/fabric.mod.json` - Fabric metadata (`environment: "server"`).
