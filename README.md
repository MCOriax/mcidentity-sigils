# MCOriax Identity Sigils

Sigils for [MCIdentity](https://github.com/MCOriax/mcidentity): a player wears at most one, and its name stands before
the player's name. One universal jar runs on **SpigotMC**, **PaperMC** and **Folia**. A server that does not want
sigils does not install it.

## Quick start

1. Put the jar into `plugins/` beside MCLibs and MCIdentity 9.0.0 or newer, and restart.
2. Add a sigil to the setting `sigils`, such as `sigils.pride` with `{"display_name": "Pride"}`, and restart.
3. A player runs `/sigil wear pride`.

The default storage is SQLite and needs no setup.

## Documentation

[`wiki/INDEX.md`](wiki/INDEX.md). Guides for developers of other plugins are in [`skills/`](skills/).

## Build

```bash
./gradlew build                  # compile every module and run the tests
./gradlew :bukkit:shadowJar      # the jar for a server
```

## License

[MCOriax Open Core License](LICENSE).
