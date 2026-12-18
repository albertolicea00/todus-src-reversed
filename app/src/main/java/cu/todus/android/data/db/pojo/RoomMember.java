package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import androidx.room.Embedded;
import androidx.room.Relation;
import cu.todus.android.data.db.entity.toDus.Contact;
import cu.todus.android.data.db.entity.toDus.User;
import cu.todus.android.data.db.entity.toDus.UserRoomJoin;
import java.util.Objects;

/**
 * Room relation POJO joining a {@link UserRoomJoin} membership row with the member's {@link User} and {@link Contact}.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.RoomMember
 */
@Immutable
public final class RoomMember implements UserCommon {

    @Embedded
    private final UserRoomJoin userRoomJoin;

    @Relation(entityColumn = "uid", parentColumn = "userId")
    private final User user;

    @Relation(entityColumn = "uid", parentColumn = "userId")
    private final Contact contact;

    public RoomMember(UserRoomJoin userRoomJoin) {
        this(userRoomJoin, null, null);
    }

    public RoomMember(UserRoomJoin userRoomJoin, User user, Contact contact) {
        this.userRoomJoin = Objects.requireNonNull(userRoomJoin, "userRoomJoin");
        this.user = user;
        this.contact = contact;
    }

    public UserRoomJoin getUserRoomJoin() {
        return userRoomJoin;
    }

    public User getUser() {
        return user;
    }

    public Contact getContact() {
        return contact;
    }

    @Override
    public boolean exists() {
        return user != null;
    }

    @Override
    public String getId() {
        return userRoomJoin.getUserId();
    }

    @Override
    public String getName() {
        if (contact != null && !isBlank(contact.getFName())) {
            return contact.getFName();
        }
        if (user != null && !isBlank(user.getAlias())) {
            return user.getAlias();
        }
        return contact != null ? contact.getPhone() : "~";
    }

    @Override
    public String getPicture() {
        return user != null ? user.getPhotoUrl() : "";
    }

    @Override
    public String getThumbnailPicture() {
        if (user != null) {
            String thumbnail = user.getPhotoThumbnail();
            return isBlank(thumbnail) ? user.getPhotoUrl() : thumbnail;
        }
        return "";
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
        if (!(other instanceof RoomMember)) {
            return false;
        }
        RoomMember that = (RoomMember) other;
        return Objects.equals(userRoomJoin, that.userRoomJoin)
                && Objects.equals(user, that.user)
                && Objects.equals(contact, that.contact);
    }

    @Override
    public int hashCode() {
        int result = userRoomJoin.hashCode();
        result = 31 * result + (user == null ? 0 : user.hashCode());
        result = 31 * result + (contact == null ? 0 : contact.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "RoomMember(userRoomJoin=" + userRoomJoin + ", user=" + user + ", contact=" + contact + ")";
    }
}
