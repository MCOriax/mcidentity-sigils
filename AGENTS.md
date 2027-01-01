# Agent Entry File

> [!info] Audience
> This file and everything under `.agents/` are written for AI agents working in this repository. Human-facing documentation lives in `README.md` and `wiki/`.

`mcidentity-sigils` builds MCIdentitySigils, an add-on to MCIdentity for SpigotMC, PaperMC and Folia, one universal jar. A player wears at most one sigil (a code and a display name), shown before their name.

## Tech Stack

- Java 25, Gradle with the committed wrapper, `io.github.mcengine.build-logic` (`build.gradle`)
- Storage: SQLite (default), MySQL, PostgreSQL, MongoDB; no central server
- Version in `project-version` of `gradle.properties`, group `io.github.mcoriax`

## Repository Map

| Path | Purpose |
|------|---------|
| `api/` | `Sigil`, `IMCIdentitySigilsDB`. Published. |
| `common/` | `MCIdentitySigilsProvider` (the one API file), storage backends. Published. |
| `tools/` | MCAgents AI tools. |
| `bukkit/` | The plugin and the server jar. Holds `plugin.yml` and the setting defaults (`DefaultSettings`). |
| `skills/` | Published skills for developers of other plugins. |
| `wiki/` | Human documentation. |

## Key Boundaries

- `MCIdentitySigilsProvider` is the whole API and only delegates.
- `api`, `common` and `tools` never import a server type. No database call blocks a game thread.
- Touch only the table `identity_equipped_sigils`.
- Every command has a permission, and help and tab completion show only what the reader may use.
- Every change is written to the log of MCLibs (`SigilLogEntries`).
- Never change `project-version` without the owner's approval.

## External Integrations

- MCIdentity 9.0.0 or newer and MCLibs, hard dependencies, never shaded. The sigil reaches the name through `MCIdentityProvider#registerDisplay`.

## Documentation

- [Repository Map](.agents/architecture/repository-map.md)
- [Decisions Index](.agents/decisions/decisions-index.md)

## Skills

- [Build and Test](.agents/skills/build-and-test/SKILL.md)
- [Maintain Agent Docs](.agents/skills/maintain-agent-docs/SKILL.md)

## State and History

- [Project Status](.agents/state/project-status.md)
- [Open Work](.agents/state/open-work.md)
- [Known Issues](.agents/state/known-issues.md)
- [History Index](.agents/history/history-index.md)

## Working Rules

- Before starting a task, read Project Status and Open Work.
- After changing the repository, update the affected `.agents/` files and add a history entry, as described in [Maintain Agent Docs](.agents/skills/maintain-agent-docs/SKILL.md).
