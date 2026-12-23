# Meteor Client 简体中文汉化版

[English](./README_EN.md) | 简体中文

**Meteor Client** 的非官方简体中文整合版，提供 **Fabric（Minecraft 26.4 / 26.4.1+）** 与 **NeoForge（Minecraft 1.21.11）** 两个版本。  
本项目保留了 Meteor Client 的原有功能，并整合简体中文汉化、透明方块渲染修复以及 HeypixelMod 兼容处理。

> 非官方项目，与 Meteor Development 官方无隶属关系。Meteor Client 原项目地址：<https://github.com/MeteorDevelopment/meteor-client>

---

## 版本与下载

| 加载器 | Minecraft 版本 | 运行环境要求 | 模组版本 | 下载文件 |
| --- | --- | --- | --- | --- |
| Fabric | **26.4 / 26.4.1+** | Java 25、Fabric Loader 0.20.1+ | `26.4-fabric-zhcn.2` | [`meteor-client-26.4-fabric-zh_cn.jar`](https://github.com/xiaopingzai/meteor-client-zh/releases/download/v26.4-fabric-zhcn.2/meteor-client-26.4-fabric-zh_cn.jar) |
| NeoForge | **1.21.11** | Java 21+、NeoForge 21.11.x（实测 21.11.45） | `1.21.11-neoforge.2` | [`meteor-client-1.21.11-neoforge.jar`](https://github.com/xiaopingzai/meteor-client-zh/releases/download/v1.21.11-neoforge.2/meteor-client-1.21.11-neoforge.jar) |

完整发布包请查看仓库的 [Releases](https://github.com/xiaopingzai/meteor-client-zh/releases) 页面。

### 模组说明（Mod Menu / 模组列表显示内容）

- **Fabric 版名称**：`Meteor Client 简体中文汉化版 (Fabric 26.4)`
- **Fabric 版描述**：`Meteor Client 简体中文汉化整合版（Fabric）。适配 Minecraft 26.4 / 26.4.1+，内置完整汉化，包含透明方块渲染修复与 HeypixelMod 兼容处理。`
- **NeoForge 版名称**：`Meteor Client 简体中文汉化版 (NeoForge 1.21.11)`
- **NeoForge 版描述**：`Meteor Client 简体中文汉化整合版（非官方 NeoForge 移植）。适配 Minecraft 1.21.11 / NeoForge 21.11.x，内置完整汉化，包含透明方块渲染修复与 HeypixelMod 兼容处理。`

两个版本的 jar 内 `fabric.mod.json` / `META-INF/neoforge.mods.toml` 已同步更新上述说明、版本号和本仓库链接，并附带 `METEOR-ZH-NOTICE.txt` 说明文件。更完整的模组介绍见 [docs/MOD_DESCRIPTION.md](./docs/MOD_DESCRIPTION.md)。

---

## 主要特性

- **完整简体中文汉化**
  - 模块名称、描述与设置项名称、描述
  - HUD 元素、设置分组、顶部标签页与界面文字
  - 聊天栏消息中文模板（335 条）
  - 使用 Minecraft 原生字体显示中文，避免 Meteor 自绘字体中文缺字
- **透明方块渲染修复**：修复花朵等带透明贴图方块被渲染为不透明彩色方块的问题（如蒲公英、虞美人、滨菊、矢车菊等）
- **HeypixelMod 兼容**：检测到 HeypixelMod 时自动跳过与之冲突的玩家列表增强 Mixin，避免启动或进入世界时崩溃
- **Fabric 26.4 / 26.4.1+ 兼容**：同一个 jar 同时支持 Minecraft 26.4 与 26.4.1 及以上版本
- **NeoForge 1.21.11 移植**：在 Minecraft 1.21.11 上提供 NeoForge 版本，包含 Mixin 适配、访问转换器与运行库兼容处理

---

## 安装方法

1. 安装对应加载器与 Minecraft 版本：
   - Fabric 版：Minecraft **26.4 或 26.4.1+**、Fabric Loader **0.20.1+**、**Java 25**
   - NeoForge 版：Minecraft **1.21.11**、NeoForge **21.11.x**、**Java 21+**
2. 将对应 jar 放入游戏目录的 `mods/` 文件夹。
3. 启动游戏，在模组列表中确认版本号为 `26.4-fabric-zhcn.2` 或 `1.21.11-neoforge.2`。
4. 进入游戏后按 `Shift_R`（或原版 Meteor 默认快捷键）打开 Meteor 中文界面。

> 注意：请勿同时安装官方原版 Meteor Client 与本汉化版，以免模组 ID 冲突。

---

## 更新日志

### `26.4-fabric-zhcn.2` / `1.21.11-neoforge.2`（2026-12-23）

- 更新两个 jar 的模组说明字段（名称、描述、版本号与项目链接）
- Fabric 版 `fabric.mod.json`：`contact.homepage`、`contact.issues`、`contact.sources` 指向本项目
- NeoForge 版 `neoforge.mods.toml`：更新中文显示名称、中文描述与 Issue 跟踪地址
- 新增 / 更新 `METEOR-ZH-NOTICE.txt` 模组说明文件
- 已在 Minecraft 26.4 + Fabric Loader 0.20.1 与 Minecraft 1.21.11 + NeoForge 21.11.45 环境验证可正常加载

### 之前版本

- `26.4-fabric-zhcn.1`：首个同时支持 26.4 / 26.4.1+ 的 Fabric 汉化整合包，整合花朵渲染修复与 HeypixelMod 兼容
- `1.21.11-neoforge.1`：首个 1.21.11 NeoForge 汉化移植包

详细记录见 [CHANGELOG.md](./CHANGELOG.md)。

---

## 仓库结构

```
meteor-client-zh/
├── README.md                     # 中文说明
├── README_EN.md                  # English description
├── CHANGELOG.md                  # 更新日志
├── LICENSE                       # GPL-3.0
├── docs/
│   ├── MOD_DESCRIPTION.md        # 模组说明 / Modrinth 风格介绍
│   └── BUILD.md                  # 源码结构与构建说明
└── source/
    ├── common/                   # 简体中文汉化通用源码与词典资源
    ├── fabric-26.4/              # Fabric 26.4 覆盖层与打包脚本
    ├── neoforge-1.21.11/         # NeoForge 1.21.11 移植覆盖层与元数据
    └── reference/                # 参考修正文件
```

本仓库以源码覆盖层和打包脚本的形式开源；完整构建过程需要 Meteor Client 官方对应版本的源码 / 基线。详见 [docs/BUILD.md](./docs/BUILD.md)。

---

## 许可与致谢

- 本项目基于 **Meteor Client**（作者 MineGame159、squidoodly、seasnail），遵循 **GPL-3.0** 许可。
- 中文词典、聊天模板与词表参考并部分采用了 [woo4005/meteor-zh](https://github.com/woo4005/meteor-zh)（GPL-3.0-or-later）的译文数据。
- 本项目的汉化整合代码与移植代码同样以 **GPL-3.0-or-later** 发布。
- 若你喜欢 Meteor Client，请支持官方项目：<https://github.com/MeteorDevelopment/meteor-client>