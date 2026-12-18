package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * File content for an audio track with its duration (attachment type 3).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.AudioContent
 */
@Immutable
public class AudioContent extends FileContent {

    private final long duration;

    public AudioContent(long size) {
        this("", 0L, "", "", size, "");
    }

    public AudioContent(String name, long duration, String path, String url, long size, String hash) {
        super(name, path, url, size, hash, 3);
        this.duration = duration;
    }

    public final long getDuration() {
        return duration;
    }

    public final AudioContent rebuild(long duration, String name, String path, String url, long size, String hash) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(url, "url");
        Objects.requireNonNull(hash, "hash");
        return new AudioContent(name, duration, path, url, size, hash);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AudioContent)
                && super.equals(other)
                && duration == ((AudioContent) other).duration;
    }

    @Override
    public int hashCode() {
        return (super.hashCode() * 31) + Long.hashCode(duration);
    }
}
