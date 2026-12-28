# Verification

## MPL distribution check

The MPL-labelled 0.1.0 build was verified separately from the earlier 0.1.0 artefact recorded below. Its SHA-256 is `1cab27a81c791ede65830b157893901460913e7506b8a088ae17870be7c2a0f2`.

- `./gradlew clean build` passed all 19 Spock tests with JDK 25 and Gradle 9.9.4.
- The outer JAR declared `MPL-2.0`, carried the canonical licence and third-party notice, and contained a source ZIP matching the local source files and build configuration.
- The sole nested JAR matched the Apache Groovy 5.0.8 Maven Central binary byte for byte. Its upstream licence, notice, and additional ASM and ANTLR licence files were present.
- The Forge 68.0.2 dedicated test server discovered bundled Groovy, reported `Done` in a fresh world, generated the same default exposure values, and shut down cleanly. No player connected during this smoke test.
- The release workflow's packaging check passed locally. The GitHub and CurseForge publishing steps were not run.

Verification establishes the behaviour demonstrated by a particular build under known conditions. It should not imply certainty beyond the scope of the tests performed.

## Agoraphobia 0.1.0

### Build verification

| Property | Result |
|---|---|
| JDK | 25.0.2 |
| Build command | `./gradlew clean build` |
| Spock specifications | 18 of 18 test cases passed |
| Build result | Successful |

The release artefact subjected to verification has the following SHA-256 checksum:

```text
649522aab5f5b665faff7523d84bd7312b781f17e44d82e436ded70e1f2f327a
```

### Dedicated server smoke test

The packaged mod was subjected to a smoke test using a fresh dedicated server installation under the following conditions:

| Property | Environment |
|---|---|
| Platform | macOS arm64 |
| Minecraft Java Edition | 26.4.1 |
| Forge | 68.0.2 |
| Embedded Groovy | 5.0.8 |
| Installed mods | Agoraphobia only |

The following behaviour was observed:

- Forge successfully loaded the release JAR.
- Forge discovered the embedded Groovy runtime without requiring a separate installation.
- The server successfully initialised the world and reported `Done`.
- The server generated `world/serverconfig/agoraphobia-server.toml` with the expected default values.
- The server shut down cleanly upon receiving the `stop` command.

Hardware-reporting and LAN discovery warnings were present in the server logs but did not prevent successful initialisation.

### Verification boundaries

No player connected to the server during the smoke test.

The results therefore establish successful dedicated server initialisation, dependency discovery, configuration generation, and orderly shutdown. They do not, independently, establish correct in-game behaviour.

Client and singleplayer initialisation, shelter geometry, exposure damage, and multiplayer behaviour remain subject to the [manual playtest checklist](../README.md#playtesting-and-verification).

## Reproducing the smoke test

The following procedure is intended to verify the distributable artefact independently of the development environment.

1. With JDK 25 installed, build the project:

   ```bash
   ./gradlew clean build
   ```

2. Create an empty test directory and install the dedicated server using the official Forge 26.4.1-68.0.2 installer:

   ```bash
   java -jar <forge-installer.jar> --installServer
   ```

3. Copy the distributable artefact:

   ```text
   build/libs/agoraphobia-0.1.0.jar
   ```

   into the test server's `mods/` directory. Leave the directory otherwise empty to ensure that no additional mod or independently installed Groovy runtime influences the result.

4. Review and accept the Minecraft EULA if you agree to its terms.

5. Start the dedicated server:

   ```bash
   bash run.sh nogui
   ```

   On Windows, use the corresponding Windows launch script.

6. Inspect `logs/latest.log` and verify the following:

   - Discovery of the embedded Groovy dependency.
   - Successful server initialisation, indicated by `Done`.
   - Generation of the server configuration file with the expected defaults.

7. Enter `stop` in the server console and confirm that the server shuts down cleanly.

A successful smoke test establishes that the packaged mod can initialise within a clean, compatible Forge dedicated server environment without a separately installed Groovy runtime. Broader gameplay verification remains a distinct undertaking.
