package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Content describing a voice/video call log entry with its state and timing (attachment type 32).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.CallContent
 */
@Immutable
public class CallContent extends Content {

    private final String userId;
    private final String callId;
    private final String state;
    private final String msgId;
    private final long startTime;
    private final long endTime;

    public CallContent(String callId) {
        this("", callId, "", "", -1L, -1L);
    }

    public CallContent(String userId, String callId, String state, String msgId, long startTime, long endTime) {
        super(32);
        this.userId = Objects.requireNonNull(userId, "userId");
        this.callId = Objects.requireNonNull(callId, "callId");
        this.state = Objects.requireNonNull(state, "state");
        this.msgId = Objects.requireNonNull(msgId, "msgId");
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public final String getUserId() {
        return userId;
    }

    public final String getCallId() {
        return callId;
    }

    public final String getState() {
        return state;
    }

    public final String getMsgId() {
        return msgId;
    }

    public final long getStartTime() {
        return startTime;
    }

    public final long getEndTime() {
        return endTime;
    }

    public final CallContent rebuild(String userId, String callId, String state, String msgId, long startTime, long endTime) {
        Objects.requireNonNull(userId, "userId");
        Objects.requireNonNull(callId, "callId");
        Objects.requireNonNull(state, "state");
        Objects.requireNonNull(msgId, "msgId");
        return new CallContent(userId, callId, state, msgId, startTime, endTime);
    }
}
