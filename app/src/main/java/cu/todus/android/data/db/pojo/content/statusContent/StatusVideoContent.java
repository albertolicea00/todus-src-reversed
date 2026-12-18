package cu.todus.android.data.db.pojo.content.statusContent;

import androidx.compose.runtime.Immutable;
import cu.todus.android.data.db.pojo.content.FileContent;
import java.util.Objects;

/**
 * Status (story) content consisting of a video, its caption and stream URL (attachment type 30).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.statusContent.StatusVideoContent
 */
@Immutable
public final class StatusVideoContent extends FileContent {

    private final String thumbnail;
    private final long duration;
    private final String textContent;
    private final boolean wasProcessed;
    private final String streamUrl;

    public StatusVideoContent(String thumbnail, long duration, String textContent, long size) {
        this(thumbnail, duration, textContent, false, "", "", "", "", size, "");
    }

    public StatusVideoContent(
            String thumbnail,
            long duration,
            String textContent,
            boolean wasProcessed,
            String streamUrl,
            String name,
            String path,
            String url,
            long size,
            String hash
    ) {
        super(name, path, url, size, hash, 30);
        this.thumbnail = Objects.requireNonNull(thumbnail, "thumbnail");
        this.duration = duration;
        this.textContent = Objects.requireNonNull(textContent, "textContent");
        this.wasProcessed = wasProcessed;
        this.streamUrl = Objects.requireNonNull(streamUrl, "streamUrl");
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public long getDuration() {
        return duration;
    }

    public String getTextContent() {
        return textContent;
    }

    public boolean getWasProcessed() {
        return wasProcessed;
    }

    public String getStreamUrl() {
        return streamUrl;
    }

    public StatusVideoContent rebuild(
            String thumbnail,
            long duration,
            String textContent,
            boolean wasProcessed,
            String streamUrl,
            String name,
            String path,
            String url,
            long size,
            String hash
    ) {
        Objects.requireNonNull(thumbnail, "thumbnail");
        Objects.requireNonNull(textContent, "textContent");
        Objects.requireNonNull(streamUrl, "streamUrl");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(url, "url");
        Objects.requireNonNull(hash, "hash");
        return new StatusVideoContent(
                thumbnail, duration, textContent, wasProcessed, streamUrl, name, path, url, size, hash);
    }
}
