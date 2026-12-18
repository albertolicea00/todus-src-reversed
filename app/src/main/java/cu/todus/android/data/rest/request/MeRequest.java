package cu.todus.android.data.rest.request;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import cu.todus.android.data.db.entity.toDus.User;
import java.util.Objects;

/**
 * Request body for updating the current user's profile (alias, picture URL, description).
 *
 * @obfuscated_class cu.todus.android.data.rest.request.MeRequest
 */
@StabilityInferred(parameters = 0)
public final class MeRequest {

    @Expose
    @SerializedName(User.COLUMN_ALIAS)
    private String alias;

    @Expose
    @SerializedName(User.COLUMN_PHOTO_URL)
    private String pictureUrl;

    @Expose
    @SerializedName("description")
    private String description;

    public MeRequest(String alias, String pictureUrl, String description) {
        this.alias = Objects.requireNonNull(alias, "alias");
        this.pictureUrl = Objects.requireNonNull(pictureUrl, "pictureUrl");
        this.description = Objects.requireNonNull(description, "description");
    }

    public final String getAlias() {
        return alias;
    }

    public final void setAlias(String alias) {
        this.alias = Objects.requireNonNull(alias, "alias");
    }

    public final String getPictureUrl() {
        return pictureUrl;
    }

    public final void setPictureUrl(String pictureUrl) {
        this.pictureUrl = Objects.requireNonNull(pictureUrl, "pictureUrl");
    }

    public final String getDescription() {
        return description;
    }

    public final void setDescription(String description) {
        this.description = Objects.requireNonNull(description, "description");
    }
}
