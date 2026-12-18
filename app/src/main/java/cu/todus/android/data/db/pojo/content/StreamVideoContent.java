package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Content describing a streamable video with its get, stream and download URLs (attachment type 31).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.StreamVideoContent
 */
@Immutable
public class StreamVideoContent extends Content {

    private final String getUrl;
    private final String streamUrl;
    private final String downloadUrl;

    public StreamVideoContent(String getUrl, String streamUrl, String downloadUrl) {
        super(31);
        this.getUrl = Objects.requireNonNull(getUrl, "getUrl");
        this.streamUrl = Objects.requireNonNull(streamUrl, "streamUrl");
        this.downloadUrl = Objects.requireNonNull(downloadUrl, "downloadUrl");
    }

    public final String getGetUrl() {
        return getUrl;
    }

    public final String getStreamUrl() {
        return streamUrl;
    }

    public final String getDownloadUrl() {
        return downloadUrl;
    }
}
