package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import androidx.room.Embedded;
import androidx.room.Relation;
import cu.todus.android.data.db.entity.toDus.Contact;
import cu.todus.android.data.db.entity.toDus.User;
import java.util.Objects;

/**
 * Room relation POJO joining an address-book {@link Contact} with its toDus {@link User}, if registered.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.Friend
 */
@Immutable
public final class Friend implements UserCommon {

    @Embedded
    private final Contact contact;

    @Relation(entityColumn = "username", parentColumn = "phone")
    private final User user;

    public Friend(Contact contact) {
        this(contact, null);
    }

    public Friend(Contact contact, User user) {
        this.contact = Objects.requireNonNull(contact, "contact");
        this.user = user;
    }

    public Contact getContact() {
        return contact;
    }

    public User getUser() {
        return user;
    }

    @Override
    public boolean exists() {
        return user != null;
    }

    @Override
    public String getId() {
        return contact.getUid();
    }

    @Override
    public String getName() {
        String fName = contact.getFName();
        if (!isBlank(fName)) {
            return fName;
        }
        if (user != null) {
            String alias = user.getAlias();
            return isBlank(alias) ? contact.getPhone() : alias;
        }
        return contact.getPhone();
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
        if (!(other instanceof Friend)) {
            return false;
        }
        Friend that = (Friend) other;
        return Objects.equals(contact, that.contact) && Objects.equals(user, that.user);
    }

    @Override
    public int hashCode() {
        return contact.hashCode() * 31 + (user == null ? 0 : user.hashCode());
    }

    @Override
    public String toString() {
        return "Friend(contact=" + contact + ", user=" + user + ")";
    }
}
