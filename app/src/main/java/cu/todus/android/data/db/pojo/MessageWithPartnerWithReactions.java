package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import androidx.room.Embedded;
import androidx.room.Relation;
import cu.todus.android.data.db.entity.toDus.Attachment;
import cu.todus.android.data.db.entity.toDus.Contact;
import cu.todus.android.data.db.entity.toDus.Message;
import cu.todus.android.data.db.entity.toDus.Reaction;
import cu.todus.android.data.db.entity.toDus.User;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Room relation POJO joining a {@link Message} with its sender ({@link User}/{@link Contact}),
 * {@link Attachment} rows and {@link Reaction} rows.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.MessageWithPartnerWithReactions
 */
@Immutable
public final class MessageWithPartnerWithReactions {

    @Embedded
    private final Message message;

    @Relation(entityColumn = "uid", parentColumn = Message.COLUMN_USER_SENDER)
    private final User senderUser;

    @Relation(entityColumn = "uid", parentColumn = Message.COLUMN_USER_SENDER)
    private final Contact senderContact;

    @Relation(entityColumn = "msg", parentColumn = "id")
    private final List<Attachment> attachments;

    @Relation(entityColumn = Reaction.COLUMN_ENTITY, parentColumn = "id")
    private final List<Reaction> reactions;

    public MessageWithPartnerWithReactions(Message message) {
        this(message, null, null, Collections.emptyList(), Collections.emptyList());
    }

    public MessageWithPartnerWithReactions(
            Message message,
            User senderUser,
            Contact senderContact,
            List<Attachment> attachments,
            List<Reaction> reactions
    ) {
        this.message = Objects.requireNonNull(message, "message");
        this.senderUser = senderUser;
        this.senderContact = senderContact;
        this.attachments = Objects.requireNonNull(attachments, "attachments");
        this.reactions = Objects.requireNonNull(reactions, "reactions");
    }

    public Message getMessage() {
        return message;
    }

    public User getSenderUser() {
        return senderUser;
    }

    public Contact getSenderContact() {
        return senderContact;
    }

    public List<Attachment> getAttachments() {
        return attachments;
    }

    public List<Reaction> getReactions() {
        return reactions;
    }

    public boolean available() {
        return message.available();
    }

    public boolean editable(String ownerId) {
        Objects.requireNonNull(ownerId, "ownerId");
        return available() && Objects.equals(message.getUserSender(), ownerId);
    }

    /** Diff key: message id + attachment count + state + hash of reaction contents. */
    public String getId() {
        List<String> reactionContents = new ArrayList<>(reactions.size());
        for (Reaction reaction : reactions) {
            reactionContents.add(reaction.getReactionContent());
        }
        return message.getId() + attachments.size() + message.getState() + reactionContents.hashCode();
    }

    public String getSenderAlias() {
        if (senderContact != null) {
            return senderContact.getFName();
        }
        return senderUser != null ? senderUser.getAlias() : "...";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageWithPartnerWithReactions)) {
            return false;
        }
        MessageWithPartnerWithReactions that = (MessageWithPartnerWithReactions) other;
        return Objects.equals(message, that.message)
                && Objects.equals(senderUser, that.senderUser)
                && Objects.equals(senderContact, that.senderContact)
                && Objects.equals(attachments, that.attachments)
                && Objects.equals(reactions, that.reactions);
    }

    @Override
    public int hashCode() {
        int result = message.hashCode();
        result = 31 * result + (senderUser == null ? 0 : senderUser.hashCode());
        result = 31 * result + (senderContact == null ? 0 : senderContact.hashCode());
        result = 31 * result + attachments.hashCode();
        result = 31 * result + reactions.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return "MessageWithPartnerWithReactions(message=" + message
                + ", senderUser=" + senderUser
                + ", senderContact=" + senderContact
                + ", attachments=" + attachments
                + ", reactions=" + reactions + ")";
    }
}
