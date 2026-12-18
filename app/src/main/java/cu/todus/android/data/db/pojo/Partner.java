package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import androidx.room.Embedded;
import androidx.room.Relation;
import cu.todus.android.data.db.entity.toDus.Contact;
import cu.todus.android.data.db.entity.toDus.Room;
import cu.todus.android.data.db.entity.toDus.User;
import java.util.Objects;

/**
 * Room relation POJO joining a {@link User} with its optional address-book {@link Contact} and 1:1 {@link Room}.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.Partner
 */
@Immutable
public final class Partner implements UserCommon {

    @Embedded
    private final User user;

    @Relation(entityColumn = "phone", parentColumn = "username")
    private final Contact contact;

    @Relation(entityColumn = "id", parentColumn = "uid")
    private final Room room;

    public Partner(User user) {
        this(user, null, null);
    }

    public Partner(User user, Contact contact, Room room) {
        this.user = Objects.requireNonNull(user, "user");
        this.contact = contact;
        this.room = room;
    }

    public User getUser() {
        return user;
    }

    public Contact getContact() {
        return contact;
    }

    public Room getRoom() {
        return room;
    }

    @Override
    public boolean exists() {
        return true;
    }

    @Override
    public String getId() {
        return user.getUid();
    }

    @Override
    public String getName() {
        if (contact != null) {
            String name = contact.getFName();
            if (isBlank(name)) {
                name = user.getAlias();
                if (isBlank(name)) {
                    name = "~";
                }
            }
            return name;
        }
        String alias = user.getAlias();
        return isBlank(alias) ? "~" : alias;
    }

    public String getBio() {
        return user.getDescription();
    }

    @Override
    public String getPicture() {
        return user.getPhotoUrl();
    }

    @Override
    public String getThumbnailPicture() {
        String thumbnail = user.getPhotoThumbnail();
        return isBlank(thumbnail) ? user.getPhotoUrl() : thumbnail;
    }

    public boolean hasContact() {
        return contact != null;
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
        if (!(other instanceof Partner)) {
            return false;
        }
        Partner that = (Partner) other;
        return Objects.equals(user, that.user)
                && Objects.equals(contact, that.contact)
                && Objects.equals(room, that.room);
    }

    @Override
    public int hashCode() {
        int result = user.hashCode();
        result = 31 * result + (contact == null ? 0 : contact.hashCode());
        result = 31 * result + (room == null ? 0 : room.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "Partner(user=" + user + ", contact=" + contact + ", room=" + room + ")";
    }
}
