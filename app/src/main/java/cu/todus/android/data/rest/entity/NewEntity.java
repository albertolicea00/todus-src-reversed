package cu.todus.android.data.rest.entity;

import androidx.compose.runtime.Immutable;
import java.util.Map;
import java.util.Objects;

/**
 * REST model of a news item, with presentation hints carried in the {@code configs} map.
 *
 * @obfuscated_class cu.todus.android.data.rest.entity.NewEntity
 */
@Immutable
public final class NewEntity {

    public static final String NEWS_AUTHOR_IMAGE = "author_image";
    public static final String NEWS_CONFIG_COLOR = "color";
    public static final String NEWS_CONFIG_IMAGE_PREVIEW = "image";
    public static final String NEWS_CONFIG_SOURCE = "source";

    private final String id;
    private final String title;
    private final String reduced;
    private final String description;
    private final long releaseDate;
    private final String author;
    private final String body;
    private final Map<String, String> configs;

    public NewEntity(String id, String title, String reduced, String description, long releaseDate, String author,
            String body, Map<String, String> configs) {
        this.id = Objects.requireNonNull(id, "id");
        this.title = Objects.requireNonNull(title, "title");
        this.reduced = Objects.requireNonNull(reduced, "reduced");
        this.description = Objects.requireNonNull(description, "description");
        this.releaseDate = releaseDate;
        this.author = Objects.requireNonNull(author, "author");
        this.body = Objects.requireNonNull(body, "body");
        this.configs = Objects.requireNonNull(configs, "configs");
    }

    public final String getId() {
        return id;
    }

    public final String getTitle() {
        return title;
    }

    public final String getReduced() {
        return reduced;
    }

    public final String getDescription() {
        return description;
    }

    public final long getReleaseDate() {
        return releaseDate;
    }

    public final String getAuthor() {
        return author;
    }

    public final String getBody() {
        return body;
    }

    public final Map<String, String> getConfigs() {
        return configs;
    }

    public final String getColor() {
        return configs.get(NEWS_CONFIG_COLOR);
    }

    public final String getImagePreview() {
        return configs.get(NEWS_CONFIG_IMAGE_PREVIEW);
    }

    public final String getAuthorImage() {
        return configs.get(NEWS_AUTHOR_IMAGE);
    }

    public final String getConfigSource() {
        return configs.get(NEWS_CONFIG_SOURCE);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewEntity)) {
            return false;
        }
        NewEntity that = (NewEntity) other;
        return Objects.equals(id, that.id)
                && Objects.equals(title, that.title)
                && Objects.equals(reduced, that.reduced)
                && Objects.equals(description, that.description)
                && releaseDate == that.releaseDate
                && Objects.equals(author, that.author)
                && Objects.equals(body, that.body)
                && Objects.equals(configs, that.configs);
    }

    @Override
    public int hashCode() {
        int result = id.hashCode();
        result = result * 31 + title.hashCode();
        result = result * 31 + reduced.hashCode();
        result = result * 31 + description.hashCode();
        result = result * 31 + Long.hashCode(releaseDate);
        result = result * 31 + author.hashCode();
        result = result * 31 + body.hashCode();
        result = result * 31 + configs.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return "NewEntity(id=" + id
                + ", title=" + title
                + ", reduced=" + reduced
                + ", description=" + description
                + ", releaseDate=" + releaseDate
                + ", author=" + author
                + ", body=" + body
                + ", configs=" + configs + ")";
    }
}
