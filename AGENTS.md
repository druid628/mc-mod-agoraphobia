# Agoraphobia: The Great Indoors

Write player-friendly pull request titles with the changelog in mind. Release Drafter can reuse titles verbatim, so lead with what players will notice, such as “Keep players safe beneath glass roofs”. For internal changes, name the practical effect in plain language without implying a gameplay change.

Agoraphobia is a Groovy Forge mod for Minecraft Java Edition 26.4.1. Use JDK 25 and the checked-in Gradle wrapper.

- Start with [the agent context](.agents_context/README.md) for source locations and verification rules.
- Follow [CONTRIBUTING.md](CONTRIBUTING.md) and the [Groovy coding style](doc/groovy-style.md) for contributions.
- Run `./gradlew test` for domain changes and `./gradlew clean build` for release verification.
- Verify packaging changes using the unclassified JAR on a clean Forge dedicated server.
- Preserve the pinned toolchain, server-authoritative exposure, and single-JAR installation unless the task changes those requirements.
- Publishing, remote repository creation, and permanent licensing require author approval.

Player setup lives in [README.md](README.md). Build and runtime details live in [the developer guide](doc/development.md).
