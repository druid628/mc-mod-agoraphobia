# Developer guide

Use JDK 25 and run `./gradlew clean build` from the project root. ForgeGradle materializes mapped Minecraft sources on first use. That step downloads dependencies and can take several minutes.

| Area | Implementation |
| --- | --- |
| Versions and packaging | `gradle.properties`, `build.gradle`, and `gradle/wrapper/` |
| Forge entry point, configuration, and shelter | `src/main/groovy/io/github/druid628/agoraphobia/Agoraphobia.groovy` |
| Clock classification and per-player timers | `src/main/groovy/io/github/druid628/agoraphobia/domain/` |
| Damage registry entry, armor bypass, and death text | `src/main/resources/data/` and `src/main/resources/assets/` |

At player tick end, the adapter checks exemptions, then scans the loaded column for shelter. The world-surface heightmap bounds the scan. If exposed, the adapter reads the dimension's default clock and advances that player's timer. At the threshold it calls vanilla `hurtServer` with the data-driven exposure damage type. Cover and exemptions clear the counter. Logout, respawn, dimension changes, and server stop also clear the relevant state.

Gradle builds an unclassified release JAR with the Groovy runtime and Jar-in-Jar metadata under `META-INF/jarjar/`. The `-slim.jar` is an intermediate artifact. See [verification](verification.md) for the clean-install procedure.
