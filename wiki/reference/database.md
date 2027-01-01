# Database

`database.type` chooses `sqlite` (default, `plugins/MCIdentitySigils/mcidentitysigils.db`), `mysql`, `postgresql` or
`mongodb`. There is no `central` type: the MCIdentity central server does not store sigils.

| Table or collection | Columns |
|---|---|
| `identity_equipped_sigils` | `player_uuid` (primary key; `_id` in MongoDB), `sigil_code` |

The sigils themselves are not stored; they come from the settings and from other plugins.
