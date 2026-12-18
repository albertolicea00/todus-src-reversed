package cu.todus.android.data.db.pojo.info;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Informational payload for the banner shown at the top of a room (room name and id).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.info.RoomBannerPayload
 */
@Immutable
public final class RoomBannerPayload extends MessagePayload {

    private final String roomName;
    private final String roomId;

    public RoomBannerPayload(String roomName, String roomId) {
        super(TYPE.ROOM_BANNER_PAYLOAD);
        this.roomName = Objects.requireNonNull(roomName, "roomName");
        this.roomId = Objects.requireNonNull(roomId, "roomId");
    }

    public String getRoomName() {
        return roomName;
    }

    public String getRoomId() {
        return roomId;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomBannerPayload)) {
            return false;
        }
        RoomBannerPayload that = (RoomBannerPayload) other;
        return Objects.equals(roomName, that.roomName) && Objects.equals(roomId, that.roomId);
    }

    @Override
    public int hashCode() {
        return roomName.hashCode() * 31 + roomId.hashCode();
    }

    @Override
    public String toString() {
        return "RoomBannerPayload(roomName=" + roomName + ", roomId=" + roomId + ")";
    }
}
