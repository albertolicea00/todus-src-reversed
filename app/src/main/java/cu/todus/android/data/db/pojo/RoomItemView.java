package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import androidx.room.Embedded;
import androidx.room.Relation;
import cu.todus.android.data.db.entity.toDus.Contact;
import cu.todus.android.data.db.entity.toDus.Message;
import cu.todus.android.data.db.entity.toDus.Room;
import cu.todus.android.data.db.entity.toDus.User;
import cu.todus.android.utils.DateFormatter;
import java.util.Date;
import java.util.Objects;

/**
 * Room relation POJO backing a chat-list row: the {@link Room}, its last message (with sender and
 * reactions), and, for 1:1 rooms, the peer {@link User} and {@link Contact}.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.RoomItemView
 */
@Immutable
public final class RoomItemView {

    @Embedded
    private final Room room;

    @Relation(entity = Message.class, entityColumn = "id", parentColumn = Room.COLUMN_LAST_MSG)
    private final MessageWithPartnerWithReactions lastMessage;

    @Relation(entityColumn = "uid", parentColumn = "id")
    private final User roomUser;

    @Relation(entityColumn = "uid", parentColumn = "id")
    private final Contact contact;

    public RoomItemView(Room room) {
        this(room, null, null, null);
    }

    public RoomItemView(
            Room room,
            MessageWithPartnerWithReactions lastMessage,
            User roomUser,
            Contact contact
    ) {
        this.room = Objects.requireNonNull(room, "room");
        this.lastMessage = lastMessage;
        this.roomUser = roomUser;
        this.contact = contact;
    }

    public Room getRoom() {
        return room;
    }

    public MessageWithPartnerWithReactions getLastMessage() {
        return lastMessage;
    }

    public User getRoomUser() {
        return roomUser;
    }

    public Contact getContact() {
        return contact;
    }

    public String getId() {
        return room.getId();
    }

    /** Diff key for list rendering: room id + last message id/state/attachment count. */
    public String getIdOnList() {
        return room.getId() + getLastMsgId();
    }

    private String getLastMsgId() {
        String id = lastMessage != null ? lastMessage.getMessage().getId() : "";
        Object state = lastMessage != null ? (Object) lastMessage.getMessage().getState() : "";
        Integer attachmentCount = lastMessage != null ? lastMessage.getAttachments().size() : null;
        return id + state + attachmentCount;
    }

    public CharSequence getLastUpdate() {
        return lastMessage != null
                ? DateFormatter.INSTANCE.prettyFormatter(new Date(room.getLastUpdate()))
                : "";
    }

    public String getName() {
        if (room.getType() != 0) {
            return room.getOnlyName();
        }
        if (contact != null) {
            return contact.getFName();
        }
        return roomUser != null ? roomUser.getAlias() : room.getOnlyName();
    }

    public String getPhoto() {
        if (room.getType() != 0) {
            return room.getPicture();
        }
        return roomUser != null ? roomUser.getPhotoUrl() : "";
    }

    public String getThumbnail() {
        if (room.getType() != 0) {
            String thumbnail = room.getThumbnail();
            return isBlank(thumbnail) ? room.getPicture() : thumbnail;
        }
        String userThumbnail;
        if (roomUser == null) {
            userThumbnail = "";
        } else {
            userThumbnail = roomUser.getPhotoThumbnail();
            if (isBlank(userThumbnail)) {
                userThumbnail = roomUser.getPhotoUrl();
            }
        }
        if (!isBlank(userThumbnail)) {
            return userThumbnail;
        }
        String thumbnail = room.getThumbnail();
        return isBlank(thumbnail) ? room.getPicture() : thumbnail;
    }

    public String getVersion() {
        if (room.getType() != 0) {
            return room.getVersion();
        }
        return roomUser != null ? String.valueOf(roomUser.getVersion()) : room.getName();
    }

    /** Kotlin {@code CharSequence.isBlank()} semantics. */
    private static boolean isBlank(CharSequence value) {
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (!Character.isWhitespace(c) && !Character.isSpaceChar(c)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomItemView)) {
            return false;
        }
        RoomItemView that = (RoomItemView) other;
        return Objects.equals(room, that.room)
                && Objects.equals(lastMessage, that.lastMessage)
                && Objects.equals(roomUser, that.roomUser)
                && Objects.equals(contact, that.contact);
    }

    @Override
    public int hashCode() {
        int result = room.hashCode();
        result = 31 * result + (lastMessage == null ? 0 : lastMessage.hashCode());
        result = 31 * result + (roomUser == null ? 0 : roomUser.hashCode());
        result = 31 * result + (contact == null ? 0 : contact.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "RoomItemView(room=" + room
                + ", lastMessage=" + lastMessage
                + ", roomUser=" + roomUser
                + ", contact=" + contact + ")";
    }
}
