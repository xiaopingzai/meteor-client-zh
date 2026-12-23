package net.fabricmc.loader.api;

import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.fabricmc.loader.api.metadata.CustomValue;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.fabricmc.loader.api.metadata.Person;

import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

final class FabricLoaderImpl implements FabricLoader {
    private final ModContainer container = new SimpleModContainer();
    private final MappingResolver mappingResolver = new SimpleMappingResolver();

    FabricLoaderImpl() {}

    @Override
    public Path getGameDir() {
        try {
            Class<?> fmlPaths = Class.forName("net.neoforged.fml.loading.FMLPaths");
            Object gameDir = fmlPaths.getField("GAMEDIR").get(null);
            Method get = fmlPaths.getMethod("get");
            Object path = get.invoke(gameDir);
            if (path instanceof Path p) return p;
        } catch (Throwable ignored) {}
        return Path.of(".").toAbsolutePath();
    }

    @Override
    public Optional<ModContainer> getModContainer(String modId) {
        if ("meteor-client".equals(modId) || "meteorclient".equals(modId)) return Optional.of(container);
        return Optional.empty();
    }

    @Override
    public boolean isModLoaded(String modId) {
        try {
            Class<?> modListClass = Class.forName("net.neoforged.fml.ModList");
            Object modList = modListClass.getMethod("get").invoke(null);
            Method isLoaded = modListClass.getMethod("isLoaded", String.class);
            Object result = isLoaded.invoke(modList, modId);
            return Boolean.TRUE.equals(result);
        } catch (Throwable ignored) {
            return false;
        }
    }

    @Override
    public boolean isDevelopmentEnvironment() { return false; }

    @Override
    public MappingResolver getMappingResolver() { return mappingResolver; }

    @Override
    public <T> List<EntrypointContainer<T>> getEntrypointContainers(String key, Class<T> type) {
        return Collections.emptyList();
    }

    private static final class SimpleMappingResolver implements MappingResolver {
        @Override public String mapClassName(String namespace, String className) { return className; }
        @Override public String mapMethodName(String namespace, String owner, String name, String descriptor) { return name; }
        @Override public String mapFieldName(String namespace, String owner, String name, String descriptor) { return name; }
    }

    private static final class SimpleVersion implements Version {
        @Override public String getFriendlyString() { return "1.21.11-neoforge.1"; }
    }

    private static final class SimplePerson implements Person {
        private final String name;
        SimplePerson(String name) { this.name = name; }
        @Override public String getName() { return name; }
    }

    private static final class SimpleCustomValue implements CustomValue {
        private final String value;
        SimpleCustomValue(String value) { this.value = value; }
        @Override public String getAsString() { return value; }
    }

    private static final class SimpleModMetadata implements ModMetadata {
        private final List<Person> authors;
        SimpleModMetadata() {
            List<Person> list = new ArrayList<>();
            list.add(new SimplePerson("MineGame159"));
            list.add(new SimplePerson("squidoodly"));
            list.add(new SimplePerson("seasnail"));
            authors = Collections.unmodifiableList(list);
        }
        @Override public String getName() { return "Meteor Client"; }
        @Override public Version getVersion() { return new SimpleVersion(); }
        @Override public Collection<Person> getAuthors() { return authors; }
        @Override public boolean containsCustomValue(String key) {
            return "meteor-client:build_number".equals(key) || "meteor-client:commit".equals(key) || "meteor-client:color".equals(key);
        }
        @Override public CustomValue getCustomValue(String key) {
            if ("meteor-client:build_number".equals(key)) return new SimpleCustomValue("1");
            if ("meteor-client:commit".equals(key)) return new SimpleCustomValue("");
            if ("meteor-client:color".equals(key)) return new SimpleCustomValue("145,61,226");
            return null;
        }
    }

    private static final class SimpleModContainer implements ModContainer {
        private final ModMetadata metadata = new SimpleModMetadata();
        @Override public ModMetadata getMetadata() { return metadata; }
    }
}
