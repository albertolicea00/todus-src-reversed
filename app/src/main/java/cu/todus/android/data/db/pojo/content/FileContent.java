package cu.todus.android.data.db.pojo.content;

import android.net.Uri;
import androidx.compose.runtime.Immutable;
import androidx.core.net.UriKt;
import cu.todus.android.data.paths.DirectoryPaths;
import cu.todus.android.utils.TextUtilsKt;
import java.io.File;
import java.util.Objects;
import kotlin.Pair;

/**
 * Base content for any file-backed attachment (name, local path, remote URL, size and hash);
 * defaults to attachment type 5 (generic file).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.FileContent
 */
@Immutable
public class FileContent extends Content {

    public static final String TYPE = "FILE";

    private final String name;
    private final String path;
    private final String url;
    private final long size;
    private final String hash;

    public FileContent() {
        this("", "", "", 0L, "", 5);
    }

    public FileContent(String name, String path, String url, long size, String hash, int type) {
        super(type);
        this.name = Objects.requireNonNull(name, "name");
        this.path = Objects.requireNonNull(path, "path");
        this.url = Objects.requireNonNull(url, "url");
        this.size = size;
        this.hash = Objects.requireNonNull(hash, "hash");
    }

    public final String getName() {
        return name;
    }

    public final String getPath() {
        return path;
    }

    public final String getUrl() {
        return url;
    }

    public final long getSize() {
        return size;
    }

    public final String getHash() {
        return hash;
    }

    public final Pair<String, String> getFolderPath() {
        return getFolderPath(true);
    }

    /**
     * Returns (file name, destination folder) for this content, choosing the public or private
     * folder of the matching media type. Stickers always go to the private sticker folder.
     */
    public final Pair<String, String> getFolderPath(boolean isPublic) {
        if (this instanceof StickerContent) {
            File file = new File(
                    DirectoryPaths.INSTANCE.getInstance().getStickerPrivateDirectory(),
                    ((StickerContent) this).getFolder()
            );
            if (!file.exists()) {
                file.mkdirs();
            }
            return new Pair<>(name, file.getPath());
        }
        DirectoryPaths.TYPE type;
        if (this instanceof ImageContent) {
            type = DirectoryPaths.TYPE.IMAGE;
        } else if (this instanceof GifContent) {
            type = DirectoryPaths.TYPE.GIF;
        } else if (this instanceof VideoContent) {
            type = DirectoryPaths.TYPE.VIDEO;
        } else if (this instanceof AudioContent) {
            type = DirectoryPaths.TYPE.AUDIO;
        } else if (this instanceof VoiceContent) {
            type = DirectoryPaths.TYPE.VOICE;
        } else {
            type = DirectoryPaths.TYPE.FILE;
        }
        return new Pair<>(name, folderFor(type, isPublic).getPath());
    }

    public final Uri getToDus2Uri() {
        return getToDus2Uri(true);
    }

    /**
     * Resolves the local file for this content: first the stored {@link #getPath() path}, then
     * the hash-named file ({@code sha256(url).<extension>}) inside the public or private folder
     * of the matching media type. Returns {@code null} when neither exists.
     */
    public final Uri getToDus2Uri(boolean isPublic) {
        try {
            Uri uri = Uri.parse(path);
            Objects.requireNonNull(uri);
            File file = UriKt.toFile(uri);
            if (file.exists()) {
                return Uri.parse(file.getPath());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        DirectoryPaths.TYPE type;
        switch (getType()) {
            case 1:
                type = DirectoryPaths.TYPE.IMAGE;
                break;
            case 2:
                type = DirectoryPaths.TYPE.VIDEO;
                break;
            case 3:
                type = DirectoryPaths.TYPE.AUDIO;
                break;
            case 4:
                type = DirectoryPaths.TYPE.VOICE;
                break;
            case 7:
                type = DirectoryPaths.TYPE.GIF;
                break;
            default:
                type = DirectoryPaths.TYPE.FILE;
                break;
        }
        File folder = new File(folderFor(type, isPublic).getPath());
        String[] nameParts = name.split("\\.", -1);
        String fileName = (TextUtilsKt.get256Hash(url) + "." + nameParts[nameParts.length - 1])
                .replaceAll("[\r\n]", "");
        File file = new File(folder, fileName);
        if (file.exists()) {
            return Uri.parse(file.getPath());
        }
        return null;
    }

    private static File folderFor(DirectoryPaths.TYPE type, boolean isPublic) {
        return isPublic
                ? DirectoryPaths.INSTANCE.getInstance().getPublicFolder(type)
                : DirectoryPaths.INSTANCE.getInstance().getPrivateFolder(type);
    }

    public final FileContent rebuild(String name, String path, String url, long size, String hash, int type) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(url, "url");
        Objects.requireNonNull(hash, "hash");
        return new FileContent(name, path, url, size, hash, type);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileContent)) {
            return false;
        }
        FileContent that = (FileContent) other;
        return Objects.equals(name, that.name)
                && Objects.equals(path, that.path)
                && Objects.equals(url, that.url)
                && size == that.size
                && Objects.equals(hash, that.hash);
    }

    @Override
    public int hashCode() {
        return (((((((name.hashCode() * 31) + path.hashCode()) * 31) + url.hashCode()) * 31)
                + Long.hashCode(size)) * 31) + hash.hashCode();
    }
}
