# Minecraft Fabric 26.4 Server Source Code — local audit workspace

This directory is a reference and audit workspace for the exact Minecraft Java Edition 26.4 server environment used by PREHISTORIC EARTH.

## Important licensing boundary

Do **not** commit or upload the Minecraft server JAR, Mojang/Microsoft-owned game code, decompiled Minecraft source, game assets, or copied proprietary files to this repository unless you have explicit permission or a verified redistribution license.

Fabric Loom may generate decompiled Minecraft sources locally for development and inspection. Keep those generated sources and the original server/game JARs on the local machine, outside Git tracking. Use them to inspect the exact target version and record findings in original notes.

## What may be tracked here

- Exact Minecraft version/build identifier and SHA-256 hashes of locally held JARs (hashes only; do not upload the JAR).
- Fabric Loader, Fabric API, Loom, Gradle and mappings versions, with official download/reference links.
- Original notes about relevant classes, methods, registries, codecs, world-generation flow, height limits, carvers and aquifers.
- Small original test code written for PREHISTORIC EARTH.
- Links to official documentation and source repositories, with license/provenance notes.

## Local-only material

Keep the following outside GitHub:
- Minecraft server/client JARs and libraries where redistribution is not permitted.
- Decompiled Minecraft source trees and generated sources.
- Assets or other game files copied from the official distribution.

See the repository-level ignore policy and verify `git status --short` before every commit.

## Audit objective

Establish the exact 26.4 implementation details before choosing the PREHISTORIC EARTH generator architecture. Do not infer 26.4 behavior from older Minecraft versions or third-party mods without verifying the exact target.
