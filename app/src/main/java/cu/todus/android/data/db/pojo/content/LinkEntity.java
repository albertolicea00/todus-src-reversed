package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * Gson model of a link preview (Open Graph style metadata) returned by the link-info service.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.LinkEntity
 */
@Immutable
public final class LinkEntity {

    @SerializedName("img")
    private final String img;

    @SerializedName("title")
    private final String title;

    @SerializedName("description")
    private final String description;

    @SerializedName("url")
    private final String url;

    @SerializedName("site_name")
    private final String siteName;

    public LinkEntity(String img, String title, String description, String url, String siteName) {
        this.img = img;
        this.title = title;
        this.description = description;
        this.url = url;
        this.siteName = siteName;
    }

    public String getImg() {
        return img;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getUrl() {
        return url;
    }

    public String getSiteName() {
        return siteName;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkEntity)) {
            return false;
        }
        LinkEntity that = (LinkEntity) other;
        return Objects.equals(img, that.img)
                && Objects.equals(title, that.title)
                && Objects.equals(description, that.description)
                && Objects.equals(url, that.url)
                && Objects.equals(siteName, that.siteName);
    }

    @Override
    public int hashCode() {
        int result = img == null ? 0 : img.hashCode();
        result = (result * 31) + (title == null ? 0 : title.hashCode());
        result = (result * 31) + (description == null ? 0 : description.hashCode());
        result = (result * 31) + (url == null ? 0 : url.hashCode());
        return (result * 31) + (siteName == null ? 0 : siteName.hashCode());
    }

    @Override
    public String toString() {
        return "LinkEntity(img=" + img
                + ", title=" + title
                + ", description=" + description
                + ", url=" + url
                + ", siteName=" + siteName + ")";
    }
}
