# Agoraphobia

**The great indoors awaits.**

Agoraphobia turns a familiar survival instinct into a way of life. When open sky hurts, the world pushes you underground. Carve a home into a hillside, connect your bases by tunnel, and make every trip to the surface count. A roof will keep you safe, but the deeper you dig, the more the world feels like yours.

In Overworld survival and adventure, open sky deals half a heart every 3 seconds by day and every 6 seconds by night at 20 TPS.

## Install and build

Built with Apache Groovy, Gradle, and Spock for Minecraft Forge.

Use Minecraft Java Edition 26.4.1 with Forge 68.0.2. Put `agoraphobia-0.1.0.jar` in the Forge profile's `mods` folder. For multiplayer, put the same JAR in the server's `mods` folder and in each player's Forge profile. Groovy is bundled.

With JDK 25, run `./gradlew clean build` (Windows: `gradlew.bat clean build`). Use `build/libs/agoraphobia-0.1.0.jar` for installation. The build uses Gradle 9.7.1, ForgeGradle 7.0.29, Groovy 5.0.8, Spock 2.4 for Groovy 5, and Forge Jar-in-Jar 0.2.3. Run `./gradlew test` for the timing and policy specs.

## Rules and configuration

The roof check looks in the player's column from one block above eye level. A non-replaceable block with a collision shape counts, including glass, leaves, and slabs. Collision shape is checked for presence, so a partial block covers the whole column. Air, free-standing fluids, and replaceable or non-colliding decorations do not count. Loaded chunks and the world-surface heightmap bound the scan.

Day is clock ticks 0–11999 and night is 12000–23999. Weather has no effect. Cover and exemptions reset exposure. Clock transitions preserve elapsed exposure and apply the current interval. Damage bypasses ordinary armor and does not scale with difficulty. Vanilla resistance, invulnerability, and death handling still apply.

After starting a world, edit `serverconfig/agoraphobia-server.toml` under the world directory (`saves/<world>/` for singleplayer, `world/` by default on a dedicated server). Stop and reopen the world or restart the server to apply edits reliably.

```toml
[exposure]
dayDamage = 1.0
dayIntervalTicks = 60
nightDamage = 1.0
nightIntervalTicks = 120
```

Damage is measured in health points (two per heart), accepts 0–100, and can be set to zero to disable that period. Intervals must be positive.

## Playtest checklist

See the [developer guide](doc/development.md), [release verification](doc/verification.md), and [tagged release instructions](doc/releases.md).

- In a fresh Forge profile, load a test world. Set noon and midnight using `/time set 6000` and `/time set 18000`. Check half-heart damage every 3 and 6 seconds of continuous exposure. Disable natural regeneration for easier observation.
- Build wall-free roofs of stone, leaves, glass, and slabs. Check safety beneath each and in a cave. Check that open rain and open water still allow damage.
- Step under cover just before a hit and back out. Check that the timer starts fresh. Cross a day/night boundary while exposed and check that the elapsed ticks count toward the new interval.
- With two players, stagger when they leave cover. Check independent timers, creative and spectator immunity, and a fresh timer after logout, respawn, or dimension travel. Check immunity in the Nether and End.
- Try ordinary armor and check that it does not reduce damage. Let exposure kill a player and check the custom death message. Change the damage and intervals, restart, and check the new settings, including zero damage.
