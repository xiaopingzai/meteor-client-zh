/*
 * Meteor-ZH (integrated) - Meteor Client 简体中文汉化
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package meteordevelopment.meteorclient.zhcn.mixin;

import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.zhcn.ZhDict;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Setting.class, remap = false)
public abstract class SettingMixin {
    @Shadow @Final public String name;
    @Shadow @Final @Mutable public String title;
    @Shadow @Final @Mutable public String description;

    @Inject(
        method = "<init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/util/function/Consumer;Ljava/util/function/Consumer;Lmeteordevelopment/meteorclient/settings/IVisible;)V",
        at = @At("RETURN")
    )
    private void meteorzh$init(CallbackInfo ci) {
        title = ZhDict.settingTitle(name, title);
        description = ZhDict.settingDesc(name, description);
    }
}
