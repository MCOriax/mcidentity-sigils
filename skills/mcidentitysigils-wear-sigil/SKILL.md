---
name: mcidentitysigils-wear-sigil
description: Puts a sigil on a player or takes it off through MCIdentitySigils. Use it when your plugin rewards or removes sigils.
metadata:
  tags: agents/skill plugin/mcidentitysigils
  updated: "2026-12-29"
---

# Wear or Take Off a Sigil

## When to Use

- A quest, shop or command of yours changes a sigil.

## Prerequisites

- Java 25, and a plugin for SpigotMC, PaperMC or Folia that already has the server API.
- The server runs MCIdentitySigils 0.1.0 with MCLibs and MCIdentity 9.0.0 or newer.
- `plugin.yml` of your plugin: `softdepend: [MCIdentitySigils]`
- `build.gradle` of your plugin. `GITHUB_ACTOR` and `GITHUB_TOKEN` hold a GitHub account and a token that reads packages.

```groovy
repositories {
    maven {
        url = 'https://maven.pkg.github.com/MCOriax/mcidentity-sigils'
        credentials {
            username = System.getenv('GITHUB_ACTOR')
            password = System.getenv('GITHUB_TOKEN')
        }
    }
}

dependencies {
    compileOnly 'io.github.mcoriax:mcidentity-sigils-api:0.3.0'
    compileOnly 'io.github.mcoriax:mcidentity-sigils-common:0.3.0'
}
```

- Never shade these libraries into your jar.

## Steps

1. Take the provider:

```java
MCIdentitySigilsProvider sigils = Bukkit.getServicesManager().load(MCIdentitySigilsProvider.class);
```

It is `io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider`.

2. `sigils.setActiveSigil(playerUuid, "pride")` or `sigils.clearActiveSigil(playerUuid)`. Both give a
   `CompletableFuture<Void>` that fails when the storage does not answer. No permission is checked.
3. To show the new name at once, call `refreshDisplay(playerUuid)` of
   `io.github.mcoriax.mcidentity.common.MCIdentityProvider` (library `io.github.mcoriax:mcidentity-common:9.0.0`, from
   the services manager) when the future completes.

## Without MCIdentitySigils

`load` gives `null`. Create your class only when `isPluginEnabled("MCIdentitySigils")`.

## Verification

`/sigil check` shows the new value.
