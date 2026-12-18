package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.List;
import java.util.Objects;

/**
 * Content notifying that channel publications were deleted (attachment type 25).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.PubDeletedContent
 */
@Immutable
public class PubDeletedContent extends Content {

    private final String chId;
    private final List<String> pubsId;

    public PubDeletedContent(String chId, List<String> pubsId) {
        super(25);
        this.chId = Objects.requireNonNull(chId, "chId");
        this.pubsId = Objects.requireNonNull(pubsId, "pubsId");
    }

    public final String getChId() {
        return chId;
    }

    public final List<String> getPubsId() {
        return pubsId;
    }
}
