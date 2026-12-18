package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import androidx.room.Embedded;
import androidx.room.Relation;
import cu.todus.android.data.db.entity.toDus.Contact;
import cu.todus.android.data.db.entity.toDus.Room;
import cu.todus.android.data.db.entity.toDus.Status;
import cu.todus.android.data.db.entity.toDus.User;
import java.util.Objects;

/**
 * Room relation POJO joining a {@link Status} with its creator and replied-to party, each resolved
 * either as a user ({@link User}/{@link Contact}) or as a {@link Room} (channel/group).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.StatusWithPartnersOrRooms
 */
@Immutable
public final class StatusWithPartnersOrRooms {

    @Embedded
    private final Status status;

    @Relation(entityColumn = "uid", parentColumn = Status.COLUMN_CREATOR_ID)
    private final User creatorUser;

    @Relation(entityColumn = "uid", parentColumn = Status.COLUMN_CREATOR_ID)
    private final Contact creatorContact;

    @Relation(entityColumn = "uid", parentColumn = Status.COLUMN_REPLIED_ID)
    private final User repliedUser;

    @Relation(entityColumn = "uid", parentColumn = Status.COLUMN_REPLIED_ID)
    private final Contact repliedContact;

    @Relation(entityColumn = "id", parentColumn = Status.COLUMN_CREATOR_ID)
    private final Room creatorRoom;

    @Relation(entityColumn = "id", parentColumn = Status.COLUMN_REPLIED_ID)
    private final Room repliedRoom;

    public StatusWithPartnersOrRooms(Status status) {
        this(status, null, null, null, null, null, null);
    }

    public StatusWithPartnersOrRooms(
            Status status,
            User creatorUser,
            Contact creatorContact,
            User repliedUser,
            Contact repliedContact,
            Room creatorRoom,
            Room repliedRoom
    ) {
        this.status = Objects.requireNonNull(status, "status");
        this.creatorUser = creatorUser;
        this.creatorContact = creatorContact;
        this.repliedUser = repliedUser;
        this.repliedContact = repliedContact;
        this.creatorRoom = creatorRoom;
        this.repliedRoom = repliedRoom;
    }

    public Status getStatus() {
        return status;
    }

    public String getCreatorId() {
        return status.getCreatorId();
    }

    public String getCreatorToDusId() {
        return creatorUser != null ? creatorUser.getToDusId() : "";
    }

    public String getCreatorName() {
        String name = personName(creatorContact, creatorUser);
        if (!isBlank(name)) {
            return name;
        }
        return creatorRoom != null ? creatorRoom.getOnlyName() : "~";
    }

    public String getCreatorImage() {
        String photo = creatorUser != null ? creatorUser.getPhotoUrl() : "";
        if (!isBlank(photo)) {
            return photo;
        }
        return creatorRoom != null ? creatorRoom.getPicture() : "";
    }

    public String getCreatorThumbnail() {
        String thumbnail = userThumbnail(creatorUser);
        if (!isBlank(thumbnail)) {
            return thumbnail;
        }
        return creatorRoom != null ? creatorRoom.getThumbnail() : "";
    }

    public String getRepliedId() {
        return status.getRepliedId();
    }

    public String getRepliedIdToDusId() {
        return repliedUser != null ? repliedUser.getToDusId() : "";
    }

    public String getRepliedName() {
        String name = personName(repliedContact, repliedUser);
        if (!isBlank(name)) {
            return name;
        }
        return repliedRoom != null ? repliedRoom.getOnlyName() : "";
    }

    public String getRepliedPicture() {
        String photo = repliedUser != null ? repliedUser.getPhotoUrl() : "";
        if (!isBlank(photo)) {
            return photo;
        }
        return repliedRoom != null ? repliedRoom.getPicture() : "";
    }

    public String getRepliedThumbnail() {
        String thumbnail = userThumbnail(repliedUser);
        if (!isBlank(thumbnail)) {
            return thumbnail;
        }
        return repliedRoom != null ? repliedRoom.getThumbnail() : "";
    }

    /** Contact name if non-blank, else user alias if non-blank, else empty string. */
    private static String personName(Contact contact, User user) {
        if (contact != null && !isBlank(contact.getFName())) {
            return contact.getFName();
        }
        if (user != null && !isBlank(user.getAlias())) {
            return user.getAlias();
        }
        return "";
    }

    /** User thumbnail, falling back to the full photo when blank; empty string when no user. */
    private static String userThumbnail(User user) {
        if (user == null) {
            return "";
        }
        String thumbnail = user.getPhotoThumbnail();
        return isBlank(thumbnail) ? user.getPhotoUrl() : thumbnail;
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
        if (!(other instanceof StatusWithPartnersOrRooms)) {
            return false;
        }
        StatusWithPartnersOrRooms that = (StatusWithPartnersOrRooms) other;
        return Objects.equals(status, that.status)
                && Objects.equals(creatorUser, that.creatorUser)
                && Objects.equals(creatorContact, that.creatorContact)
                && Objects.equals(repliedUser, that.repliedUser)
                && Objects.equals(repliedContact, that.repliedContact)
                && Objects.equals(creatorRoom, that.creatorRoom)
                && Objects.equals(repliedRoom, that.repliedRoom);
    }

    @Override
    public int hashCode() {
        int result = status.hashCode();
        result = 31 * result + (creatorUser == null ? 0 : creatorUser.hashCode());
        result = 31 * result + (creatorContact == null ? 0 : creatorContact.hashCode());
        result = 31 * result + (repliedUser == null ? 0 : repliedUser.hashCode());
        result = 31 * result + (repliedContact == null ? 0 : repliedContact.hashCode());
        result = 31 * result + (creatorRoom == null ? 0 : creatorRoom.hashCode());
        result = 31 * result + (repliedRoom == null ? 0 : repliedRoom.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "StatusWithPartnersOrRooms(status=" + status
                + ", creatorUser=" + creatorUser
                + ", creatorContact=" + creatorContact
                + ", repliedUser=" + repliedUser
                + ", repliedContact=" + repliedContact
                + ", creatorRoom=" + creatorRoom
                + ", repliedRoom=" + repliedRoom + ")";
    }
}
