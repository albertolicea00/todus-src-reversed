package cu.todus.android.data.wrapper;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * Generic result holder for a network/data call: response body or throwable, plus HTTP-like code.
 *
 * @obfuscated_class cu.todus.android.data.wrapper.DataWrapper
 */
@StabilityInferred(parameters = 0)
public final class DataWrapper<T> {

    private final T responseBody;
    private final Throwable throwable;
    private boolean responseOkButNull;
    private int code;

    public DataWrapper(T responseBody, Throwable throwable) {
        this(responseBody, throwable, false, 200);
    }

    public DataWrapper(T responseBody, Throwable throwable, boolean responseOkButNull) {
        this(responseBody, throwable, responseOkButNull, 200);
    }

    public DataWrapper(T responseBody, Throwable throwable, boolean responseOkButNull, int code) {
        this.responseBody = responseBody;
        this.throwable = throwable;
        this.responseOkButNull = responseOkButNull;
        this.code = code;
    }

    public T getResponseBody() {
        return responseBody;
    }

    public Throwable getThrowable() {
        return throwable;
    }

    public boolean getResponseOkButNull() {
        return responseOkButNull;
    }

    public void setResponseOkButNull(boolean responseOkButNull) {
        this.responseOkButNull = responseOkButNull;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataWrapper)) {
            return false;
        }
        DataWrapper<?> that = (DataWrapper<?>) other;
        return Objects.equals(responseBody, that.responseBody)
                && Objects.equals(throwable, that.throwable)
                && responseOkButNull == that.responseOkButNull
                && code == that.code;
    }

    @Override
    public int hashCode() {
        int result = responseBody == null ? 0 : responseBody.hashCode();
        result = 31 * result + (throwable == null ? 0 : throwable.hashCode());
        result = 31 * result + Boolean.hashCode(responseOkButNull);
        result = 31 * result + code;
        return result;
    }

    @Override
    public String toString() {
        return "DataWrapper(responseBody=" + responseBody
                + ", throwable=" + throwable
                + ", responseOkButNull=" + responseOkButNull
                + ", code=" + code + ")";
    }
}
