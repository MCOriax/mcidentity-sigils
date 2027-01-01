# Overview

A sigil is a code and a display name. A player wears at most one, keyed by the player's UUID, and keeps it across
restarts. MCIdentitySigils hands the name to MCIdentity, which shows it before the player's name.

Sigils come from two places: the setting `sigils`, and other plugins through `MCIdentitySigilsProvider`. A sigil that
is worn but no longer registered is kept in storage and not shown.

## Modules

| Module | Content |
|---|---|
| `api` | `Sigil` and the storage contract. No server type. |
| `common` | `MCIdentitySigilsProvider` and the storage backends. No server type. |
| `tools` | The read-only AI tools. |
| `bukkit` | The plugin: command, listener, display, and the server jar. |
