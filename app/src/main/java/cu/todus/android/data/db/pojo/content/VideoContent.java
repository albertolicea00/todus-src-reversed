package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * File content for a video with thumbnail, duration and dimensions (attachment type 2).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.VideoContent
 */
@Immutable
public class VideoContent extends FileContent {

    private final String thumbnail;
    private final long duration;
    private final long width;
    private final long height;

    public VideoContent(long size) {
        this("", 0L, 0L, 0L, "", "", "", size, "");
    }

    public VideoContent(
            String thumbnail,
            long duration,
            long width,
            long height,
            String name,
            String path,
            String url,
            long size,
            String hash
    ) {
        super(name, path, url, size, hash, 2);
        this.thumbnail = Objects.requireNonNull(thumbnail, "thumbnail");
        this.duration = duration;
        this.width = width;
        this.height = height;
    }

    public final String getThumbnail() {
        return thumbnail;
    }

    public final long getDuration() {
        return duration;
    }

    public final long getWidth() {
        return width;
    }

    public final long getHeight() {
        return height;
    }

    public final VideoContent rebuild(
            String thumbnail,
            long duration,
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
        return new VideoContent(thumbnail, duration, width, height, name, path, url, size, hash);
    }

    /** Note: the original only compares {@code thumbnail} and {@code duration} beyond the file fields. */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoContent) || !super.equals(other)) {
            return false;
        }
        VideoContent that = (VideoContent) other;
        return Objects.equals(thumbnail, that.thumbnail) && duration == that.duration;
    }

    @Override
    public int hashCode() {
        return (((super.hashCode() * 31) + thumbnail.hashCode()) * 31) + Long.hashCode(duration);
    }
}
