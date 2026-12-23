/*
 * Meteor-ZH (integrated) - Meteor Client 简体中文汉化
 * Copyright (C) 2026 woo4005 (original Meteor-ZH addon) and contributors
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package meteordevelopment.meteorclient.zhcn;

import meteordevelopment.meteorclient.gui.tabs.Tab;
import meteordevelopment.meteorclient.gui.tabs.Tabs;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 反射重写已创建对象的显示字段（作为构造期 Mixin 的兜底/补充）。
 *
 * 只改不参与 NBT 序列化的字段：
 *   - Module.title / description
 *   - Setting.title / description
 *   - HudElementInfo.title / description
 *   - Tab.name
 * SettingGroup.name 与 Category.name 不改（参与配置读写/比较），由渲染层词典翻译。
 */
public final class Translator {
    private static Field fModuleTitle;
    private static Field fModuleDesc;
    private static Field fSettingTitle;
    private static Field fSettingDesc;
    private static Field fHudTitle;
    private static Field fHudDesc;
    private static Field fTabName;

    private static final Set<Field> REPORTED = new HashSet<>();

    private Translator() {}

    public static void init() {
        fModuleTitle = field(Module.class, "title");
        fModuleDesc = field(Module.class, "description");
        fSettingTitle = field(Setting.class, "title");
        fSettingDesc = field(Setting.class, "description");
        fHudTitle = field(HudElementInfo.class, "title");
        fHudDesc = field(HudElementInfo.class, "description");
        fTabName = field(Tab.class, "name");
    }

    public static int translateAll() {
        if (!ZhDict.isLoaded()) ZhDict.load();

        int count = 0;

        Modules modules = Modules.get();
        if (modules != null) {
            count += translateModules(modules);
        }

        count += translateTabs();
        count += translateHud();

        return count;
    }

    private static int translateModules(Modules modules) {
        int count = 0;

        Collection<Module> all = modules.getAll();
        if (all == null) return 0;

        for (Module module : new ArrayList<>(all)) {
            if (replace(fModuleTitle, module, ZhDict.moduleTitle(module.name, module.title))) count++;
            if (replace(fModuleDesc, module, ZhDict.moduleDesc(module.name, module.description))) count++;

            for (SettingGroup group : module.settings.groups) {
                for (Setting<?> setting : group) {
                    if (replace(fSettingTitle, setting, ZhDict.settingTitle(setting.name, setting.title))) count++;
                    if (replace(fSettingDesc, setting, ZhDict.settingDesc(setting.name, setting.description))) count++;
                }
            }
        }

        return count;
    }

    private static int translateTabs() {
        int count = 0;

        List<Tab> tabs = Tabs.get();
        if (tabs == null) return 0;

        for (Tab tab : new ArrayList<>(tabs)) {
            String original = tab.name;
            if (original == null || original.isEmpty()) continue;

            String translated = ZhDict.groupTitle(original);
            if (translated != null && !translated.equals(original)) {
                if (replace(fTabName, tab, translated)) count++;
            }
        }

        return count;
    }

    private static int translateHud() {
        int count = 0;

        Hud hud = Hud.get();
        if (hud == null || hud.infos == null) return 0;

        for (HudElementInfo<?> info : hud.infos.values()) {
            if (replace(fHudTitle, info, ZhDict.hudTitle(info.name, info.title))) count++;
            if (replace(fHudDesc, info, ZhDict.hudDesc(info.name, info.description))) count++;
        }

        return count;
    }

    private static Field field(Class<?> owner, String name) {
        try {
            Field f = owner.getDeclaredField(name);
            f.setAccessible(true);
            return f;
        } catch (Throwable t) {
            ZhCn.LOG.warn("Meteor-ZH: 字段 {}.{} 不可用 ({})", owner.getSimpleName(), name, t.toString());
            return null;
        }
    }

    private static boolean replace(Field field, Object target, String value) {
        if (field == null || target == null || value == null) return false;

        try {
            Object current = field.get(target);
            if (value.equals(current)) return false;
            field.set(target, value);
            return true;
        } catch (Throwable t) {
            if (REPORTED.add(field)) {
                ZhCn.LOG.warn("Meteor-ZH: 无法重写 {}.{} — {}",
                    field.getDeclaringClass().getSimpleName(), field.getName(), t.toString());
            }
            return false;
        }
    }
}