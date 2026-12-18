package cu.todus.android.data.rest.entity;

import androidx.compose.runtime.Immutable;
import cu.todus.android.constants.Service;
import cu.todus.android.data.preferences.RootEnvironment;
import cu.todus.android.volatileState.AppVolatileState;
import java.util.Objects;

/**
 * REST model of a sticker pack listing entry (name, title, thumbnail, paging info).
 *
 * @obfuscated_class cu.todus.android.data.rest.entity.StickerPack
 */
@Immutable
public final class StickerPack {

    private final String name;
    private final String title;
    private final String thumb;
    private final boolean animated;
    private final int count;
    private final int offset;
    private final boolean hasNext;

    public StickerPack(String name, String title, String thumb) {
        this(name, title, thumb, true, 1, 0, true);
    }

    public StickerPack(String name, String title, String thumb, boolean animated, int count, int offset,
            boolean hasNext) {
        this.name = Objects.requireNonNull(name, "name");
        this.title = Objects.requireNonNull(title, "title");
        this.thumb = Objects.requireNonNull(thumb, "thumb");
        this.animated = animated;
        this.count = count;
        this.offset = offset;
        this.hasNext = hasNext;
    }

    public final String getName() {
        return name;
    }

    public final String getTitle() {
        return title;
    }

    public final String getThumb() {
        return thumb;
    }

    public final boolean getAnimated() {
        return animated;
    }

    public final int getCount() {
        return count;
    }

    public final int getOffset() {
        return offset;
    }

    public final boolean getHasNext() {
        return hasNext;
    }

    /**
     * Builds the preview URL on the sticker server, mapping the {@code .tgs} thumbnail to its {@code .json} variant.
     */
    public final String previewFileUrl() {
        Service.ApplicationEnvironment environment = null;
        AppVolatileState state = AppVolatileState.INSTANCE.getInstanceOrNull();
        if (state != null) {
            RootEnvironment rootEnv = state.getRootEnvironment();
            if (rootEnv != null) {
                environment = rootEnv.getApplicationEnvironment();
            }
        }
        if (environment == null) {
            environment = Service.ApplicationEnvironment.PROD_2;
        }
        return Service.INSTANCE.provideStickersUrl(environment) + thumb.replace(".tgs", ".json");
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StickerPack)) {
            return false;
        }
        StickerPack that = (StickerPack) other;
        return Objects.equals(name, that.name)
                && Objects.equals(title, that.title)
                && Objects.equals(thumb, that.thumb)
                && animated == that.animated
                && count == that.count
                && offset == that.offset
                && hasNext == that.hasNext;
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = result * 31 + title.hashCode();
        result = result * 31 + thumb.hashCode();
        result = result * 31 + Boolean.hashCode(animated);
        result = result * 31 + count;
        result = result * 31 + offset;
        result = result * 31 + Boolean.hashCode(hasNext);
        return result;
    }

    @Override
    public String toString() {
        return "StickerPack(name=" + name
                + ", title=" + title
                + ", thumb=" + thumb
                + ", animated=" + animated
                + ", count=" + count
                + ", offset=" + offset
                + ", hasNext=" + hasNext + ")";
    }
}
