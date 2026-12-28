# Developer Guide

## Development environment

With JDK 25 installed, run the following command from the project root:

```bash
./gradlew clean build
```

On its first invocation, ForgeGradle materialises the mapped Minecraft sources and downloads the requisite dependencies. This process may take several minutes.

## Repository structure

| Area of responsibility | Implementation |
|---|---|
| Version management, build configuration, and packaging | `gradle.properties`, `build.gradle`, and `gradle/wrapper/` |
| Forge entry point, configuration, and shelter detection | `src/main/groovy/io/github/druid628/agoraphobia/Agoraphobia.groovy` |
| Clock classification and per-player exposure timers | `src/main/groovy/io/github/druid628/agoraphobia/domain/` |
| Damage registration, armour bypass, and death messages | `src/main/resources/data/` and `src/main/resources/assets/` |

## Exposure lifecycle

Exposure is evaluated on the server at the end of each player tick.

The implementation separates exposure timing and clock classification from the Minecraft-specific concerns of shelter detection and damage application.

Each evaluation follows a defined sequence:

1. Determine whether the player is exempt from exposure.
2. Examine the player's loaded block column for qualifying shelter, using the world-surface heightmap to bound the scan.
3. Where the player remains exposed, determine the current time classification using the dimension's default clock.
4. Advance the player's individual exposure timer.
5. Upon reaching the applicable exposure threshold, invoke Minecraft's native `hurtServer` method using the registered, data-driven exposure damage type.

Seeking shelter or entering an exempt state clears the exposure counter.

Exposure state is also cleared upon logout, respawn, dimension changes, and server shutdown, preventing accumulated exposure from carrying across unrelated gameplay sessions or contexts.

## Packaging and distribution

Gradle produces an unclassified release JAR containing the mod and its bundled Groovy runtime, with the corresponding Jar-in-Jar metadata located beneath:

```text
META-INF/jarjar/
```

The `-slim.jar` is an intermediate build artefact and is not intended for distribution.

The unclassified JAR is the distributable artefact. It includes Groovy and the corresponding Agoraphobia source ZIP under `META-INF/`. See [source extraction instructions](../SOURCE.md) and [third-party notices](../THIRD-PARTY-NOTICES.md). Players install only the outer JAR.

The [resolved dependency inventory](dependency-inventory.md) records the audited build, runtime, and test classpaths. Recheck the licence and notice files of any component added to the distributable.

Consult the [verification guide](verification.md) for the clean-install verification procedure.
