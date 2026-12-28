# Verification

## Agoraphobia 0.1.0

On JDK 25.0.2, `./gradlew clean build` passed all 18 Spock cases. The tested release JAR had SHA-256 `649522aab5f5b665faff7523d84bd7312b781f17e44d82e436ded70e1f2f327a`.

A fresh Minecraft Java 26.4.1 / Forge 68.0.2 dedicated installation on macOS arm64 loaded the release JAR as its sole mod. Forge discovered the embedded Groovy 5.0.8 dependency. The server initialized the world, reported `Done`, generated `world/serverconfig/agoraphobia-server.toml` with the expected defaults, and exited cleanly after `stop`.

The server logged hardware-reporting and LAN discovery warnings and completed startup. The smoke test had no connected player. Client and singleplayer launch, shelter geometry, damage, and multiplayer behavior remain covered by the [manual playtest checklist](../README.md#playtest-checklist).

## Repeat the smoke test

1. Build with `./gradlew clean build` on JDK 25.
2. In an empty test directory, run the official Forge 26.4.1-68.0.2 installer with `java -jar <forge-installer.jar> --installServer`.
3. Place `build/libs/agoraphobia-0.1.0.jar` in the test server's `mods/` directory. Leave that directory otherwise empty.
4. Accept the Minecraft EULA in the test install if you agree to its terms, then run `bash run.sh nogui` or the Windows equivalent.
5. Check `logs/latest.log` for Groovy discovery and `Done`. Confirm the generated server TOML, then enter `stop`.
