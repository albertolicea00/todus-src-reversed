package cu.todus.android.data.rest.response;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * JSON response carrying an auth token and its expiry.
 *
 * @obfuscated_class cu.todus.android.data.rest.response.TokenResponse
 */
@StabilityInferred(parameters = 1)
public final class TokenResponse {

    private final String token;
    private final long expire;

    public TokenResponse(String token, long expire) {
        this.token = Objects.requireNonNull(token, "token");
        this.expire = expire;
    }

    public final String getToken() {
        return token;
    }

    public final long getExpire() {
        return expire;
    }
}
