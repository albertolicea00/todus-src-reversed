package cu.todus.android.data.xmpp;

import androidx.compose.runtime.internal.StabilityInferred;
import cu.todus.android.data.rest.BaseResponse;
import java.util.Objects;

/**
 * Response to a file upload slot request, carrying the GET (download) and PUT (upload) URLs.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.FileResponse
 */
@StabilityInferred(parameters = 0)
public final class FileResponse extends BaseResponse {

    private FileResult result;

    public FileResponse(String success, String message, String error, String errorType, FileResult result) {
        super(Objects.requireNonNull(success, "success"), message, error, errorType);
        this.result = result;
    }

    public FileResult getResult() {
        return result;
    }

    public void setResult(FileResult result) {
        this.result = result;
    }

    /**
     * Download/upload URL pair and error flag.
     */
    @StabilityInferred(parameters = 0)
    public static final class FileResult {

        private String get;
        private String put;
        private boolean wasError;

        public FileResult(String get, String put, boolean wasError) {
            this.get = Objects.requireNonNull(get, "get");
            this.put = Objects.requireNonNull(put, "put");
            this.wasError = wasError;
        }

        public String getGet() {
            return get;
        }

        public void setGet(String get) {
            this.get = Objects.requireNonNull(get, "<set-?>");
        }

        public String getPut() {
            return put;
        }

        public void setPut(String put) {
            this.put = Objects.requireNonNull(put, "<set-?>");
        }

        public boolean getWasError() {
            return wasError;
        }

        public void setWasError(boolean wasError) {
            this.wasError = wasError;
        }
    }
}
