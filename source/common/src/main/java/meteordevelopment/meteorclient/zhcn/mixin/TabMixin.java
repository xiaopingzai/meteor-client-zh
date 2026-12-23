/*
 * Meteor-ZH (integrated) - Meteor Client 简体中文汉化
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package meteordevelopment.meteorclient.zhcn.mixin;

import meteordevelopment.meteorclient.gui.tabs.Tab;
import meteordevelopment.meteorclient.zhcn.ZhDict;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Tab.class, remap = false)
public abstract class TabMixin {
    @Shadow @Final @Mutable public String name;

    @Inject(method = "<init>(Ljava/lang/String;)V", at = @At("RETURN"))
    private void meteorzh$init(CallbackInfo ci) {
        name = ZhDict.groupTitle(name);
    }
}
