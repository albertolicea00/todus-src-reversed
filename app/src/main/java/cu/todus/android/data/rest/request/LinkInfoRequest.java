package cu.todus.android.data.rest.request;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * Request body asking the server to resolve information about a shared link URL.
 *
 * @obfuscated_class cu.todus.android.data.rest.request.LinkInfoRequest
 */
@StabilityInferred(parameters = 0)
public final class LinkInfoRequest {

    @Expose
    @SerializedName("url")
    private String url;

    public LinkInfoRequest(String url) {
        this.url = Objects.requireNonNull(url, "url");
    }

    public final String getUrl() {
        return url;
    }

    public final void setUrl(String url) {
        this.url = Objects.requireNonNull(url, "url");
    }
}
