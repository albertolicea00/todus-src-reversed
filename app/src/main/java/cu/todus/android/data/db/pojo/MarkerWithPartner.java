package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import androidx.room.Embedded;
import androidx.room.Relation;
import cu.todus.android.data.db.entity.toDus.Contact;
import cu.todus.android.data.db.entity.toDus.MarkerAction;
import cu.todus.android.data.db.entity.toDus.User;
import java.util.Objects;

/**
 * Room relation POJO joining a read/delivery {@link MarkerAction} with the marking user's {@link Contact} and {@link User}.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.MarkerWithPartner
 */
@Immutable
public final class MarkerWithPartner implements UserCommon {

    @Embedded
    private final MarkerAction markerAction;

    @Relation(entityColumn = "uid", parentColumn = MarkerAction.COLUMN_ROOM)
    private final Contact contact;

    @Relation(entityColumn = "uid", parentColumn = MarkerAction.COLUMN_ROOM)
    private final User user;

    public MarkerWithPartner(MarkerAction markerAction) {
        this(markerAction, null, null);
    }

    public MarkerWithPartner(MarkerAction markerAction, Contact contact, User user) {
        this.markerAction = Objects.requireNonNull(markerAction, "markerAction");
        this.contact = contact;
        this.user = user;
    }

    public MarkerAction getMarkerAction() {
        return markerAction;
    }

    public Contact getContact() {
        return contact;
    }

    public User getUser() {
        return user;
    }

    @Override
    public boolean exists() {
        return true;
    }

    @Override
    public String getId() {
        return markerAction.getUid();
    }

    @Override
    public String getName() {
        if (contact != null) {
            String name = contact.getFName();
            if (isBlank(name)) {
                if (user == null) {
                    name = null;
                } else {
                    name = user.getAlias();
                    if (isBlank(name)) {
                        name = "~";
                    }
                }
            }
            if (name != null) {
                return name;
            }
        }
        if (user == null) {
            return "...";
        }
        String alias = user.getAlias();
        return isBlank(alias) ? "~" : alias;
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
        if (!(other instanceof MarkerWithPartner)) {
            return false;
        }
        MarkerWithPartner that = (MarkerWithPartner) other;
        return Objects.equals(markerAction, that.markerAction)
                && Objects.equals(contact, that.contact)
                && Objects.equals(user, that.user);
    }

    @Override
    public int hashCode() {
        int result = markerAction.hashCode();
        result = 31 * result + (contact == null ? 0 : contact.hashCode());
        result = 31 * result + (user == null ? 0 : user.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "MarkerWithPartner(markerAction=" + markerAction
                + ", contact=" + contact
                + ", user=" + user + ")";
    }
}
