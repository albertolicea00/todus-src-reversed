package cu.todus.android.data.rest.request;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import java.util.Objects;

/**
 * Request body for updating an existing catalogue product (name, description, picture, price, visibility, extra info).
 *
 * @obfuscated_class cu.todus.android.data.rest.request.UpdateProductRequest
 */
@StabilityInferred(parameters = 0)
public final class UpdateProductRequest {

    private final String name;
    private final String description;

    @SerializedName("picture_url")
    private final String pictureUrl;

    private final double price;

    @SerializedName("is_public")
    private final boolean isPublic;

    private final Map<String, String> info;

    public UpdateProductRequest(String name, String description, String pictureUrl, double price, boolean isPublic,
            Map<String, String> info) {
        this.name = Objects.requireNonNull(name, "name");
        this.description = Objects.requireNonNull(description, "description");
        this.pictureUrl = Objects.requireNonNull(pictureUrl, "pictureUrl");
        this.price = price;
        this.isPublic = isPublic;
        this.info = info;
    }

    public final String getName() {
        return name;
    }

    public final String getDescription() {
        return description;
    }

    public final String getPictureUrl() {
        return pictureUrl;
    }

    public final double getPrice() {
        return price;
    }

    public final boolean isPublic() {
        return isPublic;
    }

    public final Map<String, String> getInfo() {
        return info;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateProductRequest)) {
            return false;
        }
        UpdateProductRequest that = (UpdateProductRequest) other;
        return Objects.equals(name, that.name)
                && Objects.equals(description, that.description)
                && Objects.equals(pictureUrl, that.pictureUrl)
                && Double.compare(price, that.price) == 0
                && isPublic == that.isPublic
                && Objects.equals(info, that.info);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = result * 31 + description.hashCode();
        result = result * 31 + pictureUrl.hashCode();
        result = result * 31 + Double.hashCode(price);
        result = result * 31 + Boolean.hashCode(isPublic);
        result = result * 31 + (info == null ? 0 : info.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "UpdateProductRequest(name=" + name
                + ", description=" + description
                + ", pictureUrl=" + pictureUrl
                + ", price=" + price
                + ", isPublic=" + isPublic
                + ", info=" + info + ")";
    }
}
