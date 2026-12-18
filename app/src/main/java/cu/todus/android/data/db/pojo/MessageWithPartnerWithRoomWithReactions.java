package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import androidx.room.Embedded;
import androidx.room.Relation;
import cu.todus.android.data.db.entity.toDus.Attachment;
import cu.todus.android.data.db.entity.toDus.Contact;
import cu.todus.android.data.db.entity.toDus.Message;
import cu.todus.android.data.db.entity.toDus.Reaction;
import cu.todus.android.data.db.entity.toDus.Room;
import cu.todus.android.data.db.entity.toDus.User;
import cu.todus.android.utils.TextUtilsKt;
import cu.todus.android.xmpp.XMPPUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Room relation POJO joining a {@link Message} with its sender ({@link User}/{@link Contact}),
 * the containing {@link Room}, {@link Attachment} rows and {@link Reaction} rows.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.MessageWithPartnerWithRoomWithReactions
 */
@Immutable
public final class MessageWithPartnerWithRoomWithReactions {

    @Embedded
    private final Message message;

    @Relation(entityColumn = "uid", parentColumn = Message.COLUMN_USER_SENDER)
    private final User senderUser;

    @Relation(entityColumn = "uid", parentColumn = Message.COLUMN_USER_SENDER)
    private final Contact senderContact;

    @Relation(entityColumn = "msg", parentColumn = "id")
    private final List<Attachment> attachments;

    @Relation(entityColumn = "id", parentColumn = "roomId")
    private final Room senderRoom;

    @Relation(entityColumn = Reaction.COLUMN_ENTITY, parentColumn = "id")
    private final List<Reaction> reactions;

    public MessageWithPartnerWithRoomWithReactions(Message message) {
        this(message, null, null, Collections.emptyList(), null, Collections.emptyList());
    }

    public MessageWithPartnerWithRoomWithReactions(
            Message message,
            User senderUser,
            Contact senderContact,
            List<Attachment> attachments,
            Room senderRoom,
            List<Reaction> reactions
    ) {
        this.message = Objects.requireNonNull(message, "message");
        this.senderUser = senderUser;
        this.senderContact = senderContact;
        this.attachments = Objects.requireNonNull(attachments, "attachments");
        this.senderRoom = senderRoom;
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

    public Room getSenderRoom() {
        return senderRoom;
    }

    public List<Reaction> getReactions() {
        return reactions;
    }

    /** Diff key: message id + SHA-256 of the attachment states + message content. */
    public String getId() {
        List<Integer> states = new ArrayList<>(attachments.size());
        for (Attachment attachment : attachments) {
            states.add(attachment.getState());
        }
        return message.getId() + TextUtilsKt.get256Hash(states) + message.getContent();
    }

    public String getRoomName() {
        XMPPUtils xmppUtils = XMPPUtils.INSTANCE;
        String roomId = message.getRoomId();
        if (xmppUtils.isMUC(roomId) || xmppUtils.isChannel(roomId) || xmppUtils.isCard(roomId)) {
            return senderRoom != null ? senderRoom.getOnlyName() : "";
        }
        if (senderContact != null) {
            return senderContact.getFName();
        }
        return senderUser != null ? senderUser.getAlias() : "";
    }

    public String getSenderAlias() {
        if (senderContact != null) {
            return senderContact.getFName();
        }
        if (senderUser != null) {
            return senderUser.getAlias();
        }
        String onlyName = senderRoom != null ? senderRoom.getOnlyName() : null;
        return onlyName == null ? "..." : onlyName;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageWithPartnerWithRoomWithReactions)) {
            return false;
        }
        MessageWithPartnerWithRoomWithReactions that = (MessageWithPartnerWithRoomWithReactions) other;
        return Objects.equals(message, that.message)
                && Objects.equals(senderUser, that.senderUser)
                && Objects.equals(senderContact, that.senderContact)
                && Objects.equals(attachments, that.attachments)
                && Objects.equals(senderRoom, that.senderRoom)
                && Objects.equals(reactions, that.reactions);
    }

    @Override
    public int hashCode() {
        int result = message.hashCode();
        result = 31 * result + (senderUser == null ? 0 : senderUser.hashCode());
        result = 31 * result + (senderContact == null ? 0 : senderContact.hashCode());
        result = 31 * result + attachments.hashCode();
        result = 31 * result + (senderRoom == null ? 0 : senderRoom.hashCode());
        result = 31 * result + reactions.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return "MessageWithPartnerWithRoomWithReactions(message=" + message
                + ", senderUser=" + senderUser
                + ", senderContact=" + senderContact
                + ", attachments=" + attachments
                + ", senderRoom=" + senderRoom
                + ", reactions=" + reactions + ")";
    }
}
