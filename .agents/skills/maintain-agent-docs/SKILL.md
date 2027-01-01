---
name: maintain-agent-docs
description: Keep AGENTS.md and .agents/ of mcidentity-sigils current. Use at the start and end of any task that changes this repository.
metadata:
  tags: agents/skill area/agent-docs
  updated: "2026-12-29"
---

# Maintain Agent Docs

1. Read `AGENTS.md`, `project-status.md` and `open-work.md` first.
2. Update the documents a change makes wrong, in the same commit. `wiki/` and `skills/` follow the public behavior.
3. Add `.agents/history/{YYYY}/{MM}/{YYYY-MM-DD}-{slug}.md`, list it in `history-index.md`, and update `project-status.md`.
4. File names are kebab-case, every file has `name` and `description` frontmatter.
