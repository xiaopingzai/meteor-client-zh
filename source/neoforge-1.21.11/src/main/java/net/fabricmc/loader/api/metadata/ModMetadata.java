package net.fabricmc.loader.api.metadata;
import net.fabricmc.loader.api.Version;
import java.util.Collection;
public interface ModMetadata {
    String getName();
    Version getVersion();
    Collection<Person> getAuthors();
    boolean containsCustomValue(String key);
    CustomValue getCustomValue(String key);
}
