# TabList

A Minecraft mod to customize the player tab list. Originally a NeoForge mod, ported to **Fabric 1.21.1** (repository root) and to **NeoForge 26.1.2** (`neoforge-26.1.2/`).

## Features

- Customizable tab list **header** and **footer**
- Full support for Minecraft color codes (`&a`, `&l`, etc.)
- Placeholders:

| Placeholder      | Description                          |
| ---------------- | ------------------------------------ |
| `#TPS`           | Server TPS (5s window)               |
| `#MSPT`          | Millis per tick (10s window)         |
| `#PLAYERCOUNT`   | Number of players online             |
| `#PING`          | Player ping                          |
| `#N`             | Newline                              |

> **Note:** `#TPS` and `#MSPT` require [Spark](https://spark.lucko.me/) to be installed on the server. Without it, these placeholders display `0`.

## Requirements

| Loader | Minecraft | Runtime | Java |
| --- | --- | --- | --- |
| Fabric | 1.21.1 | Fabric Loader `0.16.0+`, Fabric API | 21+ |
| NeoForge | 26.1.2 | NeoForge `26.1.2.130` | 25 |

The NeoForge 26.1.2 build drops the Spark dependency: `#TPS` and `#MSPT` are read from the server's own tick timings, so no extra mod is needed.

## Installation

Fabric: install [Fabric](https://fabricmc.net/use/) for your server platform, then drop `tablist-1.0.2.jar` and Fabric API into the `mods` folder.

NeoForge 26.1.2: install [NeoForge](https://neoforged.net/) `26.1.2.130` for your server platform, then drop `tablist-neoforge-26.1.2-1.0.3.jar` into the `mods` folder. It is server-side only.

## Configuration

The config file is generated at `config/tablist.json` on first launch:

```json
{
  "header": "#N             &a&lYOUR SERVER           #N&a&l&m    #N",
  "footer": "#N&f\u73a9\u5bb6: &e#PLAYERCOUNT &f| \u5ef6\u8fdf: &e#PING#N&fTPS: &e#TPS &f| MSPT: &e#MSPT#N"
}
```

Edit the strings and restart (or reload) the server. The tab list updates every 32 ticks.

## Building from source

```bash
git clone https://github.com/INORACLE/Tab-List.git
cd Tab-List
./gradlew build                          # Fabric 1.21.1
./gradlew -p neoforge-26.1.2 build       # NeoForge 26.1.2
```

The built jars land in `build/libs/` and `neoforge-26.1.2/build/libs/`. The NeoForge project needs Java 25; the Fabric project needs Java 21.

## License

[MIT](LICENSE)
