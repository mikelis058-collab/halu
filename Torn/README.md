# Torn Client

Torn is a client-side Fabric mod project for Minecraft Java Edition 1.21.11. It uses original Torn branding and an original dark, low-clutter visual direction inspired by modern modular clients.

## Requirements

- Java 21
- Gradle 8.14 or newer (or a compatible wrapper)
- Minecraft 1.21.11
- Fabric Loader 0.18.1+
- Fabric API 0.141.6+1.21.11

## Build

From this directory, run:

```bash
./gradlew build
```

The distributable JAR will be written to `build/libs/` when the build succeeds.

## Controls

- Right Shift: open/close Torn ClickGUI

## Configuration

Torn stores configuration in `.minecraft/torn/configs/`. The default JSON profile contains module enabled states, keybinds, theme selection and typed setting values.

## Current implementation status

The project currently contains the Fabric client entrypoint, module registry and requested module catalogue, typed settings, JSON persistence, a first-pass ClickGUI, 16 Torn theme definitions, shared motion interpolation utilities and a BotController lifecycle shell.

**Important:** module registration and settings are not the same as implemented in-game behavior. A number of requested features still need their game hooks, rendering, packet/input integration and test coverage. See `DEVELOPMENT_STATUS.md` for the verified scope. No compiled JAR is included until Gradle build verification succeeds.

## Functional status
The current runtime adapter pass implements AutoSprint, FullBright, and FastPlace. Other catalog entries are presently registered with settings but need dedicated implementations and in-game verification. A successful pure-Java module-layer compile is not a substitute for a full Fabric build.
