# Commands and Permissions

The help lists only what the reader may use.

| Command | Does | Permission | Default |
|---|---|---|---|
| `/sigil` or `/sigil help` | The help | `mcoriax.mcidentity.sigil.command.help` | everyone |
| `/sigil list` | List the sigils | `mcoriax.mcidentity.sigil.command.list` | everyone |
| `/sigil check` | Show your sigil | `mcoriax.mcidentity.sigil.command.check` | everyone |
| `/sigil wear <code>` | Wear a sigil | `mcoriax.mcidentity.sigil.command.wear` | everyone |
| `/sigil unwear` | Take it off | `mcoriax.mcidentity.sigil.command.unwear` | everyone |
| `/sigil version check` | Newer version | `mcoriax.mcidentity.sigil.command.version` | operators |
| `/sigil ask <text>` | Ask the AI | `mcoriax.mcidentity.sigil.command.ask` | everyone |
| `/sigil chat` | Talk to the AI | `mcoriax.mcidentity.sigil.command.chat` | everyone |
| `/sigil log` | Event and audit log | `mcoriax.mcidentity.sigil.command.log` | operators |

The node `mcoriax.mcidentity.sigil.command.settings` (operators) lets the AI change the settings for the holder.

## Which sigils a player may wear

`mcoriax.mcidentity.sigil.wear.*` is true for everyone. To limit it, revoke it and grant
`mcoriax.mcidentity.sigil.wear.<code>` for each sigil a player may wear.

## AI tools

| Tool | Returns | Permission |
|---|---|---|
| `get_my_sigil` | The sigil the player wears | `mcoriax.mcidentity.sigil.tool.get_my_sigil` |
| `list_sigils` | The sigils of the server | `mcoriax.mcidentity.sigil.tool.list_sigils` |

Both only read and are for everyone.
