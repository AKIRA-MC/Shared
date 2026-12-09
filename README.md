<div align="center">

<img src=".github/assets/logo.png" alt="AKIRA" width="160" />

# AKIRA Shared

The common layer behind every AKIRA server: profiles, ranks, punishments, guilds, matches, stats and the messaging between them.

<a href="https://github.com/AKIRA-MC/Shared/commits/main"><img src="https://img.shields.io/github/commit-activity/t/AKIRA-MC/Shared?style=for-the-badge&label=commits&color=E8213F&labelColor=18181B" alt="Commits" /></a>
<a href="https://github.com/AKIRA-MC/Shared/graphs/contributors"><img src="https://img.shields.io/github/contributors/AKIRA-MC/Shared?style=for-the-badge&color=E8213F&labelColor=18181B" alt="Contributors" /></a>
<a href="https://github.com/AKIRA-MC/Shared/stargazers"><img src="https://img.shields.io/github/stars/AKIRA-MC/Shared?style=for-the-badge&color=E8213F&labelColor=18181B" alt="Stars" /></a>
<a href="LICENSE"><img src="https://img.shields.io/badge/license-MIT-4A63FF?style=for-the-badge&labelColor=18181B" alt="MIT" /></a>
<br/>
<img src="https://img.shields.io/badge/Java_23-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 23" />
<img src="https://img.shields.io/badge/MongoDB-47A248?style=for-the-badge&logo=mongodb&logoColor=white" alt="MongoDB" />
<img src="https://img.shields.io/badge/Hazelcast-2C7FF4?style=for-the-badge" alt="Hazelcast" />
<img src="https://img.shields.io/badge/Redis-DC382D?style=for-the-badge&logo=redis&logoColor=white" alt="Redis" />
<a href="https://github.com/AKIRA-MC"><img src="https://img.shields.io/badge/part_of-AKIRA-E8213F?style=for-the-badge&logo=github&logoColor=white&labelColor=18181B" alt="Part of AKIRA" /></a>

</div>

---

Part of [AKIRA](https://github.com/AKIRA-MC). Every server on the network, game server or proxy, talked to players and to each other through this library.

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
> Some dependencies (`akira-injector`, a patched CloudNet `driver-api`) were hosted on AKIRA's Maven repository, which is offline now. To build, install them in `mavenLocal()` yourself or swap them out.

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
