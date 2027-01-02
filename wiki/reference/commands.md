# Commands and Permissions

The help lists only what the reader may use.

| Command | Does | Permission | Default |
|---|---|---|---|
| `/sigil` or `/sigil help` | The help | `mcoriax.mcidentity.sigil.command.help` | everyone |
| `/sigil list` | List the sigils | `mcoriax.mcidentity.sigil.command.list` | everyone |
| `/sigil check` | Show your sigil | `mcoriax.mcidentity.sigil.command.check` | everyone |
| `/sigil wear <code>` | Wear a sigil | `mcoriax.mcidentity.sigil.command.wear` | everyone |
| `/sigil unwear` | Take it off | `mcoriax.mcidentity.sigil.command.unwear` | everyone |
| `/sigil check <player>` | Show the sigil of an online player | `mcoriax.mcidentity.sigil.command.check.others` | operators |
| `/sigil wear <code> <player>` | Give an online player a sigil, even one the player may not choose | `mcoriax.mcidentity.sigil.command.wear.others` and `.wear` | operators |
| `/sigil unwear <player>` | Take off the sigil of an online player | `mcoriax.mcidentity.sigil.command.unwear.others` and `.unwear` | operators |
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

Those two only read and are for everyone.

| Tool | Does | Default |
|---|---|---|
| `wear_sigil` | The calling player wears a sigil they may wear | everyone |
| `unwear_sigil` | The calling player takes their sigil off | everyone |
| `set_player_sigil` | Gives a named online player a sigil, or takes it off (`clear`) | operators |
| `get_player_sigil` | The sigil of a named online player | operators |

The node of each is `mcoriax.mcidentity.sigil.tool.<name>`. The three that change something wait for a confirmation.
`set_player_sigil` is in the `reward` category, so another plugin can give a sigil as a reward.
