# 更新日志

## 2026-12-23

### `meteor-client-26.4-fabric-zh_cn.jar` — `26.4-fabric-zhcn.2`

- 模组显示名称更新为 `Meteor Client 简体中文汉化版 (Fabric 26.4)`
- 模组描述更新为：`Meteor Client 简体中文汉化整合版（Fabric）。适配 Minecraft 26.4 / 26.4.1+，内置完整汉化，包含透明方块渲染修复与 HeypixelMod 兼容处理。`
- `fabric.mod.json` 的项目链接（homepage / issues / sources）更新为本仓库
- 更新 jar 内 `METEOR-ZH-NOTICE.txt`，补充项目链接与版本说明
- 继续兼容 Minecraft 26.4 与 26.4.1+，依赖 Java 25、Fabric Loader 0.20.1+
- 已完成启动验证：Minecraft 26.4 + Fabric Loader 0.20.1

### `meteor-client-1.21.11-neoforge.jar` — `1.21.11-neoforge.2`

- 模组显示名称更新为 `Meteor Client 简体中文汉化版 (NeoForge 1.21.11)`
- 模组描述更新为：`Meteor Client 简体中文汉化整合版（非官方 NeoForge 移植）。适配 Minecraft 1.21.11 / NeoForge 21.11.x，内置完整汉化，包含透明方块渲染修复与 HeypixelMod 兼容处理。`
- `META-INF/neoforge.mods.toml` 的 Issue 跟踪地址更新为本仓库
- 新增 jar 内 `METEOR-ZH-NOTICE.txt` 说明文件
- 已完成启动验证：Minecraft 1.21.11 + NeoForge 21.11.45

## 之前版本

### `26.4-fabric-zhcn.1`

- 基于 Meteor Client 官方 26.4 构建基线整合简体中文汉化
- 使用同一个 jar 支持 Minecraft 26.4 / 26.4.1+
- 修复花朵等透明贴图方块渲染为不透明彩色方块的问题
- 检测到 HeypixelMod 时自动跳过 `PlayerTabOverlayMixin`，避免玩家列表 Mixin 冲突崩溃

### `1.21.11-neoforge.1`

- 基于 Meteor Client 官方 1.21.11 Fabric 源码移植到 NeoForge 1.21.11
- 修复 Java 21 字节码、Entity / DrawContext / GameRenderer / BlockModelRenderer 等 Mixin 适配问题
- 移除冲突的内嵌 gson / errorprone，补充 ReflectInit 扫描与字体资源处理
- 修复方块透明渲染问题
- 检测到 HeypixelMod 时跳过冲突的 `PlayerListHudMixin`