# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [2.3.0] - 2026-10-19

### Fixed

- Fixed Mischief Arrows turning into normal arrows when fired from a dispenser.
- Fixed Mischief Arrows getting stuck inside blocks when hitting the bottom, north or west face.
- Fixed Mischief Arrows sometimes disappearing without spawning spores.
- Fixed Creepies attacking Creepers.
- Fixed Creepies attacking their owner.
- Fixed Creepies spawned by players despawning.
- Fixed Creepies from players and ownerless spores not using their Friendly and Enraged variants.
- Fixed Creepie explosions not damaging Armor Stands, Boats, Minecarts and other non-living entities.
- Fixed config screen resetting default Creepie Explosion Radius to 2 instead of 1.

## [2.2.4] - 2026-07-13

### Changed

- Backend changes to prepare for Adapted Mobs integration.
- Creepies spawned from spores now just target the nearest entity.
- Slightly nerfed Creepie explosions.
- Reworked charged Creeper explosions.

## [2.2.3] - 2026-07-08

### Fixed

- Removed unused datagen entrypoint.

## [2.2.2] - 2026-06-19

### Fixed

- Fixed log warning when No Man's Land isn't installed.

## [2.2.1] - 2026-06-17

### Fixed

- Fixed loot table paths.
- Fixed Creepies being immune to all explosion damage.

## [2.2.0] - 2026-06-09

### Changed

- Slightly buffed the default Creepie explosion radius.
- Increased Creepie health from 3 to 6.
- Buffed the default number of spawned Creepies at night.
- Creepies now explode twice as quickly.
- Creepies are now immune to their own explosions.

## [2.1.1] - 2026-06-06

### Fixed

- Fixed Spore Bomb model.

## [2.1.0] - 2026-06-06

### Added

- Added more config options to tweak Creepie spawns and Creeper explosions.

### Fixed

- Fixed hard dependency on No Man's Land.

## [2.0.0] - 2026-06-06

- Initial 1.21.1 port.