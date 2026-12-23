# 源码结构与构建说明

本仓库以 **源码覆盖层 + 打包脚本** 的形式维护 Meteor Client 简体中文汉化版。上游 Meteor Client 以 GPL-3.0 发布，本项目只额外提供汉化、兼容修复与 NeoForge 移植相关的增量源码和打包脚本。

## 目录说明

### `source/common/`

两个加载器共用的简体中文汉化代码与资源：

- `src/main/java/meteordevelopment/meteorclient/zhcn/`：汉化入口、词典、聊天模板、字体切换与汉化 Mixin
- `src/main/resources/assets/meteor-client/zhcn/`：`chat.json`、`dict.json`、`words.json`
- `src/main/resources/meteor-client-zhcn.mixins.json`：汉化 Mixin 配置

### `source/fabric-26.4/`

Fabric 26.4 / 26.4.1+ 版本的增量内容：

- `src/main/java/meteordevelopment/meteorclient/MixinPlugin.java`：在官方 MixinPlugin 基础上增加 HeypixelMod 检测与 `PlayerTabOverlayMixin` 跳过逻辑
- `tools/build_jar.py`：在 Meteor 26.4 汉化修复基线 jar 上写入 `fabric.mod.json` 说明、版本号、项目链接与 `METEOR-ZH-NOTICE.txt`，并替换 `MixinPlugin.class`

### `source/neoforge-1.21.11/`

NeoForge 1.21.11 移植的增量内容：

- `src/main/java/meteordevelopment/meteorclient/neoforge/`：NeoForge `@Mod` 入口与渲染兼容
- `src/main/java/meteordevelopment/meteorclient/MixinPlugin.java`：NeoForge 下的 Mixin 启用规则与 HeypixelMod 兼容
- `src/main/java/meteordevelopment/meteorclient/mixin/BlockModelRendererMixin.java`：透明方块渲染修复
- `src/main/java/meteordevelopment/meteorclient/utils/ReflectInit.java`：反射初始化修复
- `src/main/java/net/fabricmc/...`：Fabric Loader API 的极简兼容 shim，供移植后的 Meteor 源码通过编译
- `src/main/resources/META-INF/accesstransformer.cfg`：NeoForge 访问转换器
- `src/main/resources/META-INF/neoforge.mods.toml`：NeoForge 模组元数据（已更新中文名称与描述）
- `tools/`：Mojmap 映射、访问转换器转换与说明重新打包脚本

### `source/reference/`

参考修正文件，例如 `FontUtils.java`（关闭 Meteor 自绘字体、改用 Minecraft 原生字体）。

## 构建说明

### 前置条件

- Minecraft 26.4 / 26.4.1 Fabric：JDK 25、Fabric Loader 0.20.1+ 依赖
- Minecraft 1.21.11 NeoForge：JDK 21+、NeoForge 21.11.x 及对应 Minecraft 1.21.11 运行库

### Fabric 26.4 打包

1. 先得到已包含简体中文汉化资源的 Meteor 26.4 基线 jar（即 `meteor-client-26.4.1-zh_cn-fix.jar`）。
2. 编译 `source/fabric-26.4/src/main/java/meteordevelopment/meteorclient/MixinPlugin.java`，输出到 `fabric264_zh/classes/meteordevelopment/meteorclient/MixinPlugin.class`。
3. 在包含 `fabric264_zh/` 和基线 jar 的构建目录运行 `source/fabric-26.4/tools/build_jar.py` 的等价命令，生成 `meteor-client-26.4-fabric-zh_cn.jar`。

`tools/build_jar.py` 中的 `BASE`、`OUT`、`PLUGIN_CLASS` 为原构建环境路径，复现时按本地路径调整即可。

### NeoForge 1.21.11 打包

1. 基于 Meteor Client 官方 1.21.11 Fabric 源码应用 `source/common/` 与 `source/neoforge-1.21.11/` 中的覆盖文件。
2. 通过 `tools/build_mojmap_tiny.py` 生成 named → Mojmap 映射，并将 Fabric 访问宽化转换为 NeoForge 访问转换器（`tools/convert_aw.py`）。
3. 将移植源码编译为 Java 21 兼容字节码，与官方 Meteor 资源、内嵌运行库和 `META-INF/neoforge.mods.toml` 一起打包。
4. 使用 `tools/repack_notice.py` 可将最新 `neoforge.mods.toml` 与 `METEOR-ZH-NOTICE.txt` 替换进已生成的 NeoForge jar。

## 许可

- 上游 Meteor Client：GPL-3.0，<https://github.com/MeteorDevelopment/meteor-client>
- 中文译文数据参考：woo4005/meteor-zh，GPL-3.0-or-later
- 本仓库汉化整合与移植增量代码：GPL-3.0-or-later