package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Date;
import java.util.Objects;

/**
 * Content carrying a reaction applied to a message entity (attachment type 23).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.ReactionContent
 */
@Immutable
public class ReactionContent extends Content {

    private final String entity;
    private final String reactionContent;
    private final long createdAt;

    public ReactionContent(String entity, String reactionContent) {
        this(entity, reactionContent, new Date().getTime());
    }

    public ReactionContent(String entity, String reactionContent, long createdAt) {
        super(23);
        this.entity = Objects.requireNonNull(entity, "entity");
        this.reactionContent = Objects.requireNonNull(reactionContent, "reactionContent");
        this.createdAt = createdAt;
    }

    public final String getEntity() {
        return entity;
    }

    public final String getReactionContent() {
        return reactionContent;
    }

    public final long getCreatedAt() {
        return createdAt;
    }
}
