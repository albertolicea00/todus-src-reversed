package cu.todus.android.data.db.pojo.messageentity;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Message entity for a hyperlink span (type {@link MessageEntity#TYPE_LINK}); {@code o}/{@code l}/{@code u}
 * are the wire names for offset, length and URL.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.messageentity.MentionLink
 */
@Immutable
public final class MentionLink extends MessageEntity {

    private final int o;
    private final int l;
    private final String u;

    public MentionLink() {
        this(0, 0, null);
    }

    public MentionLink(int o, int l, String u) {
        super(TYPE_LINK, o, l, u);
        this.o = o;
        this.l = l;
        this.u = u;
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
        if (!(other instanceof MentionLink)) {
            return false;
        }
        MentionLink that = (MentionLink) other;
        return o == that.o && l == that.l && Objects.equals(u, that.u);
    }

    @Override
    public int hashCode() {
        return (((o * 31) + l) * 31) + (u == null ? 0 : u.hashCode());
    }

    @Override
    public String toString() {
        return "MentionLink(o=" + o + ", l=" + l + ", u=" + u + ")";
    }
}
