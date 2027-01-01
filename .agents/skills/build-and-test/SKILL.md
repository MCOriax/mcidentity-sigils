---
name: build-and-test
description: Build and test mcidentity-sigils. Use before every commit that changes code or resources.
metadata:
  tags: agents/skill area/build
  updated: "2026-12-29"
---

# Build and Test

1. Set `GITHUB_ACTOR` and `GITHUB_TOKEN` (read:packages).
2. Run `./gradlew build`. The server jar comes from `./gradlew :bukkit:shadowJar`.
3. It passes when the command ends with `BUILD SUCCESSFUL`.
