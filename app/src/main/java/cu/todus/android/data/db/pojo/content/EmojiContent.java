package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Content describing an emoji-only message and how it should be rendered (attachment type 11).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.EmojiContent
 */
@Immutable
public class EmojiContent extends Content {

    private final boolean onlyTodus;
    private final int cant;
    private final int size;

    public EmojiContent() {
        this(false, 0, 0);
    }

    public EmojiContent(boolean onlyTodus, int cant, int size) {
        super(11);
        this.onlyTodus = onlyTodus;
        this.cant = cant;
        this.size = size;
    }

    public final boolean getOnlyTodus() {
        return onlyTodus;
    }

    public final int getCant() {
        return cant;
    }

    public final int getSize() {
        return size;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return Objects.equals(getClass(), other != null ? other.getClass() : null);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
