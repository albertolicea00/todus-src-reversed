package cu.todus.android.data.rest.response;

import androidx.compose.runtime.internal.StabilityInferred;

/**
 * Response carrying a version number.
 *
 * @obfuscated_class cu.todus.android.data.rest.response.VersionResponse
 */
@StabilityInferred(parameters = 1)
public final class VersionResponse {

    private final int version;

    public VersionResponse(int version) {
        this.version = version;
    }

    public final int getVersion() {
        return version;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VersionResponse) && version == ((VersionResponse) other).version;
    }

    @Override
    public int hashCode() {
        return version;
    }

    @Override
    public String toString() {
        return "VersionResponse(version=" + version + ")";
    }
}
