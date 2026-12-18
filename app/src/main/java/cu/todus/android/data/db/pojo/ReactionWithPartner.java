package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import androidx.room.Embedded;
import androidx.room.Relation;
import cu.todus.android.data.db.entity.toDus.Contact;
import cu.todus.android.data.db.entity.toDus.Reaction;
import cu.todus.android.data.db.entity.toDus.User;
import java.util.Objects;

/**
 * Room relation POJO joining a {@link Reaction} with the reacting {@link User} and {@link Contact}.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.ReactionWithPartner
 */
@Immutable
public final class ReactionWithPartner {

    @Embedded
    private final Reaction reaction;

    @Relation(entityColumn = "uid", parentColumn = "userId")
    private final User user;

    @Relation(entityColumn = "uid", parentColumn = "userId")
    private final Contact contact;

    public ReactionWithPartner(Reaction reaction) {
        this(reaction, null, null);
    }

    public ReactionWithPartner(Reaction reaction, User user, Contact contact) {
        this.reaction = Objects.requireNonNull(reaction, "reaction");
        this.user = user;
        this.contact = contact;
    }

    public Reaction getReaction() {
        return reaction;
    }

    public User getUser() {
        return user;
    }

    public Contact getContact() {
        return contact;
    }

    public String getName() {
        if (contact != null && !isBlank(contact.getFName())) {
            return contact.getFName();
        }
        if (user != null && user.getAlias() != null && user.getAlias().length() > 0) {
            return user.getAlias();
        }
        return contact != null ? contact.getPhone() : "~";
    }

    public String getPicture() {
        return user != null ? user.getPhotoUrl() : "";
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
        if (!(other instanceof ReactionWithPartner)) {
            return false;
        }
        ReactionWithPartner that = (ReactionWithPartner) other;
        return Objects.equals(reaction, that.reaction)
                && Objects.equals(user, that.user)
                && Objects.equals(contact, that.contact);
    }

    @Override
    public int hashCode() {
        int result = reaction.hashCode();
        result = 31 * result + (user == null ? 0 : user.hashCode());
        result = 31 * result + (contact == null ? 0 : contact.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "ReactionWithPartner(reaction=" + reaction + ", user=" + user + ", contact=" + contact + ")";
    }
}
