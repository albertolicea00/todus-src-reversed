package cu.todus.android.data.rest.request;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Request body for fetching inbox messages of a room (message ids, page limit, room).
 *
 * @obfuscated_class cu.todus.android.data.rest.request.InboxMessagesRequest
 */
@StabilityInferred(parameters = 0)
public final class InboxMessagesRequest {

    private List<String> ids;
    private int limit;
    private String room;

    public InboxMessagesRequest(String room) {
        this(Collections.emptyList(), 10, room);
    }

    public InboxMessagesRequest(List<String> ids, int limit, String room) {
        this.ids = Objects.requireNonNull(ids, "ids");
        this.limit = limit;
        this.room = Objects.requireNonNull(room, "room");
    }

    public final List<String> getIds() {
        return ids;
    }

    public final void setIds(List<String> ids) {
        this.ids = Objects.requireNonNull(ids, "ids");
    }

    public final int getLimit() {
        return limit;
    }

    public final void setLimit(int limit) {
        this.limit = limit;
    }

    public final String getRoom() {
        return room;
    }

    public final void setRoom(String room) {
        this.room = Objects.requireNonNull(room, "room");
    }
}
