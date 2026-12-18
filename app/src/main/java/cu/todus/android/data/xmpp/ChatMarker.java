package cu.todus.android.data.xmpp;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * A chat marker (XEP-0333 style receipt) for a message: message id, sender and marker type.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.ChatMarker
 */
@Immutable
public final class ChatMarker {

    /**
     * Kind of chat marker.
     */
    public enum TYPE {
        RECEIVED,
        DISPLAYED,
        MARKABLE,
        ACKNOWLEDGED
    }

    private final String msg;
    private final String sender;
    private final TYPE type;

    public ChatMarker(String msg, String sender, TYPE type) {
        this.msg = Objects.requireNonNull(msg, "msg");
        this.sender = Objects.requireNonNull(sender, "sender");
        this.type = Objects.requireNonNull(type, "type");
    }

    public String getMsg() {
        return msg;
    }

    public String getSender() {
        return sender;
    }

    public TYPE getType() {
        return type;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMarker)) {
            return false;
        }
        ChatMarker that = (ChatMarker) other;
        return Objects.equals(msg, that.msg) && Objects.equals(sender, that.sender) && type == that.type;
    }

    @Override
    public int hashCode() {
        return (((msg.hashCode() * 31) + sender.hashCode()) * 31) + type.hashCode();
    }

    @Override
    public String toString() {
        return "ChatMarker(msg=" + msg + ", sender=" + sender + ", type=" + type + ")";
    }
}
