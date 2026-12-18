package cu.todus.android.data.rest.request;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * JSON request body for requesting phone-number verification (username, client token).
 *
 * @obfuscated_class cu.todus.android.data.rest.request.VerifyPhoneNumberRequest
 */
@StabilityInferred(parameters = 1)
public final class VerifyPhoneNumberRequest {

    @SerializedName("username")
    private final String username;

    @SerializedName("clientToken")
    private final String clientToken;

    public VerifyPhoneNumberRequest(String username, String clientToken) {
        this.username = Objects.requireNonNull(username, "username");
        this.clientToken = Objects.requireNonNull(clientToken, "clientToken");
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifyPhoneNumberRequest)) {
            return false;
        }
        VerifyPhoneNumberRequest that = (VerifyPhoneNumberRequest) other;
        return Objects.equals(username, that.username) && Objects.equals(clientToken, that.clientToken);
    }

    @Override
    public int hashCode() {
        return username.hashCode() * 31 + clientToken.hashCode();
    }

    @Override
    public String toString() {
        return "VerifyPhoneNumberRequest(username=" + username + ", clientToken=" + clientToken + ")";
    }
}
