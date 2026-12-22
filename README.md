# Cat Accessories

A cosmetic NeoForge mod for Minecraft 1.21.1. No Curios, Trinkets, or other accessory-slot dependency is required.

## Current implementation

- Cat, fox, and bunny ear items plus several tail variants.
- A dedicated creative tab containing the accessory items.
- Separate persistent player data for ears and tail.
- Server-authoritative equip requests: the selected accessory must be in the player's inventory; equipping returns the previous accessory to the inventory.
- Multiplayer synchronization for equipped accessories, including when a player joins.
- Accessory selection screen, opened with **O** (changeable in Controls).
- Client-side player rendering and a gently animated tail.

## Build

Requires Java 21.

```bash
gradle build
```

The distributable jar is created in `build/libs`.

## Install

Install NeoForge for Minecraft 1.21.1, then place the built mod jar in the `mods` folder. For multiplayer, the mod must be installed on both client and server.

## Notes

This project is being developed against NeoForge 1.21.1. Automated compilation is checked with GitHub Actions; a successful compile is not a substitute for in-game testing on a client and a dedicated server.
