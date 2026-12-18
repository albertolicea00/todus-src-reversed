package cu.todus.android.data.xmpp;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * An administrator of a channel, with role, rights and promotion metadata.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.ChannelAdmin
 */
@StabilityInferred(parameters = 1)
public final class ChannelAdmin {

    private final String id;
    private final String role;
    private final String rights;
    private final String promotedBy;
    private final String promotedAt;

    public ChannelAdmin(String id, String role, String rights, String promotedBy, String promotedAt) {
        this.id = Objects.requireNonNull(id, "id");
        this.role = Objects.requireNonNull(role, "role");
        this.rights = Objects.requireNonNull(rights, "rights");
        this.promotedBy = Objects.requireNonNull(promotedBy, "promotedBy");
        this.promotedAt = Objects.requireNonNull(promotedAt, "promotedAt");
    }

    public String getId() {
        return id;
    }

    public String getRole() {
        return role;
    }

    public String getRights() {
        return rights;
    }

    public String getPromotedBy() {
        return promotedBy;
    }

    public String getPromotedAt() {
        return promotedAt;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelAdmin)) {
            return false;
        }
        ChannelAdmin that = (ChannelAdmin) other;
        return Objects.equals(id, that.id)
                && Objects.equals(role, that.role)
                && Objects.equals(rights, that.rights)
                && Objects.equals(promotedBy, that.promotedBy)
                && Objects.equals(promotedAt, that.promotedAt);
    }

    @Override
    public int hashCode() {
        return (((((((id.hashCode() * 31) + role.hashCode()) * 31) + rights.hashCode()) * 31)
                + promotedBy.hashCode()) * 31) + promotedAt.hashCode();
    }

    @Override
    public String toString() {
        return "ChannelAdmin(id=" + id
                + ", role=" + role
                + ", rights=" + rights
                + ", promotedBy=" + promotedBy
                + ", promotedAt=" + promotedAt + ")";
    }
}
