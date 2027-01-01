---
name: mcidentitysigils-read-sigil
description: Reads the sigil a player wears in MCIdentitySigils. Use it when your plugin reacts to sigils.
metadata:
  tags: agents/skill plugin/mcidentitysigils
  updated: "2026-12-29"
---

# Read the Worn Sigil

## When to Use

- Your plugin gives a perk or shows text by sigil.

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
    compileOnly 'io.github.mcoriax:mcidentity-sigils-api:0.1.0'
    compileOnly 'io.github.mcoriax:mcidentity-sigils-common:0.1.0'
}
```

- Never shade these libraries into your jar.

## Steps

1. Take the provider:

```java
MCIdentitySigilsProvider sigils = Bukkit.getServicesManager().load(MCIdentitySigilsProvider.class);
```

It is `io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider`.

2. Online player, from RAM: `Optional<String> code = sigils.getActiveSigil(playerUuid);`
3. Any player, from storage: `sigils.loadActiveSigil(playerUuid).thenAccept(code -> ...);`
   The future completes on a storage thread; go back to the player's thread before you use the server API.
4. Name of a code: `sigils.getSigil(code).map(sigil -> sigil.displayName())`, with `io.github.mcoriax.mcidentitysigils.api.model.Sigil`.

## Without MCIdentitySigils

`load` gives `null`. Create your class only when `isPluginEnabled("MCIdentitySigils")`.

## Verification

Run `/sigil wear <code>` and check that `getActiveSigil` gives that code.
