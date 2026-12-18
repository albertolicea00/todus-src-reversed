package cu.todus.android.data.rest.request;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import cu.todus.android.data.db.entity.toDus.LinkedDevice;
import java.util.Objects;

/**
 * Request body for closing a linked web/desktop session by its session id.
 *
 * @obfuscated_class cu.todus.android.data.rest.request.LinkedDeviceLogoutRequest
 */
@StabilityInferred(parameters = 1)
public final class LinkedDeviceLogoutRequest {

    @SerializedName(LinkedDevice.COLUMN_ID)
    private final String sessionId;

    public LinkedDeviceLogoutRequest(String sessionId) {
        this.sessionId = Objects.requireNonNull(sessionId, "sessionId");
    }

    public final String getSessionId() {
        return sessionId;
    }
}
