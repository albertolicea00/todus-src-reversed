package cu.todus.android.data.rest.entity;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * REST model of a certified entity card (entity info, profile, uid/username and subscription flag).
 *
 * @obfuscated_class cu.todus.android.data.rest.entity.CardEntity
 */
@StabilityInferred(parameters = 0)
@Keep
public final class CardEntity {

    private final String entity;
    private final Info info;
    private final String profile;
    private final String uid;
    private final String username;
    private boolean subscribed;

    public CardEntity(String entity, Info info, String profile, String uid, String username, boolean subscribed) {
        this.entity = Objects.requireNonNull(entity, "entity");
        this.info = Objects.requireNonNull(info, "info");
        this.profile = Objects.requireNonNull(profile, "profile");
        this.uid = Objects.requireNonNull(uid, "uid");
        this.username = Objects.requireNonNull(username, "username");
        this.subscribed = subscribed;
    }

    public final String getEntity() {
        return entity;
    }

    public final Info getInfo() {
        return info;
    }

    public final String getProfile() {
        return profile;
    }

    public final String getUid() {
        return uid;
    }

    public final String getUsername() {
        return username;
    }

    public final boolean getSubscribed() {
        return subscribed;
    }

    public final void setSubscribed(boolean subscribed) {
        this.subscribed = subscribed;
    }
}
