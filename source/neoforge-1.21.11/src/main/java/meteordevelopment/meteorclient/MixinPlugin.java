package meteordevelopment.meteorclient;

import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

/** NeoForge-safe replacement for Meteor's Fabric-Loader-specific Mixin config plugin. */
public class MixinPlugin implements IMixinConfigPlugin {
    private static final String mixinPackage = "meteordevelopment.meteorclient.mixin";

    private static boolean isOriginsPresent;
    private static boolean isIndigoPresent;
    public static boolean isSodiumPresent;
    private static boolean isLithiumPresent;
    public static boolean isIrisPresent;
    private static boolean isVFPPresent;
    private static boolean isHeyPixelPresent;

    @Override
    public void onLoad(String mixinPackage) {
        FabricLoader loader = FabricLoader.getInstance();
        isIndigoPresent = loader.isModLoaded("fabric-renderer-indigo");
        isOriginsPresent = loader.isModLoaded("origins");
        isSodiumPresent = loader.isModLoaded("sodium");
        isLithiumPresent = loader.isModLoaded("lithium");
        isIrisPresent = loader.isModLoaded("iris");
        isVFPPresent = loader.isModLoaded("viafabricplus");
        isHeyPixelPresent = loader.isModLoaded("heypixel") || hasResource("com/heypixel/heypixelmod/mixin/IiiIIIiiiIIIiiIIIIiiiIIIIIIiiIIIIiIiiIiIIiiIIIIiiiIIIIIIiiII.class");
        System.out.println("[Meteor-ZH] MixinPlugin: heypixel=" + isHeyPixelPresent + ", sodium=" + isSodiumPresent);
    }

    private static boolean hasResource(String path) {
        ClassLoader[] loaders = {Thread.currentThread().getContextClassLoader(), MixinPlugin.class.getClassLoader(), ClassLoader.getSystemClassLoader()};
        for (ClassLoader cl : loaders) {
            try {
                if (cl != null && cl.getResource(path) != null) return true;
            } catch (Throwable ignored) {}
        }
        return false;
    }

    @Override
    public String getRefMapperConfig() { return null; }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.endsWith("PlayerEntityRendererMixin")) return !isOriginsPresent;
        else if (mixinClassName.startsWith(mixinPackage + ".sodium")) return isSodiumPresent;
        else if (mixinClassName.startsWith(mixinPackage + ".indigo")) return isIndigoPresent;
        else if (mixinClassName.startsWith(mixinPackage + ".lithium")) return isLithiumPresent;
        else if (mixinClassName.startsWith(mixinPackage + ".viafabricplus")) return isVFPPresent;
        else if (mixinClassName.endsWith("PlayerListHudMixin")) {
            if (isHeyPixelPresent) System.out.println("[Meteor-ZH] Skipping PlayerListHudMixin due to heypixel");
            return !isHeyPixelPresent;
        }
        return true;
    }

    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    @Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
