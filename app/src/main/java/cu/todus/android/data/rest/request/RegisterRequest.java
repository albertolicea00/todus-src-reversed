package cu.todus.android.data.rest.request;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * JSON request body for account registration (username, display name, client token, verification code).
 *
 * @obfuscated_class cu.todus.android.data.rest.request.RegisterRequest
 */
@StabilityInferred(parameters = 1)
public final class RegisterRequest {

    @SerializedName("username")
    private final String username;

    @SerializedName("name")
    private final String name;

    @SerializedName("clientToken")
    private final String clientToken;

    @SerializedName("code")
    private final String code;

    public RegisterRequest(String username, String name, String clientToken, String code) {
        this.username = Objects.requireNonNull(username, "username");
        this.name = Objects.requireNonNull(name, "name");
        this.clientToken = Objects.requireNonNull(clientToken, "clientToken");
        this.code = Objects.requireNonNull(code, "code");
    }
}
