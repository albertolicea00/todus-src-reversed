package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Paged list item for a followed/follower {@link Partner}, with list index and an "unknown user" flag.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.FollowPartner
 */
@Immutable
public final class FollowPartner implements UserCommon {

    private final int index;
    private final Partner partner;
    private final boolean unknown;

    public FollowPartner(Partner partner) {
        this(0, partner, false);
    }

    public FollowPartner(int index, Partner partner, boolean unknown) {
        this.index = index;
        this.partner = Objects.requireNonNull(partner, "partner");
        this.unknown = unknown;
    }

    public int getIndex() {
        return index;
    }

    public Partner getPartner() {
        return partner;
    }

    public boolean getUnknown() {
        return unknown;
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

    public String getToDusId() {
        return partner.getUser().getToDusId();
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
        if (!(other instanceof FollowPartner)) {
            return false;
        }
        FollowPartner that = (FollowPartner) other;
        return index == that.index
                && Objects.equals(partner, that.partner)
                && unknown == that.unknown;
    }

    @Override
    public int hashCode() {
        return ((index * 31) + partner.hashCode()) * 31 + Boolean.hashCode(unknown);
    }

    @Override
    public String toString() {
        return "FollowPartner(index=" + index + ", partner=" + partner + ", unknown=" + unknown + ")";
    }
}
