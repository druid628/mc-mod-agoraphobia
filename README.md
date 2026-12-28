# Agoraphobia: The Great Indoors

**The great indoors awaits.**

Agoraphobia's original source is licensed under [MPL 2.0](LICENSE). The mod JAR includes its corresponding source and retains the [third-party licences and notices](THIRD-PARTY-NOTICES.md). See [SOURCE.md](SOURCE.md) for extraction instructions.

This is not an official Minecraft product. It is not approved by or associated with Mojang or Microsoft.

*Outside hurts.*

Agoraphobia takes a simple premise and turns it into an entirely different way of surviving: the open sky is your enemy.

Carve a home into a hillside, establish subterranean settlements, and connect them through networks of tunnels. A forest becomes a natural corridor, a covered walkway becomes essential infrastructure, and every excursion beneath the open sky becomes a calculated decision.

There is, after all, an entire world beneath your feet.

In Overworld Survival and Adventure modes, exposure to the open sky costs half a heart every three seconds by day, and every six seconds by night, assuming a server running at 20 TPS.

Visit the [Agoraphobia Wiki](https://github.com/druid628/mc-mod-agoraphobia/wiki) for installation help, shelter mechanics, and survival strategies.

## Installation and development

Built with Apache Groovy, Gradle, and Spock for Minecraft Forge.

### Installing the mod

| Requirement | Version |
|---|---|
| Minecraft Java Edition | 26.4.1 |
| Minecraft Forge | 68.0.2 |
| Agoraphobia | 0.1.0 |

Place `agoraphobia-0.1.0.jar` in the `mods` directory of your Forge profile.

For multiplayer, install the same JAR on the server and in each player's Forge profile. The Groovy runtime is bundled with the mod; no separate installation is necessary.

### Building from source

With JDK 25 installed, run:

```bash
./gradlew clean build
```

On Windows:

```bat
gradlew.bat clean build
```

The distributable JAR will be available at:

```text
build/libs/agoraphobia-0.1.0.jar
```

The project uses the following toolchain:

| Component | Version |
|---|---|
| JDK | 25 |
| Gradle | 9.9.4 |
| ForgeGradle | 7.0.42 |
| Apache Groovy | 5.0.8 |
| Spock | 2.4 for Groovy 5 |
| Forge Jar-in-Jar | 0.2.3 |

To run the exposure timing and policy specifications:

```bash
./gradlew test
```

If you're interested in contributing, consult the [contribution guidelines](CONTRIBUTING.md) for patches and bug reports, and the [Groovy coding style](doc/groovy-style.md) for the project's coding conventions.

## Gameplay mechanics

### What constitutes shelter?

Shelter need not be a building. Walls are entirely optional.

Stone roofs, glass, leaves, and slabs all provide shelter. A tree canopy is every bit as effective as a carefully constructed roof.

Technically, shelter detection examines the player's vertical block column, beginning one block above eye level. A non-replaceable block with a collision shape qualifies as shelter. The presence of a collision shape is sufficient, meaning that a partial block provides shelter across the entire column.

Air, free-standing fluids, replaceable blocks, and non-colliding decorations do not qualify.

The scan is bounded by loaded chunks and the world-surface heightmap.

### Exposure and damage

Daylight is considerably less forgiving than nightfall.

| Condition | Default damage |
|---|---|
| Daytime (ticks 0–11,999) | Half a heart every 3 seconds |
| Nighttime (ticks 12,000–23,999) | Half a heart every 6 seconds |
| Beneath shelter | None |

Weather has no bearing on exposure. Neither rain nor swimming offers protection, and ordinary armour will do you little good.

Seeking shelter or entering an exempt state resets the exposure timer. Crossing the boundary between day and night whilst exposed preserves elapsed exposure time and applies the interval appropriate to the current time of day.

Exposure damage bypasses ordinary armour and does not scale with difficulty. Vanilla resistance, invulnerability, and death handling remain intact.

## Configuration

The outdoors need not be equally inhospitable in every world.

World owners can configure daytime and nighttime damage amounts, along with their respective exposure intervals.

After starting a world, locate the configuration file within its directory:

```text
serverconfig/agoraphobia-server.toml
```

For singleplayer, this is beneath `saves/<world>/`. On a dedicated server, the default world directory is `world/`.

The default configuration is:

```toml
[exposure]
dayDamage = 1.0
dayIntervalTicks = 60
nightDamage = 1.0
nightIntervalTicks = 120
```

Damage is measured in health points, with two health points equating to one heart. Values from 0 to 100 are accepted. Setting damage to zero disables exposure damage for the corresponding period.

Exposure intervals are measured in game ticks and must be positive.

After modifying the configuration, close and reopen the world, or restart the dedicated server, to ensure the new settings take effect.

## Playtesting and verification

A premise this simple ought to behave predictably. The means by which Minecraft determines shelter, however, warrant a little scrutiny.

The [developer guide](doc/development.md), [release verification guide](doc/verification.md), and [tagged release instructions](doc/releases.md) provide further information.

### Exposure timing

- Load a test world using a fresh Forge profile.
- Set the time to noon using `/time set 6000`, and midnight using `/time set 18000`.
- Verify half-heart damage after every three and six seconds of continuous exposure, respectively.
- Disable natural regeneration to make damage easier to observe.

### Shelter detection

- Construct freestanding roofs of stone, leaves, glass, and slabs.
- Verify that each provides shelter without requiring walls.
- Verify that caves provide shelter.
- Confirm that exposure damage still occurs in open rain and whilst swimming beneath the open sky.

### Exposure state

- Seek shelter immediately before an anticipated damage event, then step back outside. Verify that the exposure timer starts afresh.
- Cross a day/night boundary whilst exposed. Verify that elapsed exposure ticks count towards the newly applicable interval.
- In multiplayer, stagger the times at which two players leave shelter. Verify that their exposure timers remain independent.
- Verify immunity in Creative and Spectator modes.
- Verify that logout, respawn, and dimension travel reset exposure state.
- Confirm that the Nether and End remain exempt.

### Damage and configuration

- Equip ordinary armour and verify that it does not reduce exposure damage.
- Allow exposure damage to kill a player and verify that the custom death message appears.
- Modify the damage amounts and exposure intervals, restart the world or server, and verify the new behaviour.
- Set a damage amount to zero and confirm that exposure damage is disabled for the corresponding period.

---

Enjoy the great indoors.
