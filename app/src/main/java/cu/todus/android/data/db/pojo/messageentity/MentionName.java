package cu.todus.android.data.db.pojo.messageentity;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Message entity for a user mention span (type {@link MessageEntity#TYPE_MENTION_NAME}); {@code o}/{@code l}/{@code u}
 * are the wire names for offset, length and URL.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.messageentity.MentionName
 */
@Immutable
public final class MentionName extends MessageEntity {

    private final String userId;
    private final String toDusId;
    private final int o;
    private final int l;
    private final String u;

    public MentionName(String userId) {
        this(userId, null, 0, 0, null);
    }

    public MentionName(String userId, String toDusId, int o, int l, String u) {
        super(TYPE_MENTION_NAME, o, l, u);
        this.userId = Objects.requireNonNull(userId, "userId");
        this.toDusId = toDusId;
        this.o = o;
        this.l = l;
        this.u = u;
    }

    public String getUserId() {
        return userId;
    }

    public String getToDusId() {
        return toDusId;
    }

    public int getO() {
        return o;
    }

    public int getL() {
        return l;
    }

    public String getU() {
        return u;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MentionName)) {
            return false;
        }
        MentionName that = (MentionName) other;
        return Objects.equals(userId, that.userId)
                && Objects.equals(toDusId, that.toDusId)
                && o == that.o
                && l == that.l
                && Objects.equals(u, that.u);
    }

    @Override
    public int hashCode() {
        int result = userId.hashCode();
        result = (result * 31) + (toDusId == null ? 0 : toDusId.hashCode());
        result = (result * 31) + o;
        result = (result * 31) + l;
        return (result * 31) + (u != null ? u.hashCode() : 0);
    }

    @Override
    public String toString() {
        return "MentionName(userId=" + userId
                + ", toDusId=" + toDusId
                + ", o=" + o
                + ", l=" + l
                + ", u=" + u + ")";
    }
}
