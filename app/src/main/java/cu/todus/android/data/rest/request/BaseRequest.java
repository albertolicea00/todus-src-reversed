package cu.todus.android.data.rest.request;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * Base JSON request body carrying username/password credentials.
 *
 * @obfuscated_class cu.todus.android.data.rest.request.BaseRequest
 */
@StabilityInferred(parameters = 1)
public class BaseRequest {

    @Expose
    @SerializedName("username")
    private final String username;

    @Expose
    @SerializedName("password")
    private final String password;

    public BaseRequest(String username, String password) {
        this.username = Objects.requireNonNull(username, "username");
        this.password = Objects.requireNonNull(password, "password");
    }

    public final String getUsername() {
        return username;
    }

    public final String getPassword() {
        return password;
    }
}
