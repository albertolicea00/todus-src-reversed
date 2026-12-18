package cu.todus.android.data.xmpp;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * TURN server credentials (URIs, username and password) used for voice/video calls.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.TurnCredentials
 */
@StabilityInferred(parameters = 0)
public final class TurnCredentials {

    private final List<TurnUri> uris;
    private final String username;
    private final String password;

    public TurnCredentials() {
        this(Collections.emptyList(), "", "");
    }

    public TurnCredentials(List<TurnUri> uris, String username, String password) {
        this.uris = Objects.requireNonNull(uris, "uris");
        this.username = Objects.requireNonNull(username, "username");
        this.password = Objects.requireNonNull(password, "password");
    }

    public List<TurnUri> getUris() {
        return uris;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TurnCredentials)) {
            return false;
        }
        TurnCredentials that = (TurnCredentials) other;
        return Objects.equals(uris, that.uris)
                && Objects.equals(username, that.username)
                && Objects.equals(password, that.password);
    }

    @Override
    public int hashCode() {
        return (((uris.hashCode() * 31) + username.hashCode()) * 31) + password.hashCode();
    }

    @Override
    public String toString() {
        return "TurnCredentials(uris=" + uris + ", username=" + username + ", password=" + password + ")";
    }
}
