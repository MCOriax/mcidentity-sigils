---
name: repository-map
description: Where each part of mcidentity-sigils lives.
tags:
  - agents/domain
updated: 2026-12-29
---

# Repository Map

| Concern | Place |
|---|---|
| API | `common/.../MCIdentitySigilsProvider` |
| Registry and worn cache | `common/.../SigilRegistry`, `WornSigils` |
| Storage | `common/.../db/`, chosen by `SigilDatabases` |
| Start and stop | `bukkit/.../MCIdentitySigilsLifecycle` |
| Command | `bukkit/.../commands/` |
| Name prefix | `bukkit/.../SigilDisplay` |
| Join and quit | `bukkit/.../listeners/SigilSessionListener` |

Tests: `MCIdentitySigilsProviderTest` (storage round trip on SQLite), `CommandVisibilityTest` (`plugin.yml`).
