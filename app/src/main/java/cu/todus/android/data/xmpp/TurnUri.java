package cu.todus.android.data.xmpp;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * A single TURN/STUN server URI with its transport protocol.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.TurnUri
 */
@StabilityInferred(parameters = 1)
public final class TurnUri {

    private final String uri;
    private final String proto;

    public TurnUri(String uri, String proto) {
        this.uri = Objects.requireNonNull(uri, "uri");
        this.proto = Objects.requireNonNull(proto, "proto");
    }

    public String getUri() {
        return uri;
    }

    public String getProto() {
        return proto;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TurnUri)) {
            return false;
        }
        TurnUri that = (TurnUri) other;
        return Objects.equals(uri, that.uri) && Objects.equals(proto, that.proto);
    }

    @Override
    public int hashCode() {
        return (uri.hashCode() * 31) + proto.hashCode();
    }

    @Override
    public String toString() {
        return "TurnUri(uri=" + uri + ", proto=" + proto + ")";
    }
}
