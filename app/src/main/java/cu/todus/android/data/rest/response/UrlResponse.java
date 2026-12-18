package cu.todus.android.data.rest.response;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * Response carrying a URL together with its version.
 *
 * @obfuscated_class cu.todus.android.data.rest.response.UrlResponse
 */
@StabilityInferred(parameters = 1)
public final class UrlResponse {

    private final String url;
    private final int version;

    public UrlResponse(String url) {
        this(url, 0);
    }

    public UrlResponse(String url, int version) {
        this.url = Objects.requireNonNull(url, "url");
        this.version = version;
    }

    public final String getUrl() {
        return url;
    }

    public final int getVersion() {
        return version;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UrlResponse)) {
            return false;
        }
        UrlResponse that = (UrlResponse) other;
        return Objects.equals(url, that.url) && version == that.version;
    }

    @Override
    public int hashCode() {
        return url.hashCode() * 31 + version;
    }

    @Override
    public String toString() {
        return "UrlResponse(url=" + url + ", version=" + version + ")";
    }
}
