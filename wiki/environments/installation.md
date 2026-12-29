# Installation

## Requirements

- SpigotMC, PaperMC or Folia, Java 25.
- MCLibs 0.14.0 or newer.
- MCIdentity 9.0.0 or newer.
- Optional: MCAgents and MCAgentsChat for `/sigil ask` and `/sigil chat`.

## Install

Put the jar into `plugins/` and restart.

## Settings

The settings live in the database of MCLibs and are changed with `/mclibs settings`. A change counts after a restart.

| Setting | Meaning |
|---|---|
| `sigils` | The sigils: each a block with its code as the key and `display_name` inside. A code holds up to 64 letters, digits, `_` and `-`. |
| `database.type` | `sqlite` (default), `mysql`, `postgresql` or `mongodb`. |
| `database.*` | The connection of the chosen backend. |
| `agents.*` | The models and token of the AI work; `global` by default. |

## Build from source

```bash
GITHUB_ACTOR=<user> GITHUB_TOKEN=<token with read:packages> ./gradlew :bukkit:shadowJar
```
