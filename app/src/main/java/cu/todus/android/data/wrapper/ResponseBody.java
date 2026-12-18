package cu.todus.android.data.wrapper;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * Gson envelope for REST responses: {@code {"code": int, "message": string, "data": T}}.
 *
 * @obfuscated_class cu.todus.android.data.wrapper.ResponseBody
 */
@StabilityInferred(parameters = 1)
public final class ResponseBody<T> {

    @SerializedName("code")
    private final int responseCode;

    @SerializedName("message")
    private final String message;

    @SerializedName("data")
    private final T data;

    public ResponseBody(int responseCode, String message, T data) {
        this.responseCode = responseCode;
        this.message = Objects.requireNonNull(message, "message");
        this.data = data;
    }

    public int getResponseCode() {
        return responseCode;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseBody)) {
            return false;
        }
        ResponseBody<?> that = (ResponseBody<?>) other;
        return responseCode == that.responseCode
                && Objects.equals(message, that.message)
                && Objects.equals(data, that.data);
    }

    @Override
    public int hashCode() {
        int result = responseCode * 31 + message.hashCode();
        result = 31 * result + (data == null ? 0 : data.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "ResponseBody(responseCode=" + responseCode + ", message=" + message + ", data=" + data + ")";
    }
}
