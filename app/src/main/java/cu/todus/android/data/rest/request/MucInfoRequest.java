package cu.todus.android.data.rest.request;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * Request body for resolving group (MUC) info from a share id.
 *
 * @obfuscated_class cu.todus.android.data.rest.request.MucInfoRequest
 */
@StabilityInferred(parameters = 0)
public final class MucInfoRequest {

    @Expose
    @SerializedName("shareid")
    private String shareid;

    public MucInfoRequest(String shareid) {
        this.shareid = Objects.requireNonNull(shareid, "shareid");
    }

    public final String getShareid() {
        return shareid;
    }

    public final void setShareid(String shareid) {
        this.shareid = Objects.requireNonNull(shareid, "shareid");
    }
}
