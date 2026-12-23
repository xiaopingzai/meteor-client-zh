package meteordevelopment.meteorclient.neoforge;

import meteordevelopment.meteorclient.utils.render.CustomBannerGuiElementRenderer;
import meteordevelopment.meteorclient.utils.render.CustomBannerGuiElementRenderState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.neoforged.neoforge.client.gui.PictureInPictureRendererRegistration;

import java.util.ArrayList;
import java.util.List;

/** Adapts Meteor's custom banner GUI renderer to NeoForge's picture-in-picture renderer registration system. */
public final class NeoForgeRendererCompat {
    private NeoForgeRendererCompat() {}

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static List<?> addCustomBannerRenderer(List<?> list, Minecraft minecraft) {
        List out = new ArrayList(list);
        out.add(new PictureInPictureRendererRegistration(CustomBannerGuiElementRenderState.class,
            (java.util.function.Function<MultiBufferSource.BufferSource, ?>) bs -> new CustomBannerGuiElementRenderer(bs, minecraft.getAtlasManager())));
        return out;
    }
}
