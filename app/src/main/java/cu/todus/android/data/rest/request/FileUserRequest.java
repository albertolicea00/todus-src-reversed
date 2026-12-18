package cu.todus.android.data.rest.request;

import androidx.compose.runtime.internal.StabilityInferred;

/**
 * Request body selecting a user file type.
 *
 * @obfuscated_class cu.todus.android.data.rest.request.FileUserRequest
 */
@StabilityInferred(parameters = 1)
public final class FileUserRequest {

    private final int type;

    public FileUserRequest() {
        this(0);
    }

    public FileUserRequest(int type) {
        this.type = type;
    }

    public final int getType() {
        return type;
    }
}
