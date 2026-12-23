/*
 * Meteor-ZH (integrated) - Meteor Client 简体中文汉化
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package meteordevelopment.meteorclient.zhcn;

import meteordevelopment.meteorclient.renderer.text.VanillaTextRenderer;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.config.Config;
import meteordevelopment.meteorclient.systems.hud.Hud;

/**
 * 把 Meteor 的 GUI 与 HUD 字体切换到 Minecraft 原生字体。
 *
 * Meteor 自绘字体图集只打包了拉丁/希腊/西里尔字符，没有 CJK 字形，中文会显示为空白；
 * 关闭 custom-font 后 Meteor 改用 VanillaTextRenderer（支持中文）。HUD 也有独立的
 * custom-font 开关，同样关闭。
 */
public final class FontFixer {
    private static Boolean logged;

    private FontFixer() {}

    public static boolean ensureVanillaRenderer() {
        boolean changed = false;
        try {
            Config cfg = Config.get();
            if (cfg != null && cfg.customFont != null) {
                boolean wasCustom = cfg.customFont.get();
                if (wasCustom) {
                    cfg.customFont.set(false);
                    changed = true;
                }
                VanillaTextRenderer.INSTANCE.scaleIndividually = true;
                if (logged == null) {
                    logged = Boolean.TRUE;
                    if (wasCustom) {
                        ZhCn.LOG.info("Meteor-ZH: 已关闭 Meteor 自绘字体，GUI 改用 Minecraft 原生字体（支持中文显示）");
                    } else {
                        ZhCn.LOG.info("Meteor-ZH: GUI 已使用 Minecraft 原生字体");
                    }
                }
            }
        } catch (Throwable t) {
            if (logged == null) {
                logged = Boolean.FALSE;
                ZhCn.LOG.warn("Meteor-ZH: 无法切换 GUI 字体 ({})，中文可能显示为空白；可在 设置 > 视觉 > 自定义字体 中手动关闭",
                    t.toString());
            }
        }

        try {
            Hud hud = Hud.get();
            if (hud != null && hud.settings != null) {
                @SuppressWarnings({"unchecked", "rawtypes"})
                Setting<Boolean> hudFont = (Setting) hud.settings.get("custom-font");
                if (hudFont != null && Boolean.TRUE.equals(hudFont.get())) {
                    hudFont.set(false);
                    changed = true;
                    ZhCn.LOG.info("Meteor-ZH: 已关闭 HUD 自绘字体，HUD 改用 Minecraft 原生字体");
                }
            }
        } catch (Throwable t) {
            ZhCn.LOG.warn("Meteor-ZH: 无法关闭 HUD 自定义字体 ({})", t.toString());
        }

        return changed;
    }
}