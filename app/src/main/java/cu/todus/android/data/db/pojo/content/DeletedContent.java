package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Marker content for a message that was deleted (attachment type 16).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.DeletedContent
 */
@Immutable
public class DeletedContent extends Content {

    public DeletedContent() {
        super(16);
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
