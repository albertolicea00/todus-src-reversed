package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Content describing a shared map location with its thumbnail (attachment type 10).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.LocationContent
 */
@Immutable
public class LocationContent extends Content {

    private final double lat;
    private final double lon;
    private final double zoom;
    private final String thumbnail;

    public LocationContent() {
        this(0.0d, 0.0d, 0.0d, "");
    }

    public LocationContent(double lat, double lon, double zoom, String thumbnail) {
        super(10);
        this.lat = lat;
        this.lon = lon;
        this.zoom = zoom;
        this.thumbnail = Objects.requireNonNull(thumbnail, "thumbnail");
    }

    public final double getLat() {
        return lat;
    }

    public final double getLon() {
        return lon;
    }

    public final double getZoom() {
        return zoom;
    }

    public final String getThumbnail() {
        return thumbnail;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return Objects.equals(getClass(), other != null ? other.getClass() : null);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
