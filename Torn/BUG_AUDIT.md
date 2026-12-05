# Torn code audit — 2026-12-03

## High-priority findings

1. **Runtime module adapters are not trustworthy yet (AutoSprint, FullBright, FastPlace).**
   `ModuleBehaviors` locates Minecraft classes, methods, and fields by string-based reflection. Fabric/Loom remaps Minecraft names for runtime, but ordinary reflection strings are not guaranteed to be remapped with the bytecode. As a result, lookups such as `net.minecraft.client.Minecraft`, `player`, `getDeltaMovement`, `options`, and `rightClickDelay` can fail even when the corresponding mapped API exists. The exceptions are swallowed, so the module can appear enabled while doing nothing. Replace these with compile-time mapped Minecraft API calls or verified accessors/mixins, then test in a real 1.21.11 client.

2. **Most catalog modules are placeholders, not implementations.**
   The catalog contains 120 modules and 334 settings, but only AutoSprint, FullBright, and FastPlace have adapter code. The other modules currently only register settings and can be toggled; they do not perform their described behavior. BotController is also a lifecycle shell and does not execute bot actions. Do not treat the module list as feature-complete.

3. **FullBright resets the user's gamma to 1.0 on disable.**
   This overwrites the user's previous brightness preference. It should capture the original gamma when enabling and restore that exact value when disabling. This remains unfixed pending replacement of the reflection adapter with a verified mapped implementation.

4. **ClickGUI cannot display the full module lists.**
   It places every module in a category into a fixed-height panel with no scrolling or pagination. Combat has 31 modules, so most entries are outside the visible panel and cannot be clicked. Add scrolling or pagination before considering the GUI usable with the full catalog.

5. **FastPlace settings do not match its behavior.**
   The adapter writes a single internal right-click delay field. It does not distinguish the `Blocks` and `Items` settings, and the field lookup is not verified for Minecraft 1.21.11. This should be implemented against the actual interaction-delay API/mixin and tested in-game.

6. **AutoSprint ignores its Omni Sprint setting.**
   The setting is exposed in the catalog but the adapter never reads it. Its movement/hunger checks also need in-game testing for water, riding, screen state, and other vanilla sprint restrictions.

## Fixed during this audit

- Corrected the BotController mode default: it previously selected `SMP Farming`, which was not among the declared choices; it now defaults to `SMP Farming/Gathering`.
- Module activation is now transactional: a failed enable hook no longer leaves the module marked enabled.
- ModuleManager now rejects duplicate module names and isolates tick failures so one faulty module does not prevent later modules from ticking. A module that throws is disabled and logged.
- Feature settings now reject duplicate/blank names, invalid numeric bounds/defaults, non-finite numeric values, and mode defaults that are not in the allowed choices.
- Config loading now applies saved settings before enabling a module, so enable hooks see restored values. Saved module key codes are clamped to the supported range.

## Verification

- Java 21 compilation passed for the pure-Java module layer.
- Runtime catalog construction passed: **120 modules, 334 settings**.
- Core tests passed for tick-failure isolation, failed-enable state handling, invalid mode rejection, and invalid numeric default rejection.
- A full Fabric/Minecraft build and in-game test are still unverified because this workspace has no Gradle wrapper or installed Gradle distribution.
