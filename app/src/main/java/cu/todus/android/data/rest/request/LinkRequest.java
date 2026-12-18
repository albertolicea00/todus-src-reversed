package cu.todus.android.data.rest.request;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * Request body for obtaining a download link for a given release.
 *
 * @obfuscated_class cu.todus.android.data.rest.request.LinkRequest
 */
@StabilityInferred(parameters = 0)
public final class LinkRequest {

    private String release;

    public LinkRequest(String release) {
        this.release = Objects.requireNonNull(release, "release");
    }

    public final String getRelease() {
        return release;
    }

    public final void setRelease(String release) {
        this.release = Objects.requireNonNull(release, "release");
    }
}
