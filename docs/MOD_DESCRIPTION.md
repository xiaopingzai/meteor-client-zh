# 模组说明

## Meteor Client 简体中文汉化版（Fabric 26.4）

**Meteor Client 简体中文汉化整合版（Fabric）。适配 Minecraft 26.4 / 26.4.1+，内置完整汉化，包含透明方块渲染修复与 HeypixelMod 兼容处理。**

- 模组名称：`Meteor Client 简体中文汉化版 (Fabric 26.4)`
- 模组 ID：`meteor-client`
- 当前版本：`26.4-fabric-zhcn.2`
- 适用加载器：Fabric
- 适用 Minecraft：26.4、26.4.1 及以上
- 依赖：Java 25+、Fabric Loader 0.20.1+

### 功能

- 完整简体中文界面：模块名称与描述、设置项名称与描述、HUD 元素、设置分组、顶部标签页与界面文字
- 聊天栏消息中文模板（335 条）
- 自动关闭 Meteor 自绘字体，改用 Minecraft 原生字体以正常显示中文
- 修复花朵等带透明贴图方块渲染为不透明彩色方块的问题
- 检测到 HeypixelMod 时自动跳过与之冲突的玩家列表增强 Mixin
- 同一份 jar 同时支持 Minecraft 26.4 与 26.4.1+

### 安装

将 `meteor-client-26.4-fabric-zh_cn.jar` 放入游戏目录的 `mods/` 文件夹。请勿同时安装官方原版 Meteor Client。

---

## Meteor Client 简体中文汉化版（NeoForge 1.21.11）

**Meteor Client 简体中文汉化整合版（非官方 NeoForge 移植）。适配 Minecraft 1.21.11 / NeoForge 21.11.x，内置完整汉化，包含透明方块渲染修复与 HeypixelMod 兼容处理。**

- 模组名称：`Meteor Client 简体中文汉化版 (NeoForge 1.21.11)`
- 模组 ID：`meteorclient`
- 当前版本：`1.21.11-neoforge.2`
- 适用加载器：NeoForge 21.11.x
- 适用 Minecraft：1.21.11
- 依赖：Java 21+、NeoForge 21.11.0+（已验证 21.11.45）

### 功能

- 在 Minecraft 1.21.11 + NeoForge 上提供 Meteor Client 功能
- 完整简体中文汉化与 Minecraft 原生字体显示
- 修复花朵等透明贴图方块渲染问题
- 检测到 HeypixelMod 时跳过冲突的玩家列表 Mixin，避免启动崩溃
- 包含 NeoForge 移植所需的访问转换器、Mixin 兼容与嵌入式运行库处理

### 安装

将 `meteor-client-1.21.11-neoforge.jar` 放入游戏目录的 `mods/` 文件夹。请勿同时安装官方原版 Meteor Client。

---

## 注意事项

- 仅客户端模组，无需安装在服务端。
- 本模组为非官方版本，与 Meteor Development 没有隶属关系。
- 若同时安装其他修改玩家列表、字体或方块渲染的模组，请先在干净环境测试。

## 许可与致谢

本项目基于 Meteor Client（GPL-3.0），中文译文参考并部分采用 woo4005/meteor-zh（GPL-3.0-or-later），汉化整合与移植代码同样以 GPL-3.0-or-later 发布。