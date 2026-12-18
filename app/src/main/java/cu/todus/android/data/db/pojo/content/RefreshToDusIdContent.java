package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Content notifying that a user's toDus id changed (attachment type 28).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.RefreshToDusIdContent
 */
@Immutable
public class RefreshToDusIdContent extends Content {

    private final String userId;
    private final String toDusId;

    public RefreshToDusIdContent(String userId, String toDusId) {
        super(28);
        this.userId = Objects.requireNonNull(userId, "userId");
        this.toDusId = Objects.requireNonNull(toDusId, "toDusId");
    }

    public final String getUserId() {
        return userId;
    }

    public final String getToDusId() {
        return toDusId;
    }
}
