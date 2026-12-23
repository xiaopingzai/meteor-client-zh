/*
 * Meteor-ZH (integrated) - Meteor Client 简体中文汉化
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package meteordevelopment.meteorclient.zhcn.mixin;

import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.zhcn.ZhCn;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MeteorClient.class, remap = false)
public class MeteorClientMixin {
    @Inject(method = "onInitializeClient", at = @At("RETURN"))
    private void meteorzh$afterInit(CallbackInfo ci) {
        ZhCn.init();
    }
}
