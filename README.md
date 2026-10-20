# RedzCore

Shared base mod for dirtyredz's Forge mods. It is deliberately near-empty.

## The rule

Only code that is shared by two or more mods belongs here. Code used by a single mod stays in that
mod, and a mod depends on RedzCore only once it actually uses something from it. Otherwise a pack
would have to install an empty mod for nothing.

## Build

```
./gradlew test build
```

The release jar is `build/libs/redzcore-1.20.1-<version>.jar` (reobfuscated).

## Supported versions

Minecraft 1.20.1, Forge 47.x (built against 47.4.10), Java 17.

## License

MIT, see [LICENSE](LICENSE).
