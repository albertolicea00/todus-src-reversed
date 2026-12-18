package cu.todus.android.data.xmpp;

import androidx.compose.runtime.Immutable;

/**
 * Result code returned by the server after adding members to a group.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.AddMembersToGroupResponse
 */
@Immutable
public final class AddMembersToGroupResponse {

    private final int code;

    public AddMembersToGroupResponse(int code) {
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
        return (other instanceof AddMembersToGroupResponse) && code == ((AddMembersToGroupResponse) other).code;
    }

    @Override
    public int hashCode() {
        return code;
    }

    @Override
    public String toString() {
        return "AddMembersToGroupResponse(code=" + code + ")";
    }
}
