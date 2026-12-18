package cu.todus.android.data.db.pojo.info;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Informational payload describing a member privilege change in a channel.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.info.PrivilegesChangeInChannel
 */
@Immutable
public final class PrivilegesChangeInChannel extends MessagePayload {

    /** Member privilege level. */
    public enum PRIVILEGES {
        OWNER,
        ADMIN,
        MEMBER,
        NONE
    }

    private final String userId;
    private final PRIVILEGES privileges;
    private final PRIVILEGES beforePrivileges;

    public PrivilegesChangeInChannel(String userId, PRIVILEGES privileges) {
        this(userId, privileges, PRIVILEGES.NONE);
    }

    public PrivilegesChangeInChannel(String userId, PRIVILEGES privileges, PRIVILEGES beforePrivileges) {
        super(TYPE.PRIVILEGES_CHANGE_IN_CHANNEL);
        this.userId = Objects.requireNonNull(userId, "userId");
        this.privileges = Objects.requireNonNull(privileges, "privileges");
        this.beforePrivileges = Objects.requireNonNull(beforePrivileges, "beforePrivileges");
    }

    public String getUserId() {
        return userId;
    }

    public PRIVILEGES getPrivileges() {
        return privileges;
    }

    public PRIVILEGES getBeforePrivileges() {
        return beforePrivileges;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivilegesChangeInChannel)) {
            return false;
        }
        PrivilegesChangeInChannel that = (PrivilegesChangeInChannel) other;
        return Objects.equals(userId, that.userId)
                && privileges == that.privileges
                && beforePrivileges == that.beforePrivileges;
    }

    @Override
    public int hashCode() {
        return ((userId.hashCode() * 31) + privileges.hashCode()) * 31 + beforePrivileges.hashCode();
    }

    @Override
    public String toString() {
        return "PrivilegesChangeInChannel(userId=" + userId
                + ", privileges=" + privileges
                + ", beforePrivileges=" + beforePrivileges + ")";
    }
}
