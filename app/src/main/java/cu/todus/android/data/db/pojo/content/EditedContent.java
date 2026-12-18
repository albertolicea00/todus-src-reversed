package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Marker content for a message that was edited (attachment type 15).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.EditedContent
 */
@Immutable
public class EditedContent extends Content {

    public EditedContent() {
        super(15);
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
