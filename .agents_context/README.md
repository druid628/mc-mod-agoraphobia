# Agent context

- **Original requirements.** [Implementation handoff](../doc/handoff/agoraphobia-codex-handoff.md). Use the tracked source and developer guide to check which proposed details shipped.
- **Gameplay and configuration.** `Agoraphobia.groovy` registers typed Forge event listeners and holds the server adapter. Keep timing logic in `src/main/groovy/io/github/druid628/agoraphobia/domain/` and its Spock tests in the matching test package.
- **Forge API changes.** Inspect sources for the pinned target. Forge's typed event buses and Minecraft's world clock differ from older examples. Keep client classes out of the server tick path.
- **Resources and runtime.** Update the damage type, armor tag, and translation together when changing the damage identifier. Build changes that affect Groovy or Jar-in-Jar need the packaged smoke test described in [verification](../doc/verification.md).
- **Reporting.** Distinguish a passing domain test, a clean dedicated startup, and a test with a connected player. Record new integration results with the exact artifact and target versions.
