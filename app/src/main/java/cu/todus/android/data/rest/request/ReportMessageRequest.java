package cu.todus.android.data.rest.request;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * Request body for reporting a message (message id, recipient, cause, free-text description).
 *
 * @obfuscated_class cu.todus.android.data.rest.request.ReportMessageRequest
 */
@StabilityInferred(parameters = 1)
public final class ReportMessageRequest {

    private final String message;
    private final String to;
    private final String cause;
    private final String description;

    public ReportMessageRequest(String message, String to) {
        this(message, to, "", "");
    }

    public ReportMessageRequest(String message, String to, String cause, String description) {
        this.message = Objects.requireNonNull(message, "message");
        this.to = Objects.requireNonNull(to, "to");
        this.cause = Objects.requireNonNull(cause, "cause");
        this.description = Objects.requireNonNull(description, "description");
    }

    public final String getMessage() {
        return message;
    }

    public final String getTo() {
        return to;
    }

    public final String getCause() {
        return cause;
    }

    public final String getDescription() {
        return description;
    }
}
