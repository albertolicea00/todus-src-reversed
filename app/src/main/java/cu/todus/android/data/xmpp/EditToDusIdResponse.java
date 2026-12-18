package cu.todus.android.data.xmpp;

import androidx.compose.runtime.Immutable;

/**
 * Result code returned by the server after editing the user's toDus id.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.EditToDusIdResponse
 */
@Immutable
public final class EditToDusIdResponse {

    private final int code;

    public EditToDusIdResponse(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EditToDusIdResponse) && code == ((EditToDusIdResponse) other).code;
    }

    @Override
    public int hashCode() {
        return code;
    }

    @Override
    public String toString() {
        return "EditToDusIdResponse(code=" + code + ")";
    }
}
