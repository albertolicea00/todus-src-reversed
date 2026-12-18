package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Query projection pairing a message id with its formatted day bucket and creation timestamp.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.MsgWithDate
 */
@Immutable
public final class MsgWithDate {

    private final String msgId;
    private final String day;
    private final long createAt;

    public MsgWithDate(String msgId, String day, long createAt) {
        this.msgId = Objects.requireNonNull(msgId, "msgId");
        this.day = Objects.requireNonNull(day, "day");
        this.createAt = createAt;
    }

    public String getMsgId() {
        return msgId;
    }

    public String getDay() {
        return day;
    }

    public long getCreateAt() {
        return createAt;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MsgWithDate)) {
            return false;
        }
        MsgWithDate that = (MsgWithDate) other;
        return Objects.equals(msgId, that.msgId)
                && Objects.equals(day, that.day)
                && createAt == that.createAt;
    }

    @Override
    public int hashCode() {
        return ((msgId.hashCode() * 31) + day.hashCode()) * 31 + Long.hashCode(createAt);
    }

    @Override
    public String toString() {
        return "MsgWithDate(msgId=" + msgId + ", day=" + day + ", createAt=" + createAt + ")";
    }
}
