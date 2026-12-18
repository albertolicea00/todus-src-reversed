package cu.todus.android.data.rest;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * Base JSON response body for REST endpoints carrying success/message/error fields.
 *
 * @obfuscated_class cu.todus.android.data.rest.BaseResponse
 */
@StabilityInferred(parameters = 0)
public class BaseResponse {

    private String success;
    private String message;
    private String error;
    private String errorType;

    public BaseResponse(String success) {
        this(success, "", "", "");
    }

    public BaseResponse(String success, String message, String error, String errorType) {
        this.success = Objects.requireNonNull(success, "success");
        this.message = message;
        this.error = error;
        this.errorType = errorType;
    }

    public final String getSuccess() {
        return success;
    }

    public final void setSuccess(String success) {
        this.success = Objects.requireNonNull(success, "success");
    }

    public final String getMessage() {
        return message;
    }

    public final void setMessage(String message) {
        this.message = message;
    }

    public final String getError() {
        return error;
    }

    public final void setError(String error) {
        this.error = error;
    }

    public final String getErrorType() {
        return errorType;
    }

    public final void setErrorType(String errorType) {
        this.errorType = errorType;
    }
}
