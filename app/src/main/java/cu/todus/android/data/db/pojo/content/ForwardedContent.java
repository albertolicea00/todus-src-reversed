package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Marker content for a forwarded message, carrying the original owner (attachment type 14).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.ForwardedContent
 */
@Immutable
public class ForwardedContent extends Content {

    private final String ownerUser;

    public ForwardedContent(String ownerUser) {
        super(14);
        this.ownerUser = Objects.requireNonNull(ownerUser, "ownerUser");
    }

    public final String getOwnerUser() {
        return ownerUser;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return Objects.equals(getClass(), other != null ? other.getClass() : null);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
