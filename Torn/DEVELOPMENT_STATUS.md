# Torn Client — development status

## Stage 1 foundation (in progress)

- Minecraft target: Java Edition 1.21.11
- Java target: 21
- Fabric Loader: 0.18.1
- Fabric Loom: 1.14-SNAPSHOT
- Fabric API: 0.141.6+1.21.11
- Mod id/name: `torn` / `Torn`
- Right Shift opens the native Torn ClickGUI.
- Module catalogue now includes the modules named in the complete user specification, with typed defaults for their requested controls.
- Typed settings support: boolean, number, mode, ARGB color, string list, and keybind.
- JSON config saves module enabled state, keybinds, theme and setting values under `.minecraft/torn/configs/`.
- Shared SmoothMotion interpolation/timing utility added.
- Sixteen original Torn theme presets added.
- BotController lifecycle/mode shell added; no autonomous gameplay adapter is attached yet.

## Not yet complete

This is not yet a production-ready client. Many modules are currently registered with settings but do not yet have game-action implementations. The GUI is a first-pass native screen and does not yet include the complete search/settings/theme/keybind editor, 3D preview, animations or draggable HUD editor. Schematic parsing/placement, shader rendering, ESP renderers, server-specific profile switching, bot adapters and the requested movement/combat integrations remain to be implemented and tested.

## Build verification

Java 21 is present in the build environment. A system Gradle installation and Gradle wrapper are not present, and no cached Gradle distribution was found. Consequently `./gradlew build` has not been run and no compiled JAR is claimed. Build verification requires a Gradle 8.14+ distribution with network access to Fabric Maven and Maven Central.

## Functional implementation pass (2026-12-03)
- Added a safe runtime behavior adapter layer to the module framework.
- Implemented working client-side tick behavior for AutoSprint (movement + optional hunger guard), FullBright (gamma setting with graceful fallback), and FastPlace (best-effort right-click delay adjustment with version-tolerant reflection).
- Added value lookup for live module settings and lifecycle/tick callbacks.
- Compiled the pure-Java module layer with Java 21 successfully.
- Remaining catalog entries are registered/configurable definitions pending their own reviewed gameplay/render adapters; they are not claimed as fully functional.
- Full Fabric/Gradle build remains unverified because Gradle is not installed in the environment.
