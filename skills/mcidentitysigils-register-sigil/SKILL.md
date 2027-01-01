---
name: mcidentitysigils-register-sigil
description: Adds a sigil to MCIdentitySigils from another plugin. Use it when your plugin brings its own sigils.
metadata:
  tags: agents/skill plugin/mcidentitysigils
  updated: "2026-12-29"
---

# Register a Sigil

## When to Use

- Your plugin ships sigils without settings of the server.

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
    compileOnly 'io.github.mcoriax:mcidentity-sigils-api:0.2.0'
    compileOnly 'io.github.mcoriax:mcidentity-sigils-common:0.2.0'
}
```

- Never shade these libraries into your jar.

## Steps

1. Take the provider:

```java
MCIdentitySigilsProvider sigils = Bukkit.getServicesManager().load(MCIdentitySigilsProvider.class);
```

It is `io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider`.

2. In `onEnable`, with `io.github.mcoriax.mcidentitysigils.api.model.Sigil`:

```java
boolean added = sigils.registerSigil(new Sigil("pride", "Pride"));
```

`false` means the code exists and the first sigil is kept. A code holds up to 64 letters, digits, `_` and `-`; anything
else, or a blank name, throws `IllegalArgumentException`. Register again on every start.

## Without MCIdentitySigils

`load` gives `null`. Create your class only when `isPluginEnabled("MCIdentitySigils")`.

## Verification

`/sigil list` shows the sigil.
