/*
 * Meteor-ZH (integrated) - Meteor Client 简体中文汉化
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package meteordevelopment.meteorclient.zhcn.mixin;

import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.meteorclient.zhcn.ChatDict;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * 聊天栏消息翻译：挂在 ChatUtils.formatMsg(String, ChatFormatting) 上，
 * 用 ChatDict 的模板反查把已填好参数的英文消息翻成中文，未收录的原样放行。
 */
@Mixin(value = ChatUtils.class, remap = false)
public class ChatUtilsMixin {
    @ModifyVariable(method = "formatMsg", at = @At("HEAD"), argsOnly = true, ordinal = 0, remap = false)
    private static String meteorzh$formatMsg(String message) {
        String zh = ChatDict.translate(message);
        return zh != null ? zh : message;
    }
}
