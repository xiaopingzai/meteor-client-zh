# -*- coding: utf-8 -*-
"""打包 Meteor Client 26.4+ Fabric 简体中文版（基于 26.4.1 汉化修复版的基线，兼容 26.4 / 26.4.1+）。"""
import json, os, zipfile

HERE = os.path.dirname(os.path.abspath(__file__))
MODULE_DIR = os.path.dirname(HERE)
REPO_ROOT = os.path.dirname(os.path.dirname(MODULE_DIR))

BASE = os.environ.get("METEOR_BASE_JAR", os.path.join(os.path.dirname(REPO_ROOT), "meteor-client-26.4.1-zh_cn-fix.jar"))
OUT = os.environ.get("OUT_JAR", os.path.join(os.path.dirname(REPO_ROOT), "meteor-client-26.4-fabric-zh_cn.jar"))
PLUGIN_CLASS = os.environ.get(
    "MIXIN_PLUGIN_CLASS",
    os.path.join(REPO_ROOT, "source", "fabric-26.4", "build", "classes", "meteordevelopment", "meteorclient", "MixinPlugin.class"),
)

NOTICE = """Meteor Client 简体中文汉化整合版 (Minecraft 26.4 / 26.4.1+ · Fabric)
==============================================================

本 jar 基于 Meteor Client 官方 mc-update 分支（Minecraft 26.4 构建，版本 26.4-local）
二次打包，使用 Fabric 加载器，适配 Minecraft 26.4 及 26.4.1+，并整合简体中文汉化：

  * 模块名称与描述、设置项名称与描述、HUD 元素、设置分组、顶部标签页、界面文字
  * 聊天栏消息中文模板（335 条）
  * 自动关闭 Meteor 自绘字体，改用 Minecraft 原生字体以正常显示中文
  * 修复花朵等带透明贴图方块渲染为不透明彩色方块的问题
  * 检测到 HeypixelMod 时自动跳过与之冲突的玩家列表增强 Mixin

项目主页 / 源码 / 问题反馈
--------------------------
https://github.com/xiaopingzai/meteor-client-zh

许可与致谢
----------
Meteor Client 以 GPL-3.0 许可发布（https://github.com/MeteorDevelopment/meteor-client）。
中文词典、聊天模板与词表参考并部分采用了 woo4005/meteor-zh（GPL-3.0-or-later）的译文数据，
汉化整合代码同样以 GPL-3.0-or-later 发布。本文件为新增说明，不修改原项目的许可条款。
"""

def main():
    zin = zipfile.ZipFile(BASE)
    names = set(zin.namelist())
    plugin_bytes = open(PLUGIN_CLASS, "rb").read()
    assert "meteordevelopment/meteorclient/MixinPlugin.class" in names
    os.makedirs(os.path.dirname(OUT), exist_ok=True)
    tmp = OUT + ".tmp"
    with zipfile.ZipFile(tmp, "w", zipfile.ZIP_DEFLATED, compresslevel=9) as zout:
        for info in zin.infolist():
            data = zin.read(info.filename)
            if info.filename == "fabric.mod.json":
                mod = json.loads(data.decode("utf-8"))
                mod["name"] = "Meteor Client 简体中文汉化版 (Fabric 26.4)"
                mod["version"] = "26.4-fabric-zhcn.2"
                mod["description"] = "Meteor Client 简体中文汉化整合版（Fabric）。适配 Minecraft 26.4 / 26.4.1+，内置完整汉化，包含透明方块渲染修复与 HeypixelMod 兼容处理。"
                contact = dict(mod.get("contact", {}))
                contact["homepage"] = "https://github.com/xiaopingzai/meteor-client-zh"
                contact["issues"] = "https://github.com/xiaopingzai/meteor-client-zh/issues"
                contact["sources"] = "https://github.com/xiaopingzai/meteor-client-zh"
                mod["contact"] = contact
                dep = dict(mod.get("depends", {}))
                dep["minecraft"] = ">=26.4"
                mod["depends"] = dep
                data = json.dumps(mod, ensure_ascii=False, separators=(",", ":")).encode("utf-8")
            elif info.filename == "META-INF/MANIFEST.MF":
                text = data.decode("utf-8").replace("Fabric-Minecraft-Version: 26.4.1", "Fabric-Minecraft-Version: 26.4")
                data = text.encode("utf-8")
            elif info.filename == "meteordevelopment/meteorclient/MixinPlugin.class":
                data = plugin_bytes
            elif info.filename == "METEOR-ZH-NOTICE.txt":
                data = NOTICE.encode("utf-8")
            zi = zipfile.ZipInfo(info.filename, date_time=info.date_time)
            zi.compress_type = zipfile.ZIP_DEFLATED
            zi.external_attr = info.external_attr
            zi.internal_attr = info.internal_attr
            zi.create_system = info.create_system
            zout.writestr(zi, data)
    os.replace(tmp, OUT)
    print("built", OUT, os.path.getsize(OUT), "bytes")

if __name__ == "__main__":
    main()
