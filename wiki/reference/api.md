# API

Take `io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider` from Bukkit's services manager. Every
function may be called on any thread.

| Function | Does |
|---|---|
| `registerSigil(Sigil)` | Add a sigil; `false` when the code exists. |
| `getSigils()`, `getSigil(code)` | The registered sigils. |
| `getActiveSigil(uuid)` | What an online player wears, from RAM. |
| `loadActiveSigil(uuid)` | What any player wears, from storage. |
| `setActiveSigil(uuid, code)` | Wear a sigil; no permission is checked. |
| `clearActiveSigil(uuid)` | Take it off. |
| `loadSession(uuid)`, `removeSession(uuid)` | Called by the plugin on join and quit. |
| `getAgentsSettings()`, `getAgentsModel()`, `getAgentsToken()` | The shared `agents` settings of MCLibs. |

After a change from another plugin, call `refreshDisplay(uuid)` of `MCIdentityProvider` to show the new name.

Libraries: `io.github.mcoriax:mcidentity-sigils-api` and `-common`, from
`https://maven.pkg.github.com/MCOriax/mcidentity-sigils`.
