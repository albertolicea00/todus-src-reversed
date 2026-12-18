package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Paged list item for a nearby {@link Partner}, with list index and distance.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.NearPartner
 */
@Immutable
public final class NearPartner implements UserCommon {

    private final int index;
    private final double distance;
    private final Partner partner;

    public NearPartner(Partner partner) {
        this(0, 0.0d, partner);
    }

    public NearPartner(int index, double distance, Partner partner) {
        this.index = index;
        this.distance = distance;
        this.partner = Objects.requireNonNull(partner, "partner");
    }

    public int getIndex() {
        return index;
    }

    public double getDistance() {
        return distance;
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
        return partner.getId();
    }

    @Override
    public String getName() {
        return partner.getName();
    }

    @Override
    public String getPicture() {
        return partner.getPicture();
    }

    @Override
    public String getThumbnailPicture() {
        return partner.getThumbnailPicture();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NearPartner)) {
            return false;
        }
        NearPartner that = (NearPartner) other;
        return index == that.index
                && Double.compare(distance, that.distance) == 0
                && Objects.equals(partner, that.partner);
    }

    @Override
    public int hashCode() {
        return ((index * 31) + Double.hashCode(distance)) * 31 + partner.hashCode();
    }

    @Override
    public String toString() {
        return "NearPartner(index=" + index + ", distance=" + distance + ", partner=" + partner + ")";
    }
}
