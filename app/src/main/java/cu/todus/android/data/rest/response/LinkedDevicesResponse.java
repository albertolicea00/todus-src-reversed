package cu.todus.android.data.rest.response;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import cu.todus.android.data.db.entity.toDus.LinkedDevice;
import java.util.List;
import java.util.Objects;

/**
 * Response listing the user's linked web/desktop sessions.
 *
 * @obfuscated_class cu.todus.android.data.rest.response.LinkedDevicesResponse
 */
@StabilityInferred(parameters = 0)
public final class LinkedDevicesResponse {

    @SerializedName("sessions")
    private final List<LinkedDevice> sessions;

    public LinkedDevicesResponse(List<LinkedDevice> sessions) {
        this.sessions = Objects.requireNonNull(sessions, "sessions");
    }

    public final List<LinkedDevice> getSessions() {
        return sessions;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LinkedDevicesResponse) && Objects.equals(sessions, ((LinkedDevicesResponse) other).sessions);
    }

    @Override
    public int hashCode() {
        return sessions.hashCode();
    }

    @Override
    public String toString() {
        return "LinkedDevicesResponse(sessions=" + sessions + ")";
    }
}
