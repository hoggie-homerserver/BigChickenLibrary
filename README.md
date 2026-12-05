[![ko-fi](https://ko-fi.com/img/githubbutton_sm.svg)](https://ko-fi.com/G2Z820M9XT)

# BigChicken Library

A comprehensive Minecraft modding framework for **Fabric 1.21.1** (Java 21).

BigChicken Library provides a unified, discoverable API for creating Minecraft mods with professional-grade frameworks for combat, practice servers, Bedwars, RPGs, bots, GUI/HUD, storage, and more.

```
BigChicken.gui.open(screen);
BigChicken.combat.attack(target);
BigChicken.inventory.findSword();
BigChicken.world.placeBlock(pos);
BigChicken.rotation.lookAt(entity);
BigChicken.pathfinder.walkTo(pos);
BigChicken.pvp.cps().getCps();
BigChicken.bedwars.team().createTeam("red", "§c", pos);
BigChicken.rpg.npc().createNpc("villager", "Villager", pos);
```

## Features

- **Central API**: Everything accessible through `BigChicken.*`
- **PvP Framework**: Combat, rotation, targeting, reach, damage, CPS, prediction
- **Practice Framework**: Arenas, duels, queues, matches, spectating, timers, replays, stats
- **Bedwars Framework**: Teams, beds, generators, shops, upgrades, matches
- **RPG Framework**: NPCs, dialogue, quests, skill trees, achievements, stats, economy, classes, perks
- **Bot Framework**: Combat AI, target AI, navigation, pathfinding, behavior trees, decision trees
- **GUI/HUD Framework**: Screen management, HUD elements, themes, animations
- **World Framework**: Structure, region, chunk, biome, schematic utilities
- **Storage Framework**: JSON, SQLite, caching, data migration, backup
- **Developer Tools**: Debug, profiling, auto-registration, dependency injection
- **Utility Systems**: Scheduler, keybind, notification, render, inventory, command, math, color, file

## How It Works

BigChicken Library is a **standalone Fabric mod** (jar) that you install in your `mods/` folder. Your feature mods declare a dependency on it in their `fabric.mod.json`:

```json
"depends": {
    "bigchickenlibrary": "*"
}
```

Both the library jar and your feature mod jar go into the `mods/` folder at runtime.

### Building the Library

```bash
cd BigChickenLibrary
./gradlew build
```

The output jar is at `build/libs/bigchickenlibrary-1.0.0.jar`. Drop this into your `mods/` folder.

### Creating a mod that uses BigChicken Library

Place `bigchickenlibrary-1.0.0.jar` in your mod project's `libs/` directory, then in your `build.gradle`:

```gradle
repositories {
    flatDir { dirs "libs" }
    maven { url = "https://maven.fabricmc.net/" }
}

dependencies {
    minecraft "com.mojang:minecraft:1.21.1"
    mappings "net.fabricmc:yarn:1.21.1+build.1:v2"
    modImplementation "net.fabricmc:fabric-loader:0.16.9"
    modImplementation "net.fabricmc.fabric-api:fabric-api:0.102.0+1.21.1"
    modImplementation files("libs/bigchickenlibrary-1.0.0.jar")
}
```

Your `fabric.mod.json` should declare:

```json
"depends": {
    "fabricloader": ">=0.16.9",
    "fabric-api": "*",
    "bigchickenlibrary": "*",
    "minecraft": ">=1.21.1"
}
```

### Basic usage

```java
import net.bigchickenlibrary.api.BigChicken;

public class MyMod implements ModInitializer {
    @Override
    public void onInitialize() {
        BigChicken.notifications.info("Mod enabled");
        BigChicken.config.set("my.setting", true);
        BigChicken.config.save();
    }
}
```

## API Overview

| API | Description |
|-----|-------------|
| `BigChicken.gui` | Screen management |
| `BigChicken.combat` | Entity attacking |
| `BigChicken.inventory` | Item and slot management |
| `BigChicken.player` | Player state and movement |
| `BigChicken.world` | Block and world interaction |
| `BigChicken.render` | 2D/3D rendering utilities |
| `BigChicken.notifications` | In-game messages and alerts |
| `BigChicken.rotation` | Look direction and aiming |
| `BigChicken.pathfinder` | Navigation and movement |
| `BigChicken.bridge` | Block bridging utilities |
| `BigChicken.pvp` | Complete PvP framework |
| `BigChicken.hud` | HUD element management |
| `BigChicken.practice` | Practice server framework |
| `BigChicken.bedwars` | Bedwars game framework |
| `BigChicken.rpg` | RPG game framework |
| `BigChicken.bot` | Bot/AI framework |
| `BigChicken.storage` | Data persistence |
| `BigChicken.developer` | Development tools |
| `BigChicken.scheduler` | Task scheduling |
| `BigChicken.config` | Configuration management |
| `BigChicken.events` | Event bus |

## Commands

- `/hlib reload` - Reload configuration
- `/hlib debug` - Toggle debug mode
- `/hlib profile` - Show profiling information
- `/hlib dump` - Dump framework state
- `/hlib version` - Show version
- `/hlib stats` - Show runtime statistics

## Building

```bash
# Build the library jar
./gradlew build
# Jar is at: build/libs/bigchickenlibrary-1.0.0.jar

# Install to local Maven (optional, for Maven-based workflows)
./gradlew publishToMavenLocal
```

For the example mods, first build the library, then copy `build/libs/bigchickenlibrary-1.0.0.jar` into each example's `libs/` directory before building the example.

## License

MIT
