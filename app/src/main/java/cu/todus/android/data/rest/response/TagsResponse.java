package cu.todus.android.data.rest.response;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * Response carrying a tags string.
 *
 * @obfuscated_class cu.todus.android.data.rest.response.TagsResponse
 */
@StabilityInferred(parameters = 1)
public final class TagsResponse {

    private final String tags;

    public TagsResponse(String tags) {
        this.tags = Objects.requireNonNull(tags, "tags");
    }

    public final String getTags() {
        return tags;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TagsResponse) && Objects.equals(tags, ((TagsResponse) other).tags);
    }

    @Override
    public int hashCode() {
        return tags.hashCode();
    }

    @Override
    public String toString() {
        return "TagsResponse(tags=" + tags + ")";
    }
}
