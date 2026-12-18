package cu.todus.android.data.xmpp;

import androidx.compose.runtime.Immutable;
import java.util.Date;
import java.util.Objects;

/**
 * Content of a user status (story) item as exchanged over XMPP.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.StatusContent
 */
@Immutable
public class StatusContent {

    private final String id;
    private final String creatorId;
    private final String repliedId;
    private final long createdAt;
    private final boolean isPublic;
    private final boolean canRespond;
    private final String contentType;
    private final String messageEntities;
    private final String content;
    private final String location;

    /**
     * Kotlin default-argument form: {@code repliedId} and {@code messageEntities} default to "",
     * {@code createdAt} to the current time.
     */
    public StatusContent(String id, String creatorId, boolean isPublic, boolean canRespond, String contentType,
                         String content, String location) {
        this(id, creatorId, "", new Date().getTime(), isPublic, canRespond, contentType, "", content, location);
    }

    public StatusContent(String id, String creatorId, String repliedId, long createdAt, boolean isPublic,
                         boolean canRespond, String contentType, String messageEntities, String content,
                         String location) {
        this.id = Objects.requireNonNull(id, "id");
        this.creatorId = Objects.requireNonNull(creatorId, "creatorId");
        this.repliedId = Objects.requireNonNull(repliedId, "repliedId");
        this.createdAt = createdAt;
        this.isPublic = isPublic;
        this.canRespond = canRespond;
        this.contentType = Objects.requireNonNull(contentType, "contentType");
        this.messageEntities = Objects.requireNonNull(messageEntities, "messageEntities");
        this.content = Objects.requireNonNull(content, "content");
        this.location = Objects.requireNonNull(location, "location");
    }

    public final String getId() {
        return id;
    }

    public final String getCreatorId() {
        return creatorId;
    }

    public final String getRepliedId() {
        return repliedId;
    }

    public final long getCreatedAt() {
        return createdAt;
    }

    public final boolean isPublic() {
        return isPublic;
    }

    public final boolean getCanRespond() {
        return canRespond;
    }

    public final String getContentType() {
        return contentType;
    }

    public final String getMessageEntities() {
        return messageEntities;
    }

    public final String getContent() {
        return content;
    }

    public final String getLocation() {
        return location;
    }
}
