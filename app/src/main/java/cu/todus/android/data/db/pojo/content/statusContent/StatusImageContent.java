package cu.todus.android.data.db.pojo.content.statusContent;

import androidx.compose.runtime.Immutable;
import cu.todus.android.data.db.pojo.content.FileContent;
import java.util.Objects;

/**
 * Status (story) content consisting of an image with an optional caption (attachment type 27).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.statusContent.StatusImageContent
 */
@Immutable
public final class StatusImageContent extends FileContent {

    private final String thumbnail;
    private final long width;
    private final long height;
    private final String textContent;

    public StatusImageContent(long size) {
        this("", 0L, 0L, "", "", "", "", size, "");
    }

    public StatusImageContent(
            String thumbnail,
            long width,
            long height,
            String textContent,
            String name,
            String path,
            String url,
            long size,
            String hash
    ) {
        super(name, path, url, size, hash, 27);
        this.thumbnail = Objects.requireNonNull(thumbnail, "thumbnail");
        this.width = width;
        this.height = height;
        this.textContent = Objects.requireNonNull(textContent, "textContent");
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public long getWidth() {
        return width;
    }

    public long getHeight() {
        return height;
    }

    public String getTextContent() {
        return textContent;
    }

    public StatusImageContent rebuild(
            String thumbnail,
            long width,
            long height,
            String textContent,
            String name,
            String path,
            String url,
            long size,
            String hash
    ) {
        Objects.requireNonNull(thumbnail, "thumbnail");
        Objects.requireNonNull(textContent, "textContent");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(url, "url");
        Objects.requireNonNull(hash, "hash");
        return new StatusImageContent(thumbnail, width, height, textContent, name, path, url, size, hash);
    }
}
