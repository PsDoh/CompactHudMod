# CompactPvP HUD — NeoForge 26.3

A lightweight **client-side visual HUD mod** for Minecraft Java 26.3.

## What the first version does

- Displays a centered, horizontal **three-slot hotbar**.
- The selected hotbar slot stays in the middle; the previous and next inventory slots appear beside it.
- Keeps normal number-key and mouse-wheel selection behavior.
- Replaces the normal armor, health, and hunger rows with three compact indicators each.
- Uses Minecraft's built-in GUI atlas sprites for the hotbar, armor, hearts, and hunger. The mod does not bundle copied vanilla textures.
- Leaves actual health, hunger, armor values, inventory, XP, crosshair, chat, and gameplay unchanged.

This is an initial minimal build. It has no configuration screen or extra dependencies.

## Requirements

- Minecraft Java **26.3**
- NeoForge **26.3.0.119** (or another compatible 26.3 release)
- Java **25** for building

## Easiest build: GitHub Actions

1. Download and extract this ZIP.
2. Create a new empty GitHub repository.
3. Upload the **contents inside** the `CompactPvPHUD` folder. Make sure `.github/workflows/build.yml` is included.
4. Open the repository's **Actions** tab.
5. Select **Build CompactPvP HUD**, then click **Run workflow** (or push the files to `main`).
6. When the run finishes, open it and download the artifact named `CompactPvPHUD-1.0.0`.
7. Extract the artifact. It contains `compactpvphud-1.0.0.jar`.

## Install

1. Close Minecraft.
2. Put `compactpvphud-1.0.0.jar` into the `mods` folder of your NeoForge 26.3 game instance.
3. Start the NeoForge 26.3 profile.

## Notes

- This project is set up to compile in GitHub Actions with Java 25 and Gradle 9.2.1.
- The current environment cannot run the Java 25 build, so the first authoritative compile check is the GitHub Actions run. If it fails, send the first red error block from the log; do not change random files.
