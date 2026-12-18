package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Mutable content announcing the existence (or deletion) of a status (attachment type 22).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.StatusExistenceContent
 */
@Immutable
public class StatusExistenceContent extends Content {

    private String statusId;
    private long createAt;
    private int isDelete;

    public StatusExistenceContent(String statusId, long createAt, int isDelete) {
        super(22);
        this.statusId = Objects.requireNonNull(statusId, "statusId");
        this.createAt = createAt;
        this.isDelete = isDelete;
    }

    public final String getStatusId() {
        return statusId;
    }

    public final void setStatusId(String statusId) {
        this.statusId = Objects.requireNonNull(statusId, "<set-?>");
    }

    public final long getCreateAt() {
        return createAt;
    }

    public final void setCreateAt(long createAt) {
        this.createAt = createAt;
    }

    public final int isDelete() {
        return isDelete;
    }

    public final void setDelete(int isDelete) {
        this.isDelete = isDelete;
    }
}
