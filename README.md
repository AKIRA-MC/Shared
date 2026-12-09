<div align="center">

<img src=".github/assets/logo.png" alt="AKIRA" width="160" />

# AKIRA Shared

The common layer behind every AKIRA server: profiles, ranks, punishments, guilds, matches, stats and the messaging between them.

[![Build](https://img.shields.io/github/actions/workflow/status/AKIRA-MC/Shared/actions.yml?branch=main&style=flat-square&label=build)](https://github.com/AKIRA-MC/Shared/actions)
[![Commits](https://img.shields.io/github/commit-activity/t/AKIRA-MC/Shared?style=flat-square&label=commits)](https://github.com/AKIRA-MC/Shared/commits/main)
[![Last commit](https://img.shields.io/github/last-commit/AKIRA-MC/Shared?style=flat-square)](https://github.com/AKIRA-MC/Shared/commits/main)
[![Contributors](https://img.shields.io/github/contributors/AKIRA-MC/Shared?style=flat-square)](https://github.com/AKIRA-MC/Shared/graphs/contributors)
[![Java](https://img.shields.io/badge/java-23-orange?style=flat-square)](https://openjdk.org/projects/jdk/23/)
[![License](https://img.shields.io/github/license/AKIRA-MC/Shared?style=flat-square)](LICENSE)

</div>

---

AKIRA is a French Minecraft network (UHC, Practice, Lobby…). Every server on it, whether Spigot, Velocity or a standalone service, talks to players and to each other through this library. It's published as is: real production code, written since 2023 by a small team, not a polished framework.

## Modules

| Module | What it is |
| --- | --- |
| `api` | Interfaces and models only. What a plugin compiles against. |
| `client` | The implementation: MongoDB for storage, Hazelcast for the shared cache and cross-server messaging, CloudNet for service discovery. |

Domains covered: `profile`, `rank`, `punishment`, `report`, `guild`, `match`, `statistics`, `achievement`, `screenshare`, `tickets`, `i18n`, `ip` (alt detection), `twofactor`, `cup`, `server`, `event`, `protocol`.

## Usage

Everything goes through the static `API` facade. The implementation is set once at startup, then any plugin can grab a handler:

```java
Profile profile = API.getProfileHandler().getProfile(player.getUniqueId());
Rank rank = profile.getDisplayRank();
Collection<Rank> ranks = API.getRankHandler().getRanks();
```

Blocking calls (database, network) belong on `API.getExecutorService()`, never on the main thread.

## Building

Requires JDK 23 (preview features enabled).

```sh
./gradlew build
```

Shaded jars land in `api/build/libs` and `client/build/libs`.

> [!NOTE]
> Some dependencies (`akira-injector`, a patched CloudNet `driver-api`) live on AKIRA's private Maven repository. Without credentials, you'll need to install them in `mavenLocal()` yourself or swap them out.

## Contributors

<a href="https://github.com/AKIRA-MC/Shared/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=AKIRA-MC/Shared" alt="Contributors" />
</a>

## Star history

<a href="https://star-history.com/#AKIRA-MC/Shared&Date">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/svg?repos=AKIRA-MC/Shared&type=Date&theme=dark" />
    <img src="https://api.star-history.com/svg?repos=AKIRA-MC/Shared&type=Date" alt="Star history" width="600" />
  </picture>
</a>

## License

[MIT](LICENSE). The TOTP code in `api/src/main/java/fr/akiramc/shared/util/totp` comes from Enrico M. Crisostomo's GoogleAuth and stays under its original BSD-3-Clause license (see the file headers).
