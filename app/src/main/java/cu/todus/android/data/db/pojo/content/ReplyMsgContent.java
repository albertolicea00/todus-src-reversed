package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Content describing the quoted message (or status) a reply refers to (attachment type 9).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.ReplyMsgContent
 */
@Immutable
public final class ReplyMsgContent extends Content {

    private final String msgId;
    private final boolean isMe;
    private final String shortMsg;
    private final String senderId;
    private final String senderAlias;
    private final int position;
    private final long msgDate;
    private final boolean found;
    private final boolean isStatus;
    private final String statusId;
    private final Content statusContent;

    public ReplyMsgContent(String msgId) {
        this(msgId, false, "", "", "", -1, 0L, false, false, null, null);
    }

    public ReplyMsgContent(
            String msgId,
            boolean isMe,
            String shortMsg,
            String senderId,
            String senderAlias,
            int position,
            long msgDate,
            boolean found,
            boolean isStatus,
            String statusId,
            Content statusContent
    ) {
        super(9);
        this.msgId = Objects.requireNonNull(msgId, "msgId");
        this.isMe = isMe;
        this.shortMsg = Objects.requireNonNull(shortMsg, "shortMsg");
        this.senderId = Objects.requireNonNull(senderId, "senderId");
        this.senderAlias = Objects.requireNonNull(senderAlias, "senderAlias");
        this.position = position;
        this.msgDate = msgDate;
        this.found = found;
        this.isStatus = isStatus;
        this.statusId = statusId;
        this.statusContent = statusContent;
    }

    public String getMsgId() {
        return msgId;
    }

    public boolean isMe() {
        return isMe;
    }

    public String getShortMsg() {
        return shortMsg;
    }

    public String getSenderId() {
        return senderId;
    }

    public String getSenderAlias() {
        return senderAlias;
    }

    public int getPosition() {
        return position;
    }

    public long getMsgDate() {
        return msgDate;
    }

    public boolean getFound() {
        return found;
    }

    public boolean isStatus() {
        return isStatus;
    }

    public String getStatusId() {
        return statusId;
    }

    public Content getStatusContent() {
        return statusContent;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplyMsgContent)) {
            return false;
        }
        ReplyMsgContent that = (ReplyMsgContent) other;
        return Objects.equals(msgId, that.msgId)
                && isMe == that.isMe
                && Objects.equals(shortMsg, that.shortMsg)
                && Objects.equals(senderId, that.senderId)
                && Objects.equals(senderAlias, that.senderAlias)
                && position == that.position
                && msgDate == that.msgDate
                && found == that.found
                && isStatus == that.isStatus
                && Objects.equals(statusId, that.statusId)
                && Objects.equals(statusContent, that.statusContent);
    }

    @Override
    public int hashCode() {
        int result = msgId.hashCode();
        result = (result * 31) + Boolean.hashCode(isMe);
        result = (result * 31) + shortMsg.hashCode();
        result = (result * 31) + senderId.hashCode();
        result = (result * 31) + senderAlias.hashCode();
        result = (result * 31) + position;
        result = (result * 31) + Long.hashCode(msgDate);
        result = (result * 31) + Boolean.hashCode(found);
        result = (result * 31) + Boolean.hashCode(isStatus);
        result = (result * 31) + (statusId == null ? 0 : statusId.hashCode());
        return (result * 31) + (statusContent == null ? 0 : statusContent.hashCode());
    }

    @Override
    public String toString() {
        return "ReplyMsgContent(msgId=" + msgId
                + ", isMe=" + isMe
                + ", shortMsg=" + shortMsg
                + ", senderId=" + senderId
                + ", senderAlias=" + senderAlias
                + ", position=" + position
                + ", msgDate=" + msgDate
                + ", found=" + found
                + ", isStatus=" + isStatus
                + ", statusId=" + statusId
                + ", statusContent=" + statusContent + ")";
    }
}
