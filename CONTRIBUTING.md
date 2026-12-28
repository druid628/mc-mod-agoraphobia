# Contributing to Agoraphobia: The Great Indoors

Playtest reports, reproducible bug reports, documentation improvements, and focused patches are always welcome.

Agoraphobia may have an intentionally ridiculous premise, but that need not extend to its engineering.

Before undertaking a significant gameplay change, upgrading Minecraft or Forge, or introducing a new runtime dependency, please open an issue so we can discuss the proposal and agree upon its scope.

## Reporting a bug

A good bug report should enable someone else to reproduce the problem without having to reconstruct the circumstances through guesswork.

When submitting a report, please include:

- The Agoraphobia, Minecraft, Forge, and Java versions, along with whether you were playing independently or on a dedicated server.
- The steps necessary to reproduce the issue, the expected behaviour, and the observed behaviour.
- For exposure-related issues, your dimension, game mode, time of day, and the blocks present above you.
- Relevant excerpts from `logs/latest.log` or the corresponding crash report.

Before sharing logs or crash reports, remove credentials, private server addresses, and any personal information.

## Submitting a patch

Changes should be purposeful, proportionate, and readily understood by those reviewing them.

1. Branch from `main` and keep the change focused. Follow the project's [Groovy coding style](doc/groovy-style.md) when introducing or modifying code.
2. Use JDK 25 and the repository's Gradle wrapper. Gameplay implementation belongs in Groovy. Preserve the Minecraft and Forge versions defined in `gradle.properties` unless the proposed change explicitly concerns a version upgrade.
3. Introduce or update Spock specifications when modifying gameplay rules or resolving reproducible defects. Where behaviour requires an actual Minecraft world or a connected player to verify, document the corresponding in-game checks.
4. Run `./gradlew clean build` before requesting review. Changes affecting packaging or runtime dependencies must also undergo the [clean Forge smoke test](doc/verification.md) using the unclassified JAR.
5. Open a pull request explaining the purpose of the change, referencing any associated issue, and identifying the tests performed. Be candid about anything you were unable to verify. Include reproduction steps or before-and-after evidence where they aid understanding.

### Architectural considerations

A few principles underpin the implementation and should be preserved:

- Exposure decisions remain authoritative on the server.
- Client-only APIs must not find their way into server tick handlers.
- Installation should remain a single-JAR affair.

For further implementation context, consult the [developer guide](doc/development.md).

## Review and release

Keep generated JARs, build directories, local worlds, and logs out of repository commits.

Submit only code and assets you have permission to contribute. Original contributions to MPL-covered source and resources are submitted under [MPL 2.0](LICENSE). Identify third-party material, its provenance, and its applicable licence, and discuss licensing uncertainties with the maintainer before proceeding.

Treat contributors and playtesters with respect. Constructive disagreement is welcome; criticism should concern the code, the reasoning, or the observed behaviour, rather than the individual.

The maintainer remains responsible for merging contributions, licensing decisions, release tags, and publishing.

Above all, remember that this is a project intended to be enjoyed, both by those who play it and those who contribute to it.

Outside may be inhospitable. The repository need not be.
