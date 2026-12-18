package cu.todus.android.data.xmpp;

import androidx.compose.runtime.Immutable;

/**
 * Result code returned by the server after an admin action on a group.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.AdminGroupActionsResponse
 */
@Immutable
public final class AdminGroupActionsResponse {

    private final int code;

    public AdminGroupActionsResponse(int code) {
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
        return (other instanceof AdminGroupActionsResponse) && code == ((AdminGroupActionsResponse) other).code;
    }

    @Override
    public int hashCode() {
        return code;
    }

    @Override
    public String toString() {
        return "AdminGroupActionsResponse(code=" + code + ")";
    }
}
