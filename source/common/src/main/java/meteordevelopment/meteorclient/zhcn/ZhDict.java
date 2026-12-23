/*
 * Meteor-ZH (integrated) - Meteor Client 简体中文汉化
 * Copyright (C) 2026 woo4005 (original Meteor-ZH addon) and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package meteordevelopment.meteorclient.zhcn;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * 内置词典：从 /assets/meteor-client/zhcn/dict.json 读取并查表。
 *
 * 表结构：
 *   modules      { "<module-name>": { "title": "...", "desc": "..." } }
 *   settings     { "<setting-name>": { "title": "...", "desc": "..." } }
 *   hud          { "<hud-element-name>": { "title": "...", "desc": "..." } }
 *   groups       { "<english>": "中文" }
 *   ui           { "<english>": "中文" }
 *   descriptions { "<english sentence>": "中文" }
 *
 * 所有查表都自动惰性加载（首次构造 Module/Setting 时就会触发）。
 */
public final class ZhDict {
    private static final Map<String, String> MODULE_TITLES = new HashMap<>();
    private static final Map<String, String> MODULE_DESCS = new HashMap<>();
    private static final Map<String, String> SETTING_TITLES = new HashMap<>();
    private static final Map<String, String> SETTING_TITLES_NORM = new HashMap<>();
    private static final Map<String, String> SETTING_DESCS = new HashMap<>();
    private static final Map<String, String> SETTING_DESCS_NORM = new HashMap<>();
    private static final Map<String, String> HUD_TITLES = new HashMap<>();
    private static final Map<String, String> HUD_DESCS = new HashMap<>();
    private static final Map<String, String> GROUPS = new HashMap<>();
    private static final Map<String, String> UI = new HashMap<>();
    private static final Map<String, String> DESCRIPTIONS = new HashMap<>();

    private static volatile boolean loaded;

    private ZhDict() {}

    public static boolean isLoaded() {
        return loaded;
    }

    public static int size() {
        return MODULE_TITLES.size() + SETTING_TITLES.size() + HUD_TITLES.size()
            + GROUPS.size() + UI.size() + DESCRIPTIONS.size();
    }

    /** 词典是否已载入；若未载入则先载入（线程安全、幂等）。 */
    public static void load() {
        if (loaded) return;
        synchronized (ZhDict.class) {
            if (loaded) return;
            loadInternal();
        }
    }

    private static void ensureLoaded() {
        if (!loaded) load();
    }

    private static void loadInternal() {
        try (InputStream in = ZhDict.class.getResourceAsStream("/assets/meteor-client/zhcn/dict.json")) {
            if (in == null) {
                ZhCn.LOG.error("Meteor-ZH: 词典文件缺失（zhcn/dict.json）");
                return;
            }

            JsonObject root = JsonParser.parseReader(
                new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();

            readModuleMap(root, "modules", MODULE_TITLES, MODULE_DESCS);
            readModuleMap(root, "settings", SETTING_TITLES, SETTING_DESCS);
            readModuleMap(root, "hud", HUD_TITLES, HUD_DESCS);
            readFlat(root, "groups", GROUPS);
            readFlat(root, "ui", UI);
            readFlat(root, "descriptions", DESCRIPTIONS);

            for (Map.Entry<String, String> e : SETTING_TITLES.entrySet()) {
                SETTING_TITLES_NORM.putIfAbsent(norm(e.getKey()), e.getValue());
            }
            for (Map.Entry<String, String> e : MODULE_TITLES.entrySet()) {
                SETTING_TITLES_NORM.putIfAbsent(norm(e.getKey()), e.getValue());
            }
            for (Map.Entry<String, String> e : SETTING_DESCS.entrySet()) {
                if (e.getValue() != null && !e.getValue().isEmpty()) {
                    SETTING_DESCS_NORM.putIfAbsent(norm(e.getKey()), e.getValue());
                }
            }
            for (Map.Entry<String, String> e : MODULE_DESCS.entrySet()) {
                if (e.getValue() != null && !e.getValue().isEmpty()) {
                    SETTING_DESCS_NORM.putIfAbsent(norm(e.getKey()), e.getValue());
                }
            }

            loaded = true;
            ZhCn.LOG.info(
                "Meteor-ZH: 词典已加载 ({} 模块 / {} 设置 / {} HUD / {} 分组 / {} 界面 / {} 描述)",
                MODULE_TITLES.size(), SETTING_TITLES.size(), HUD_TITLES.size(),
                GROUPS.size(), UI.size(), DESCRIPTIONS.size());

            WordTranslator.load();
        } catch (Throwable t) {
            ZhCn.LOG.error("Meteor-ZH: 词典加载失败", t);
        }
    }

    private static void readModuleMap(JsonObject root, String key, Map<String, String> titles, Map<String, String> descs) {
        JsonElement el = root.get(key);
        if (el == null || !el.isJsonObject()) return;

        for (Map.Entry<String, JsonElement> e : el.getAsJsonObject().entrySet()) {
            if (!e.getValue().isJsonObject()) continue;
            JsonObject obj = e.getValue().getAsJsonObject();

            String title = optString(obj, "title");
            String desc = optString(obj, "desc");

            if (title != null && !title.isEmpty()) titles.put(e.getKey(), title);
            if (desc != null && !desc.isEmpty()) descs.put(e.getKey(), desc);
        }
    }

    private static void readFlat(JsonObject root, String key, Map<String, String> target) {
        JsonElement el = root.get(key);
        if (el == null || !el.isJsonObject()) return;

        for (Map.Entry<String, JsonElement> e : el.getAsJsonObject().entrySet()) {
            if (!e.getValue().isJsonPrimitive()) continue;
            String v = e.getValue().getAsString();
            if (v != null && !v.isEmpty()) target.put(e.getKey(), v);
        }
    }

    private static String optString(JsonObject obj, String key) {
        JsonElement el = obj.get(key);
        return el != null && el.isJsonPrimitive() ? el.getAsString() : null;
    }

    private static String norm(String s) {
        if (s == null) return "";
        StringBuilder sb = new StringBuilder(s.length());
        String lower = s.toLowerCase(Locale.ROOT);
        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')) sb.append(c);
        }
        return sb.toString();
    }

    // ---------------------------------------------------------------- lookups

    public static String moduleTitle(String name, String fallback) {
        ensureLoaded();
        String v = MODULE_TITLES.get(name);
        if (v == null) v = SETTING_TITLES.get(name);
        if (v == null) v = WordTranslator.translate(name);
        return v != null ? v : fallback;
    }

    public static String moduleDesc(String name, String original) {
        ensureLoaded();
        String v = original != null ? DESCRIPTIONS.get(original) : null;
        if (v == null) v = MODULE_DESCS.get(name);
        if (v == null) v = SETTING_DESCS_NORM.get(norm(name));
        return v != null ? v : original;
    }

    public static String settingTitle(String name, String fallback) {
        ensureLoaded();
        String v = SETTING_TITLES.get(name);
        if (v == null) v = MODULE_TITLES.get(name);
        if (v == null) v = SETTING_TITLES_NORM.get(norm(name));
        if (v == null) v = WordTranslator.translate(name);
        return v != null ? v : fallback;
    }

    public static String settingDesc(String name, String original) {
        ensureLoaded();
        String v = null;
        if (original != null && !original.isEmpty()) v = DESCRIPTIONS.get(original);
        if (v == null) v = SETTING_DESCS.get(name);
        if (v == null) v = SETTING_DESCS_NORM.get(norm(name));
        return v != null ? v : original;
    }

    public static String hudTitle(String name, String fallback) {
        ensureLoaded();
        String v = HUD_TITLES.get(name);
        if (v == null) v = MODULE_TITLES.get(name);
        if (v == null) v = SETTING_TITLES.get(name);
        return v != null ? v : fallback;
    }

    public static String hudDesc(String name, String original) {
        ensureLoaded();
        String v = HUD_DESCS.get(name);
        if (v == null && original != null) v = DESCRIPTIONS.get(original);
        if (v == null) v = MODULE_DESCS.get(name);
        if (v == null) v = SETTING_DESCS.get(name);
        return v != null ? v : original;
    }

    /** 分类 / 设置分组 / 顶部标签页名称。 */
    public static String groupTitle(String name) {
        if (name == null) return null;
        ensureLoaded();
        String v = GROUPS.get(name);
        if (v != null) return v;
        v = UI.get(name);
        return v != null ? v : name;
    }

    /** 渲染层替换硬编码界面文字；永不返回 null。 */
    public static String ui(String text) {
        if (text == null || text.isEmpty()) return text;
        ensureLoaded();
        if (UI.isEmpty()) return text;

        // 输入框内容也会经过 GuiRenderer.text，用几条廉价规则避免误伤用户输入。
        if (text.length() > 240) return text;
        if (text.indexOf('$') >= 0) return text;

        String v = UI.get(text);
        if (v != null) return v;
        v = GROUPS.get(text);
        if (v != null) return v;
        v = DESCRIPTIONS.get(text);
        if (v != null) return v;

        if (text.startsWith("Select preset for ")) {
            return "选择预设：" + text.substring("Select preset for ".length());
        }
        return text;
    }
}