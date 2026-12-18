package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Paged list item wrapping a {@link StatusWithPartnersOrRooms} with its list index.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.StatusForPagination
 */
@Immutable
public final class StatusForPagination {

    private final int index;
    private final StatusWithPartnersOrRooms status;

    public StatusForPagination(StatusWithPartnersOrRooms status) {
        this(0, status);
    }

    public StatusForPagination(int index, StatusWithPartnersOrRooms status) {
        this.index = index;
        this.status = Objects.requireNonNull(status, "status");
    }

    public int getIndex() {
        return index;
    }

    public StatusWithPartnersOrRooms getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatusForPagination)) {
            return false;
        }
        StatusForPagination that = (StatusForPagination) other;
        return index == that.index && Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return index * 31 + status.hashCode();
    }

    @Override
    public String toString() {
        return "StatusForPagination(index=" + index + ", status=" + status + ")";
    }
}
