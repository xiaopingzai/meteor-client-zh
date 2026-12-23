/*
 * NeoForge-compatible replacement for Meteor Client's ReflectInit.
 * Scans this mod's own jar explicitly instead of relying on Fabric classloader URLs.
 */
package meteordevelopment.meteorclient.utils;

import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.addons.AddonManager;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import net.fabricmc.loader.api.FabricLoader;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;
import org.reflections.util.ConfigurationBuilder;

import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.*;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Collectors;

public class ReflectInit {
    private static final List<Reflections> reflections = new ArrayList<>();

    private ReflectInit() {
    }

    public static void registerPackages() {
        for (MeteorAddon addon : AddonManager.ADDONS) {
            try {
                add(addon);
            } catch (AbstractMethodError e) {
                throw new RuntimeException("Addon \"%s\" is too old and cannot be ran.".formatted(addon.name), e);
            }
        }
    }

    private static void add(MeteorAddon addon) {
        String pkg = addon.getPackage();
        if (pkg == null || pkg.isBlank()) return;

        Set<URL> urls = new LinkedHashSet<>();
        try {
            URL cs = MeteorClient.class.getProtectionDomain().getCodeSource() != null
                ? MeteorClient.class.getProtectionDomain().getCodeSource().getLocation() : null;
            System.out.println("[Meteor-ZH] ReflectInit codeSource=" + cs);
            addUrl(urls, cs);
        } catch (Throwable t) {
            System.out.println("[Meteor-ZH] ReflectInit codeSource failed: " + t);
        }
        try {
            URL r = MeteorClient.class.getResource("/meteordevelopment/meteorclient/MeteorClient.class");
            System.out.println("[Meteor-ZH] ReflectInit resource=" + r);
            if (r != null && r.toString().startsWith("jar:")) urls.add(new URL(r.toString().replaceFirst("!\\/.*$", "!/")));
        } catch (Throwable t) {
            System.out.println("[Meteor-ZH] ReflectInit resource failed: " + t);
        }
        // Robust fallback: find our jar in gameDir/mods
        try {
            File mods = FabricLoader.getInstance().getGameDir().resolve("mods").toFile();
            File[] files = mods.listFiles();
            if (files != null) {
                for (File f : files) {
                    if (!f.getName().endsWith(".jar")) continue;
                    try (JarFile jf = new JarFile(f)) {
                        if (jf.getEntry("meteordevelopment/meteorclient/utils/ReflectInit.class") != null) {
                            addUrl(urls, f.toURI().toURL());
                        }
                    } catch (Throwable ignored) {}
                }
            }
        } catch (Throwable t) {
            System.out.println("[Meteor-ZH] ReflectInit mods scan failed: " + t);
        }
        System.out.println("[Meteor-ZH] ReflectInit scanning urls=" + urls + " pkg=" + pkg);

        ConfigurationBuilder cfg = new ConfigurationBuilder()
            .setScanners(Scanners.MethodsAnnotated)
            .setUrls(urls)
            .setClassLoaders(new ClassLoader[]{MeteorClient.class.getClassLoader(), Thread.currentThread().getContextClassLoader()});
        reflections.add(new Reflections(cfg));
    }

    private static void addUrl(Set<URL> urls, URL u) throws Exception {
        if (u == null) return;
        String s = u.toString();
        if (s.startsWith("jar:")) {
            urls.add(u);
        } else if (s.endsWith(".jar")) {
            urls.add(new URL("jar:" + s + "!/"));
        } else {
            urls.add(u);
        }
    }

    public static void init(Class<? extends Annotation> annotation) {
        for (Reflections reflection : reflections) {
            Set<Method> initTasks = reflection.getMethodsAnnotatedWith(annotation);
            if (initTasks == null) return;
            System.out.println("[Meteor-ZH] ReflectInit " + annotation.getSimpleName() + " tasks=" + initTasks.size());

            Map<Class<?>, List<Method>> byClass = initTasks.stream().collect(Collectors.groupingBy(Method::getDeclaringClass));
            Set<Method> left = new HashSet<>(initTasks);

            for (Method m; (m = left.stream().findAny().orElse(null)) != null; ) {
                reflectInit(m, annotation, left, byClass);
            }
        }
    }

    private static <T extends Annotation> void reflectInit(Method task, Class<T> annotation, Set<Method> left, Map<Class<?>, List<Method>> byClass) {
        left.remove(task);

        for (Class<?> clazz : getDependencies(task, annotation)) {
            for (Method m : byClass.getOrDefault(clazz, Collections.emptyList())) {
                if (left.contains(m)) {
                    reflectInit(m, annotation, left, byClass);
                }
            }
        }

        try {
            task.invoke(null);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new IllegalStateException("Error running @" + annotation.getSimpleName() + " task '" + task.getDeclaringClass().getSimpleName() + "." + task.getName() + "'", e);
        } catch (NullPointerException e) {
            throw new RuntimeException("Method \"" + task.getName() + "\" using Init annotations from non-static context", e);
        }
    }

    private static <T extends Annotation> Class<?>[] getDependencies(Method task, Class<T> annotation) {
        T init = task.getAnnotation(annotation);

        return switch (init) {
            case PreInit pre -> pre.dependencies();
            case PostInit post -> post.dependencies();
            default -> new Class<?>[]{};
        };
    }
}
