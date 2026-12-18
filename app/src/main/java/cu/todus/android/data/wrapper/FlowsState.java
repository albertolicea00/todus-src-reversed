package cu.todus.android.data.wrapper;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * UI-facing state holder emitted by flows: a {@link Status}, optional data and optional error message.
 *
 * @obfuscated_class cu.todus.android.data.wrapper.FlowsState
 */
@StabilityInferred(parameters = 1)
public final class FlowsState<T> {

    /** Kotlin companion object (Java field name {@code Companion}; kept as {@code INSTANCE} like JADX output). */
    public static final Companion INSTANCE = new Companion();

    private final Status status;
    private final T data;
    private final String message;

    public FlowsState(Status status, T data, String message) {
        this.status = Objects.requireNonNull(status, "status");
        this.data = data;
        this.message = message;
    }

    public Status getStatus() {
        return status;
    }

    public T getData() {
        return data;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowsState)) {
            return false;
        }
        FlowsState<?> that = (FlowsState<?>) other;
        return status == that.status
                && Objects.equals(data, that.data)
                && Objects.equals(message, that.message);
    }

    @Override
    public int hashCode() {
        int result = status.hashCode();
        result = 31 * result + (data == null ? 0 : data.hashCode());
        result = 31 * result + (message == null ? 0 : message.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "FlowsState(status=" + status + ", data=" + data + ", message=" + message + ")";
    }

    /** Factory methods for each {@link Status}. */
    public static final class Companion {

        private Companion() {
        }

        public <T> FlowsState<T> success(T data) {
            return new FlowsState<>(Status.SUCCESS, data, null);
        }

        public <T> FlowsState<T> emptyData() {
            return new FlowsState<>(Status.EMPTY, null, null);
        }

        public <T> FlowsState<T> error(String msg, T data) {
            Objects.requireNonNull(msg, "msg");
            return new FlowsState<>(Status.ERROR, data, msg);
        }

        public <T> FlowsState<T> loading() {
            return new FlowsState<>(Status.LOADING, null, null);
        }

        public <T> FlowsState<T> notRequested() {
            return new FlowsState<>(Status.NOT_REQUESTED, null, null);
        }
    }
}
