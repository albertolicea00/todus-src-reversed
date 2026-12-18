package cu.todus.android.data.db.pojo.info;

import androidx.compose.runtime.Immutable;

/**
 * Informational payload signalling that a group was destroyed.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.info.DestroyGroup
 */
@Immutable
public final class DestroyGroup extends MessagePayload {

    public DestroyGroup() {
        super(TYPE.DESTROY_GROUP);
    }
}
