/*
 * Meteor-ZH (integrated) - Meteor Client 简体中文汉化
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package meteordevelopment.meteorclient.zhcn.mixin;

import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.zhcn.ZhDict;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HudElementInfo.class, remap = false)
public abstract class HudElementInfoMixin {
    @Shadow @Final public String name;
    @Shadow @Final @Mutable public String title;
    @Shadow @Final @Mutable public String description;

    @Inject(
        method = "<init>(Lmeteordevelopment/meteorclient/systems/hud/HudGroup;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/function/Supplier;)V",
        at = @At("RETURN")
    )
    private void meteorzh$init(CallbackInfo ci) {
        title = ZhDict.hudTitle(name, title);
        description = ZhDict.hudDesc(name, description);
    }
}
