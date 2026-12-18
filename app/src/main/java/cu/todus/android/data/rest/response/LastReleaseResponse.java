package cu.todus.android.data.rest.response;

import androidx.compose.runtime.internal.StabilityInferred;
import cu.todus.android.data.rest.entity.LastRelease;
import java.util.Objects;

/**
 * Response from the apklis.cu update check, wrapping the latest {@link LastRelease}.
 *
 * @obfuscated_class cu.todus.android.data.rest.response.LastReleaseResponse
 */
@StabilityInferred(parameters = 1)
public final class LastReleaseResponse {

    public static final String url = "https://www.apklis.cu/application/cu.todus.android";

    private final long id;
    private final LastRelease last_release;

    public LastReleaseResponse(long id, LastRelease last_release) {
        this.id = id;
        this.last_release = Objects.requireNonNull(last_release, "last_release");
    }

    public final long getId() {
        return id;
    }

    public final LastRelease getLast_release() {
        return last_release;
    }
}
