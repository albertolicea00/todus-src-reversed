package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import cu.todus.android.data.db.entity.toDus.UserRoomJoin;
import java.util.Objects;

/**
 * Paged list item for a channel subscriber: list index, membership row and resolved {@link Partner}.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.ChannelSubscriber
 */
@Immutable
public final class ChannelSubscriber implements UserCommon {

    private final int index;
    private final UserRoomJoin userRoomJoin;
    private final Partner partner;

    public ChannelSubscriber(UserRoomJoin userRoomJoin, Partner partner) {
        this(0, userRoomJoin, partner);
    }

    public ChannelSubscriber(int index, UserRoomJoin userRoomJoin, Partner partner) {
        this.index = index;
        this.userRoomJoin = Objects.requireNonNull(userRoomJoin, "userRoomJoin");
        this.partner = Objects.requireNonNull(partner, "partner");
    }

    public int getIndex() {
        return index;
    }

    public UserRoomJoin getUserRoomJoin() {
        return userRoomJoin;
    }

    public Partner getPartner() {
        return partner;
    }

    @Override
    public boolean exists() {
        return true;
    }

    @Override
    public String getId() {
        return partner.getUser().getUid();
    }

    @Override
    public String getName() {
        if (partner.getContact() != null && !isBlank(partner.getContact().getFName())) {
            return partner.getContact().getFName();
        }
        if (partner.getUser().getAlias().length() > 0) {
            return partner.getUser().getAlias();
        }
        return partner.getContact() != null ? partner.getContact().getPhone() : "~";
    }

    @Override
    public String getPicture() {
        return partner.getUser().getPhotoUrl();
    }

    @Override
    public String getThumbnailPicture() {
        String thumbnail = partner.getUser().getPhotoThumbnail();
        return isBlank(thumbnail) ? partner.getUser().getPhotoUrl() : thumbnail;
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
        if (!(other instanceof ChannelSubscriber)) {
            return false;
        }
        ChannelSubscriber that = (ChannelSubscriber) other;
        return index == that.index
                && Objects.equals(userRoomJoin, that.userRoomJoin)
                && Objects.equals(partner, that.partner);
    }

    @Override
    public int hashCode() {
        return ((index * 31) + userRoomJoin.hashCode()) * 31 + partner.hashCode();
    }

    @Override
    public String toString() {
        return "ChannelSubscriber(index=" + index
                + ", userRoomJoin=" + userRoomJoin
                + ", partner=" + partner + ")";
    }
}
