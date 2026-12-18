package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * File content for an image with thumbnail and dimensions (attachment type 1).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.ImageContent
 */
@Immutable
public final class ImageContent extends FileContent {

    private final String thumbnail;
    private final long width;
    private final long height;

    public ImageContent(long size) {
        this("", 0L, 0L, "", "", "", size, "");
    }

    public ImageContent(
            String thumbnail,
            long width,
            long height,
            String name,
            String path,
            String url,
            long size,
            String hash
    ) {
        super(name, path, url, size, hash, 1);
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

    public ImageContent rebuild(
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
        return new ImageContent(thumbnail, width, height, name, path, url, size, hash);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageContent) || !super.equals(other)) {
            return false;
        }
        ImageContent that = (ImageContent) other;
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
