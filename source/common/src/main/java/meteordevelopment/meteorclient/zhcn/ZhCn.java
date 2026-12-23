/*
 * Meteor-ZH (integrated) - Meteor Client 简体中文汉化
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package meteordevelopment.meteorclient.zhcn;

import meteordevelopment.meteorclient.MeteorClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 汉化模块入口：Meteor 客户端真正初始化完成（Systems 加载完毕）后由 MeteorClientMixin 调用一次。
 */
public final class ZhCn {
    public static final String MOD_ID = "meteor-client-zhcn";
    public static final Logger LOG = LoggerFactory.getLogger("Meteor-ZH");

    private static volatile boolean initialized;

    private ZhCn() {}

    public static void init() {
        // 第一次 onInitializeClient 调用时 INSTANCE==null，mc 尚未赋值，此行仅为占位，直接跳过
        if (MeteorClient.mc == null) return;
        if (initialized) return;
        synchronized (ZhCn.class) {
            if (initialized) return;
            initialized = true;
            try {
                // 先切换字体，保证第一帧就能正常显示中文
                FontFixer.ensureVanillaRenderer();

                ZhDict.load();
                ChatDict.load();

                Translator.init();
                int n = Translator.translateAll();

                LOG.info("Meteor-ZH: 汉化已启用，共翻译 {} 处显示文本", n);
            } catch (Throwable t) {
                LOG.error("Meteor-ZH: 初始化失败", t);
            }
        }
    }
}