package cu.todus.android.data.db.pojo.info;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Base class for structured payloads of informational (system) chat messages, discriminated by {@link TYPE}.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.info.MessagePayload
 */
@Immutable
public abstract class MessagePayload {

    /** Discriminator for the concrete payload subclass. */
    public enum TYPE {
        PRIVILEGES_CHANGE_IN_GROUP,
        PRIVILEGES_CHANGE_IN_CHANNEL,
        CONFIG_CHANGE_IN_GROUP,
        CONFIG_CHANGE_IN_CHANNEL,
        DESTROY_GROUP,
        DATE_PAYLOAD,
        ROOM_BANNER_PAYLOAD
    }

    private final TYPE type;

    public MessagePayload(TYPE type) {
        this.type = Objects.requireNonNull(type, "type");
    }

    public final TYPE getType() {
        return type;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MessagePayload) && type == ((MessagePayload) other).type;
    }

    @Override
    public int hashCode() {
        return type.hashCode();
    }
}
