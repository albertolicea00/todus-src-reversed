package cu.todus.android.data.rest.response;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import cu.todus.android.data.db.entity.toDus.LinkedDevice;
import java.util.Objects;

/**
 * Response returned after linking a web/desktop session, carrying its session id.
 *
 * @obfuscated_class cu.todus.android.data.rest.response.LinkedDeviceLoginResponse
 */
@StabilityInferred(parameters = 1)
public final class LinkedDeviceLoginResponse {

    @SerializedName(LinkedDevice.COLUMN_ID)
    private final String sessionId;

    public LinkedDeviceLoginResponse(String sessionId) {
        this.sessionId = Objects.requireNonNull(sessionId, "sessionId");
    }

    public final String getSessionId() {
        return sessionId;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LinkedDeviceLoginResponse) && Objects.equals(sessionId, ((LinkedDeviceLoginResponse) other).sessionId);
    }

    @Override
    public int hashCode() {
        return sessionId.hashCode();
    }

    @Override
    public String toString() {
        return "LinkedDeviceLoginResponse(sessionId=" + sessionId + ")";
    }
}
