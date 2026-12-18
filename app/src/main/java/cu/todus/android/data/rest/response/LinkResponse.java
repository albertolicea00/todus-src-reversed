package cu.todus.android.data.rest.response;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * Response carrying a resolved download/share URL.
 *
 * @obfuscated_class cu.todus.android.data.rest.response.LinkResponse
 */
@StabilityInferred(parameters = 1)
public final class LinkResponse {

    private final String url;

    public LinkResponse(String url) {
        this.url = Objects.requireNonNull(url, "url");
    }

    public final String getUrl() {
        return url;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LinkResponse) && Objects.equals(url, ((LinkResponse) other).url);
    }

    @Override
    public int hashCode() {
        return url.hashCode();
    }

    @Override
    public String toString() {
        return "LinkResponse(url=" + url + ")";
    }
}
