package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * File content for an animated GIF with thumbnail and dimensions (attachment type 7).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.GifContent
 */
@Immutable
public final class GifContent extends FileContent {

    private final String thumbnail;
    private final long width;
    private final long height;

    public GifContent(long size) {
        this("", 0L, 0L, "", "", "", size, "");
    }

    public GifContent(
            String thumbnail,
            long width,
            long height,
            String name,
            String path,
            String url,
            long size,
            String hash
    ) {
        super(name, path, url, size, hash, 7);
        this.thumbnail = Objects.requireNonNull(thumbnail, "thumbnail");
        this.width = width;
        this.height = height;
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

    public GifContent rebuild(
            String thumbnail,
            long width,
            long height,
            String name,
            String path,
            String url,
            long size,
            String hash
    ) {
        Objects.requireNonNull(thumbnail, "thumbnail");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(url, "url");
        Objects.requireNonNull(hash, "hash");
        return new GifContent(thumbnail, width, height, name, path, url, size, hash);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GifContent) || !super.equals(other)) {
            return false;
        }
        GifContent that = (GifContent) other;
        return Objects.equals(thumbnail, that.thumbnail)
                && width == that.width
                && height == that.height;
    }

    @Override
    public int hashCode() {
        return (((((super.hashCode() * 31) + thumbnail.hashCode()) * 31) + Long.hashCode(width)) * 31)
                + Long.hashCode(height);
    }
}
