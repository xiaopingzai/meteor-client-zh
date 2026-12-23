# Meteor Client Simplified Chinese Edition

English | [简体中文](./README.md)

Unofficial Simplified Chinese builds of **Meteor Client**, covering:

| Loader | Minecraft | Requirements | Version | File |
| --- | --- | --- | --- | --- |
| Fabric | **26.4 / 26.4.1+** | Java 25, Fabric Loader 0.20.1+ | `26.4-fabric-zhcn.2` | [`meteor-client-26.4-fabric-zh_cn.jar`](https://github.com/xiaopingzai/meteor-client-zh/releases/download/v26.4-fabric-zhcn.2/meteor-client-26.4-fabric-zh_cn.jar) |
| NeoForge | **1.21.11** | Java 21+, NeoForge 21.11.x (tested 21.11.45) | `1.21.11-neoforge.2` | [`meteor-client-1.21.11-neoforge.jar`](https://github.com/xiaopingzai/meteor-client-zh/releases/download/v1.21.11-neoforge.2/meteor-client-1.21.11-neoforge.jar) |

> Unofficial project, not affiliated with Meteor Development.  
> Upstream: <https://github.com/MeteorDevelopment/meteor-client>

## Features

- Full Simplified Chinese localization for modules, settings, HUD elements, tabs, UI text, and chat messages
- Native Minecraft font fallback for Chinese characters
- Fix for flowers and other transparent-texture blocks rendering as solid colored cubes
- Automatic HeypixelMod compatibility guard that skips the conflicting player-list Mixin
- Fabric build compatible with Minecraft 26.4 and 26.4.1+
- NeoForge 1.21.11 port with Mixin, access-transformer, and runtime compatibility fixes

## Installation

1. Install the matching loader and Minecraft version.
2. Put the matching jar into the `mods/` folder.
3. Launch the game. Do not install the official Meteor Client alongside this build.

## Mod Description

- Fabric: `Meteor Client 简体中文汉化版 (Fabric 26.4)` — `Meteor Client 简体中文汉化整合版（Fabric）。适配 Minecraft 26.4 / 26.4.1+，内置完整汉化，包含透明方块渲染修复与 HeypixelMod 兼容处理。`
- NeoForge: `Meteor Client 简体中文汉化版 (NeoForge 1.21.11)` — `Meteor Client 简体中文汉化整合版（非官方 NeoForge 移植）。适配 Minecraft 1.21.11 / NeoForge 21.11.x，内置完整汉化，包含透明方块渲染修复与 HeypixelMod 兼容处理。`

For the full Chinese description, see [README.md](./README.md) and [docs/MOD_DESCRIPTION.md](./docs/MOD_DESCRIPTION.md).

## License & Credits

- Based on Meteor Client by MineGame159, squidoodly, and seasnail, licensed under **GPL-3.0**.
- Chinese translation data references and partially uses [woo4005/meteor-zh](https://github.com/woo4005/meteor-zh) (GPL-3.0-or-later).
- Localization integration and port code are released under **GPL-3.0-or-later**.