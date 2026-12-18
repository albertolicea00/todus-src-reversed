package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;

/**
 * Abstract base for every attachment payload, tagged with its attachment type id.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.Content
 */
@Immutable
public abstract class Content {

    private final int type;

    public Content(int type) {
        this.type = type;
    }

    public final int getType() {
        return type;
    }
}
