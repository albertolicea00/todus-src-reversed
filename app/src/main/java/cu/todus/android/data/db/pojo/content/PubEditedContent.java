package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Content notifying that a channel publication was edited (attachment type 24).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.PubEditedContent
 */
@Immutable
public class PubEditedContent extends Content {

    private final String pubId;
    private final String chId;

    public PubEditedContent(String pubId, String chId) {
        super(24);
        this.pubId = Objects.requireNonNull(pubId, "pubId");
        this.chId = Objects.requireNonNull(chId, "chId");
    }

    public final String getPubId() {
        return pubId;
    }

    public final String getChId() {
        return chId;
    }
}
