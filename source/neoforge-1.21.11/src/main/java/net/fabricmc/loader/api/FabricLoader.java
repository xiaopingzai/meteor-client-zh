package net.fabricmc.loader.api;

import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.fabricmc.loader.api.metadata.ModMetadata;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/** Minimal NeoForge-backed compatibility shim for Fabric Loader API used by Meteor Client. */
public interface FabricLoader {
    static FabricLoader getInstance() { return Holder.INSTANCE; }

    Path getGameDir();

    Optional<ModContainer> getModContainer(String modId);

    boolean isModLoaded(String modId);

    boolean isDevelopmentEnvironment();

    MappingResolver getMappingResolver();

    <T> List<EntrypointContainer<T>> getEntrypointContainers(String key, Class<T> type);

    final class Holder {
        private Holder() {}
        static final FabricLoader INSTANCE = new FabricLoaderImpl();
    }
}
