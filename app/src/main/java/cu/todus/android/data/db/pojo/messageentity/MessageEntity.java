package cu.todus.android.data.db.pojo.messageentity;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Abstract base for a rich-text span inside a message body (mention or link), located by
 * offset/length and tagged with a type id.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.messageentity.MessageEntity
 */
@Immutable
public abstract class MessageEntity {

    public static final int TYPE_MENTION_NAME = 1;
    public static final int TYPE_LINK = 2;

    private final int type;
    private final int offset;
    private final int length;
    private final String url;

    public MessageEntity(int type) {
        this(type, 0, 0, null);
    }

    public MessageEntity(int type, int offset, int length, String url) {
        this.type = type;
        this.offset = offset;
        this.length = length;
        this.url = url;
    }

    public final int getType() {
        return type;
    }

    public final int getOffset() {
        return offset;
    }

    public final int getLength() {
        return length;
    }

    public final String getUrl() {
        return url;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageEntity)) {
            return false;
        }
        MessageEntity that = (MessageEntity) other;
        return type == that.type
                && offset == that.offset
                && length == that.length
                && Objects.equals(url, that.url);
    }

    @Override
    public int hashCode() {
        return (((((type * 31) + offset) * 31) + length) * 31) + (url != null ? url.hashCode() : 0);
    }

    @Override
    public String toString() {
        return "MessageEntity(type=" + type
                + ", offset=" + offset
                + ", length=" + length
                + ", url=" + url + ")";
    }
}
