# -*- coding: utf-8 -*-
"""更新 Meteor Client 1.21.11 NeoForge 汉化包的模组说明并重新打包。"""
import os, zipfile

JAR = "/home/user/Doubao/chats/38461235581599746/meteor-client-1.21.11-neoforge.jar"
TOML = "/home/user/Doubao/chats/38461235581599746/work/neoforge/build_jar/META-INF/neoforge.mods.toml"
NOTICE = "/home/user/Doubao/chats/38461235581599746/work/neoforge/build_jar/METEOR-ZH-NOTICE.txt"
OUT = JAR + ".new"


def main():
    toml = open(TOML, "rb").read()
    notice = open(NOTICE, "rb").read()
    with zipfile.ZipFile(JAR) as zin, zipfile.ZipFile(OUT, "w", zipfile.ZIP_DEFLATED, compresslevel=9) as zout:
        names = set(zin.namelist())
        for info in zin.infolist():
            data = zin.read(info.filename)
            if info.filename == "META-INF/neoforge.mods.toml":
                data = toml
            elif info.filename == "METEOR-ZH-NOTICE.txt":
                data = notice
            zi = zipfile.ZipInfo(info.filename, date_time=info.date_time)
            zi.compress_type = zipfile.ZIP_DEFLATED
            zi.external_attr = info.external_attr
            zi.internal_attr = info.internal_attr
            zi.create_system = info.create_system
            zout.writestr(zi, data)
        if "METEOR-ZH-NOTICE.txt" not in names:
            zi = zipfile.ZipInfo("METEOR-ZH-NOTICE.txt", date_time=(2026, 12, 23, 0, 0, 0))
            zi.compress_type = zipfile.ZIP_DEFLATED
            zi.external_attr = 0o644 << 16
            zi.create_system = 3
            zout.writestr(zi, notice)
    os.replace(OUT, JAR)
    print("built", JAR, os.path.getsize(JAR), "bytes")


if __name__ == "__main__":
    main()