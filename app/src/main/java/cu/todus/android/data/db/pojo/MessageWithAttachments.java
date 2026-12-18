package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import androidx.room.Embedded;
import androidx.room.Relation;
import cu.todus.android.data.db.entity.toDus.Attachment;
import cu.todus.android.data.db.entity.toDus.Message;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Room relation POJO joining a {@link Message} with its {@link Attachment} rows.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.MessageWithAttachments
 */
@Immutable
public final class MessageWithAttachments {

    @Embedded
    private final Message message;

    @Relation(entityColumn = "msg", parentColumn = "id")
    private final List<Attachment> attachments;

    public MessageWithAttachments(Message message) {
        this(message, Collections.emptyList());
    }

    public MessageWithAttachments(Message message, List<Attachment> attachments) {
        this.message = Objects.requireNonNull(message, "message");
        this.attachments = Objects.requireNonNull(attachments, "attachments");
    }

    public Message getMessage() {
        return message;
    }

    public List<Attachment> getAttachments() {
        return attachments;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageWithAttachments)) {
            return false;
        }
        MessageWithAttachments that = (MessageWithAttachments) other;
        return Objects.equals(message, that.message) && Objects.equals(attachments, that.attachments);
    }

    @Override
    public int hashCode() {
        return message.hashCode() * 31 + attachments.hashCode();
    }

    @Override
    public String toString() {
        return "MessageWithAttachments(message=" + message + ", attachments=" + attachments + ")";
    }
}
