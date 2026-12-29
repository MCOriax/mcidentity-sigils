---
name: 0001-sigils-are-an-add-on
description: Why sigils live outside the MCIdentity core.
tags:
  - agents/decision
updated: 2026-12-29
---

# 0001: Sigils are an add-on

The owner wants the core to hold only identity, so a server installs sigils only when it wants them. The add-on owns one
table keyed by player UUID and shows the sigil through the display hook of the core. The central server has no sigil
routes, so there is no `central` backend.
