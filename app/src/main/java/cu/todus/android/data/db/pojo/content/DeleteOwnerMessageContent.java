package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Content requesting deletion of one of the owner's own messages (attachment type 29).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.DeleteOwnerMessageContent
 */
@Immutable
public class DeleteOwnerMessageContent extends Content {

    private final String msgId;

    public DeleteOwnerMessageContent(String msgId) {
        super(29);
        this.msgId = Objects.requireNonNull(msgId, "msgId");
    }

    public final String getMsgId() {
        return msgId;
    }
}
