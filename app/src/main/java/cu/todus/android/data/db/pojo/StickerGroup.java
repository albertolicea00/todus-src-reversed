package cu.todus.android.data.db.pojo;

import androidx.compose.runtime.Immutable;
import androidx.room.Embedded;
import androidx.room.Relation;
import cu.todus.android.data.db.entity.toDus.Sticker;
import cu.todus.android.data.db.entity.toDus.StickerPack;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Room relation POJO joining a {@link StickerPack} with its {@link Sticker} items.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.StickerGroup
 */
@Immutable
public final class StickerGroup {

    @Embedded
    private final StickerPack stickerPack;

    @Relation(entity = Sticker.class, entityColumn = Sticker.COLUMN_PACK_NAME, parentColumn = "name")
    private final List<Sticker> items;

    public StickerGroup(StickerPack stickerPack) {
        this(stickerPack, Collections.emptyList());
    }

    public StickerGroup(StickerPack stickerPack, List<Sticker> items) {
        this.stickerPack = Objects.requireNonNull(stickerPack, "stickerPack");
        this.items = Objects.requireNonNull(items, "items");
    }

    public StickerPack getStickerPack() {
        return stickerPack;
    }

    public List<Sticker> getItems() {
        return items;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StickerGroup)) {
            return false;
        }
        StickerGroup that = (StickerGroup) other;
        return Objects.equals(stickerPack, that.stickerPack) && Objects.equals(items, that.items);
    }

    @Override
    public int hashCode() {
        return stickerPack.hashCode() * 31 + items.hashCode();
    }

    @Override
    public String toString() {
        return "StickerGroup(stickerPack=" + stickerPack + ", items=" + items + ")";
    }
}
