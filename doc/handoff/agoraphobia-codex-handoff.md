# Agoraphobia — Codex implementation handoff

**Date:** 2026-12-27  
**Target release:** 0.1.0  
**Status:** Ready for implementation; toolchain integration still needs validation.

> The great indoors awaits.

An intentionally absurd Minecraft survival mod. Being outside causes attrition damage. Being under a roof is safe. Daylight is worse than nighttime.

## 1. Mission for Codex

Build a small, maintainable, distributable Minecraft Forge mod in **Groovy**, using Gradle with the Groovy DSL and Spock for automated tests. The author's children are the initial playtesters. They use Minecraft Java Edition 26.4.1 and Forge.

Start by inspecting the actual workspace, repository, and any applicable AGENTS.md. If no existing project exists, scaffold from the official Forge MDK for the exact target below. Do not overwrite unrelated work, create a remote repository, publish the mod, or select a permanent license without author approval.

The deliverable is working source code, documented build and installation instructions, automated tests, and a distributable mod JAR if the environment allows a successful build. A source-only deliverable must be explicitly identified as such.

## 2. Requirements and decisions

### Author-confirmed

- Mod name: **Agoraphobia**.
- Minecraft Java Edition **26.4.1**, using **Forge**, not Fabric or NeoForge.
- Players under cover are safe. A roof is sufficient; walls are not required.
- Tree canopies count as shelter.
- Outdoors, players take periodic attrition damage.
- Outdoor damage during daytime is greater than outdoor damage at night.
- Implementation language preference: **Groovy**, not Java as the default.
- Gradle is the preferred build system.

### Proposed v0.1.0 defaults (reasonable implementation assumptions, not individually ratified)

Proceed with these defaults unless the author provides a different decision. Keep changing them inexpensive.

| Decision | Default |
|---|---|
| Day damage | 1 health point (half a heart) every 60 ticks (3 seconds at 20 TPS) |
| Night damage | 1 health point (half a heart) every 120 ticks (6 seconds at 20 TPS) |
| Glass roofs | Safe |
| Underground | Safe whenever covered |
| Creative/spectator | Immune |
| Survival/adventure | Subject to exposure |
| Armour | Exposure bypasses ordinary armour; use a custom damage source |
| Damage below zero health | Lethal according to vanilla damage handling |
| Dimension scope | Overworld only initially; explicitly exclude Nether, End and custom dimensions unless enabled by a later feature |
| Weather | Does not change the exposure rule; time of day is not weather-dependent |
| Water | Does not itself make a roof, including when the player is swimming |
| First damage | After one complete continuous exposure interval |
| Seeking cover | Immediately stops exposure and resets the timer |
| Getting exposed again | Starts a fresh interval |
| Day/night transition | Keep elapsed exposure ticks and compare against the current day's or night's configured interval |
| Multiplayer | Authoritative server handles all damage and timing |
| Default config | Forge server-side TOML; damage and intervals separately configurable |

The dimension, weather, water, timer, and armour details were left unspecified by the author. They are here as documented design proposals so implementation can move forward, not as historic user decisions.

### Deliberately out of scope

No new blocks, items, mobs, recipes, equipment, effects, GUI, complex enclosed-room detection, permission system, telemetry, or custom client rendering. No unnecessary architectural ceremony. It is a joke mod, albeit a well-engineered one.

## 3. Verified target toolchain

| Component | Version / note |
|---|---|
| Minecraft Java | 26.4.1 (released 2026-12-17) |
| Forge | 68.0.2 (released 2026-12-23; exact development target, children's installed Forge patch not individually checked) |
| Forge Maven coordinate | `net.minecraftforge:forge:26.4.1-68.0.2` |
| Java toolchain | JDK 25, required by official MDK target |
| Gradle wrapper | 9.7.1 (from exact MDK) |
| ForgeGradle | Plugin `net.minecraftforge.gradle`; MDK declares range `[7.0.17,8)`. Resolve a compatible release and pin exact version; no dynamic ranges in final project. |
| Groovy | Proposed pinned candidate `org.apache.groovy:groovy:5.0.8`, available in Maven Central; confirm compatibility with Gradle 9.7.1 and JDK 25 |
| Spock | Proposed `org.spockframework:spock-core:2.4-groovy-5.0`; use JUnit Platform |
| Forge Jar-in-Jar | Official current example uses `net.minecraftforge.jarjar` 0.2.3; verify compatibility and package Groovy runtime |
| Mod ID | `agoraphobia` |
| Artifact | `agoraphobia-0.1.0.jar` |
| Package | Provisional `io.github.druid628.agoraphobia` if repository ownership/namespace is appropriate; otherwise confirm/adjust |

**Important:** Gradle's built-in Groovy DSL is not the mod's runtime Groovy dependency. Explicitly configure the Groovy plugin and compile/runtime library. Prefer `@CompileStatic` on gameplay implementations. Ensure the compiled mod's runtime dependencies are visible to Forge's module/classloader setup. Do not assume a successful dev launch proves the redistributable JAR works.

Prefer plain Groovy plus Forge's standard Java mod loader (`javafml`) and supported Jar-in-Jar packaging, so the kids need not install a separate language-loader mod. Test this assumption early. If it fails, investigate a compatible Groovy language provider only as a fallback. A tiny Java bootstrap may be acceptable as a technical fallback if explained and Groovy remains the gameplay implementation; do not silently convert the whole mod to Java.

### Sources verified during planning

- Minecraft release: https://www.minecraft.net/en-us/article/minecraft-java-edition-26-4-1
- Forge downloads: https://files.minecraftforge.net/net/minecraftforge/forge/
- Exact MDK: https://maven.minecraftforge.net/net/minecraftforge/forge/26.4.1-68.0.2/forge-26.4.1-68.0.2-mdk.zip
- MDK SHA-1 as published and verified after download: `0e2f50db7cfcf80e0d892e65be97fded6d45c316`
- Exact Forge sources: https://maven.minecraftforge.net/net/minecraftforge/forge/26.4.1-68.0.2/forge-26.4.1-68.0.2-sources.jar
- Official Jar-in-Jar example: https://github.com/MinecraftForge/MDKExamples/blob/master/jarjar-only/fg7/build.gradle
- Groovy JDK support: https://groovy-lang.org/releasenotes/groovy-5.0.html
- Spock 2.4: https://spockframework.org/spock/docs/2.4/release_notes.html

The official MDK and Forge source JAR were downloaded and inspected during planning. The MDK uses Java 25, Gradle 9.7.1, and ForgeGradle 7. A local wrapper launch failed while attempting to download Gradle (network unreachable); the environment only had JDK 21 installed. No mod code was written, compiled, or tested. Do not treat that environmental failure as a Groovy compatibility failure. Codex should establish network/toolchain access independently.

## 4. Design

### Definition of shelter

A player is sheltered when a qualifying roof block exists vertically above their head in the same horizontal column. A qualifying block need not be opaque: leaves, glass, normal solid blocks, and roof slabs count. Open air and fluids do not qualify. Plants, torches, snow layers, and other non-roof decorations should not automatically qualify; use a documented, predictable predicate.

Do not implement shelter solely as a sky-light value or a generic sky-visibility method without verifying glass and leaves. Some heightmap/visibility variants treat translucent blocks differently and some include fluids. A heightmap can be a fast path, but must preserve the intended semantics. A vertical block-column check bounded by world build height is a correctness-first alternative; avoid repeatedly traversing the entire column for each player every tick if feasible.

Use the player's head/eye position as the start of the vertical check, above the player rather than their feet. Validate slab, glass, and leaf cases in-game; define how partial blocks count. No lateral enclosure test is necessary. A one-block-wide canopy and a freestanding awning are both valid shelter.

Suggested implementation: evaluate shelter on server ticks (or a bounded interval if justified by measurement), keep checks limited to loaded player chunks, and ensure damage cannot occur on a tick when the player has regained shelter. Do not load new chunks solely to check for a roof.

### Exposure timing

- Exempt dead, non-playing, creative, spectator, and out-of-scope dimension players.
- Maintain per-player **continuous exposed ticks**, not a global day-time modulo or shared timer.
- At tick end, determine shelter and reset state when safe or exempt.
- Otherwise increment that player's exposure counter and compare with the configured interval for current day/night.
- Apply configured damage at threshold, then reset that player's counter.
- Reset/remove state on appropriate logout, death/respawn, dimension changes, and server/world shutdown. Do not keep stale static references between integrated-server worlds.
- Interpret ticks as simulation time; real elapsed seconds can differ under server lag.
- Define day/night deterministically using the server world's time, independent of storms. A proposed boundary is day ticks 0–11999, night 12000–23999; document chosen boundaries and test them.
- Honour zero damage as disabling damage for that period. Prevent invalid/zero intervals via configuration bounds.

### Server integration

Inspect the exact 68.0.2 source and mappings, not a 1.20.x or early 1.21 tutorial. In the downloaded source, Forge's tick events are nested records implementing sealed interfaces. In particular:

- `net.minecraftforge.event.TickEvent.PlayerTickEvent.Post` has `player()`, `side()`, and a static `BUS`.
- `net.minecraftforge.event.TickEvent.ServerTickEvent.Post` has `server()` and a static `BUS`.
- Official MDK constructor injects `FMLJavaModLoadingContext`; use its config-registration APIs.
- Prefer a typed listener on the current event bus, with explicit server-player checks. Do not blindly use obsolete `MinecraftForge.EVENT_BUS`, old phase enums or old mapped methods.
- Keep client-only classes out of server paths.
- Validate precise Forge config APIs and Minecraft damage/registry methods against actual dependencies before coding.

### Damage source

Register a data-driven custom damage type for exposure through the current version's supported resource format. Use vanilla damage processing and a dedicated localisation key. Proposed death message:

> %1$s forgot that outside is overrated.

Register the applicable armour-bypass tag if the default remains enabled; do not bypass creative/spectator immunity or vanilla invulnerability handling by manually editing health. Preserve other vanilla damage protections unless intentionally changed. Decide and document whether total damage is affected by resistance or difficulty; the proposed default is no custom modification beyond bypassing armour.

### Configuration

Suggested server config keys:

```toml
[exposure]
dayDamage = 1.0
dayIntervalTicks = 60
nightDamage = 1.0
nightIntervalTicks = 120
```

Document values as health points, not hearts; two health points = one heart. Use sensible nonnegative damage bounds and positive interval bounds. Forge should generate the config and the README must identify its actual location and restart/reload behaviour.

## 5. Suggested code organisation

```text
agoraphobia/
  build.gradle
  settings.gradle
  gradle.properties
  gradlew
  gradlew.bat
  gradle/wrapper/
  src/main/groovy/.../agoraphobia/
    Agoraphobia.groovy        # Forge entry point and listener registration
    config/ExposureConfig.groovy
    domain/ExposurePolicy.groovy
    domain/ExposureTracker.groovy
    minecraft/ShelterDetector.groovy
    minecraft/ExposureHandler.groovy
    minecraft/ExposureDamage.groovy
  src/main/resources/
    META-INF/mods.toml
    pack.mcmeta
    assets/agoraphobia/lang/en_us.json
    data/agoraphobia/damage_type/exposure.json
    data/minecraft/tags/damage_type/...  # verify exact path/schema
  src/test/groovy/.../agoraphobia/
    ExposurePolicySpec.groovy
    ExposureTrackerSpec.groovy
  README.md
  .gitignore
```

Names and package boundaries are suggestions, not requirements. Keep pure timing/damage policy separate from the Forge adapter so Spock tests do not require a Minecraft world. Use straightforward constructor injection where it helps tests; no DI framework. The MDK's resource pack format must be retained/validated; its example uses min/max format 129.

## 6. Minimum acceptance tests

| Case | Expected |
|---|---|
| Exposed at noon | 1 health point at tick 60; repeats every 60 exposed ticks |
| Exposed at midnight | 1 health point at tick 120; repeats every 120 exposed ticks |
| Complete solid roof, no walls | No damage |
| Tree canopy | No damage |
| Glass canopy | No damage |
| Slab roof and underground cave | No damage |
| Open-sky rain, swimming in open water | Damage according to time |
| Enter cover one tick before threshold | No exposure damage; timer cleared |
| Leave cover | Full fresh interval before next damage |
| Day/night transition | Current interval is used, without duplicate damage |
| Player A and B have different exposure histories | Independent timers |
| Creative/spectator | No damage; no stale timer |
| Death/respawn, log out/in, dimension travel, server restart | Clean exposure state |
| Nether or End | No exposure damage with proposed default scope |
| Armour equipped | Exposure not reduced by ordinary armour if bypass proposal used |
| Config interval and damage changed | New valid settings take effect as documented |
| Zero damage | No exposure damage for the configured period |
| Exposure kills a player | Custom death message, normal vanilla death behaviour |
| Integrated and dedicated server | No client-only linkage errors; gameplay damage only applied once |
| Clean Forge install with distributable JAR | Loads with no separately installed Groovy mod or runtime if plain Groovy packaging succeeds |

Use table-driven Spock specifications for the pure policy/tracker. For Minecraft-specific geometry, registration, damage, and packaging, add GameTests if practical or document a reproducible manual integration test matrix; never claim manual tests passed unless actually run.

## 7. Implementation sequence / definition of done

1. Establish exact Forge MDK, wrapper, JDK 25, plugin/dependency versions and network access. Pin resolved versions and retain wrapper scripts.
2. Prove an empty Groovy Forge mod loads before developing gameplay. Verify the distributable JAR in a clean Forge instance; solve Groovy runtime/Jar-in-Jar integration at this stage.
3. Implement pure exposure policy and timer with Spock tests.
4. Implement server tick adapter, shelter detector, Forge config, custom damage type and localisation.
5. Compile and test integrated and dedicated server behaviour, including glass and tree canopies. Use the actual dependencies, not guessed APIs.
6. Run `./gradlew clean build` and the correct Jar-in-Jar packaging task if not included in build. Verify the final JAR contains correct metadata/resources and the Groovy runtime is discoverable. Report the exact artifact path and tested commands.
7. Write README: supported pinned versions, JDK requirements, build/test commands, mod installation in the Forge profile's mods directory, multiplayer setup, configuration, assumptions, and limitations.
8. If appropriate to the existing repository, add simple CI for Java 25 wrapper validation and builds/tests; no release publishing without author request.

A successful v0.1.0 means the children can put one distributable mod JAR into a matching Forge installation and play the central mechanic after the runtime packaging is verified. Do not call a source archive an installable mod. If blocked by downloads/toolchain or runtime integration, deliver the work so far with exact failures, verification status, and next steps.

## 8. Tone and branding

Working tagline: **The great indoors awaits.**

The project is intentionally silly. Keep the experience simple and the internals reliable. The author's enthusiasm for Groovy and Gradle is part of the fun.

Suggested README description: An enterprise-grade solution to the problem of being outside.

Touching grass is now a production incident.
