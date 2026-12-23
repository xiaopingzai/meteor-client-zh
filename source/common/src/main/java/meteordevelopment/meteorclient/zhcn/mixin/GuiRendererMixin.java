/*
 * Meteor-ZH (integrated) - Meteor Client 简体中文汉化
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package meteordevelopment.meteorclient.zhcn.mixin;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.zhcn.ZhDict;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * 渲染层翻译：Meteor GUI 的所有文字最终都经过
 * GuiRenderer.text(String text, double x, double y, Color color, boolean title)。
 * 在此替换首参即可覆盖硬编码按钮、提示、分组标题、tooltip 等。
 */
@Mixin(value = GuiRenderer.class, remap = false)
public class GuiRendererMixin {
    @ModifyVariable(method = "text", at = @At("HEAD"), argsOnly = true, remap = false)
    private String meteorzh$translate(String text) {
        return ZhDict.ui(text);
    }
}
