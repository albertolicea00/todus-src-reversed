package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import cu.todus.android.constants.Service;
import cu.todus.android.data.preferences.RootEnvironment;
import cu.todus.android.volatileState.AppVolatileState;
import java.util.Objects;

/**
 * File content for a sticker belonging to a sticker pack folder (attachment type 13).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.StickerContent
 */
@Immutable
public final class StickerContent extends FileContent {

    private final String folder;
    private final String json;

    public StickerContent(long size) {
        this("", "", "", "", "", size, "");
    }

    public StickerContent(String folder, String json, String name, String path, String url, long size, String hash) {
        super(name, path, url, size, hash, 13);
        this.folder = Objects.requireNonNull(folder, "folder");
        this.json = Objects.requireNonNull(json, "json");
    }

    public String getFolder() {
        return folder;
    }

    public String getJson() {
        return json;
    }

    public StickerContent rebuild(String folder, String json, String name, String path, String url, long size, String hash) {
        Objects.requireNonNull(folder, "folder");
        Objects.requireNonNull(json, "json");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(url, "url");
        Objects.requireNonNull(hash, "hash");
        return new StickerContent(folder, json, name, path, url, size, hash);
    }

    /**
     * Builds the remote sticker URL for the current environment (falls back to
     * {@link Service.ApplicationEnvironment#PROD_2}): {@code <stickersUrl><folder>/<name>}.
     */
    public String urlFile() {
        Service.ApplicationEnvironment environment = null;
        AppVolatileState state = AppVolatileState.INSTANCE.getInstanceOrNull();
        if (state != null) {
            RootEnvironment rootEnvironment = state.getRootEnvironment();
            if (rootEnvironment != null) {
                environment = rootEnvironment.getApplicationEnvironment();
            }
        }
        if (environment == null) {
            environment = Service.ApplicationEnvironment.PROD_2;
        }
        return Service.INSTANCE.provideStickersUrl(environment) + folder + "/" + getName();
    }

    @Override
    public String toString() {
        return getName() + " " + getPath() + " " + json;
    }
}
