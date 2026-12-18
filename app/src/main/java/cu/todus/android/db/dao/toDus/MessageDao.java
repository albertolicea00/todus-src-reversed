package cu.todus.android.db.dao.toDus;

import androidx.paging.PagingSource;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Upsert;
import cu.todus.android.data.db.entity.toDus.Message;
import cu.todus.android.data.db.pojo.MessageWithAttachments;
import cu.todus.android.data.db.pojo.MessageWithPartnerWithReactions;
import cu.todus.android.data.db.pojo.MessageWithPartnerWithRoomWithReactions;
import cu.todus.android.data.db.pojo.MsgWithDate;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/**
 * Room DAO for chat messages ({@code messages} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.MessageDao
 */
@Dao
public interface MessageDao {
    @Query("SELECT * FROM messages WHERE id in(:message)")
    Object allByIds(List<String> message, Continuation<? super List<MessageWithAttachments>> continuation);

    @Query("SELECT * FROM messages WHERE roomId = :uid order by createAt desc LIMIT 1")
    Flow<Message> callMsgState(String uid);

    @Query("DELETE FROM messages WHERE roomId = :roomId")
    Object cleanRoomHistory(String roomId, Continuation<? super Unit> continuation);

    @Query("DELETE FROM messages WHERE state = -1 OR state = 4")
    Object deleteBadResentMsgs(Continuation<? super Unit> continuation);

    @Query("UPDATE messages SET state = :state WHERE id = :id")
    Object forceUpdateStatus(String id, int state, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM messages WHERE id = :uid")
    Object fullMsgDataById(String uid, Continuation<? super MessageWithPartnerWithRoomWithReactions> continuation);

    @Query("SELECT * FROM messages INDEXED BY messages_createAt_index WHERE roomId = :roomId order by createAt desc")
    PagingSource<Integer, MessageWithPartnerWithReactions> getAllByRoom(String roomId);

    @Query("SELECT * FROM messages INDEXED BY messages_createAt_index WHERE roomId = :roomId order by createAt desc")
    Flow<List<MessageWithPartnerWithReactions>> getAllByRoomFlow(String roomId);

    @Query("SELECT * FROM messages WHERE roomId = :roomId")
    Object getAllByRoomForSave(String roomId, Continuation<? super List<MessageWithAttachments>> continuation);

    @Query("SELECT * FROM messages INDEXED BY messages_createAt_index WHERE content LIKE '%'||:filter||'%' AND :filter != '' order by createAt desc")
    PagingSource<Integer, MessageWithPartnerWithRoomWithReactions> getAllWithFilter(String filter);

    @Query("SELECT id as msgId, strftime('%d', datetime(createAt/1000, 'unixepoch')) as day, createAt FROM messages WHERE roomId = :roomId AND createAt >= :until AND payload = '' ORDER BY createAt")
    Object getDatesAfter(String roomId, long until, Continuation<? super List<MsgWithDate>> continuation);

    @Query("SELECT * FROM messages WHERE publId = (SELECT MIN(publId) FROM messages WHERE roomId = :room) AND roomId = :room")
    Object getFirstMessageOfChannel(String room, Continuation<? super Message> continuation);

    @Query("SELECT * FROM messages WHERE publId = (SELECT MAX(publId) FROM messages WHERE roomId = :room) AND roomId = :room")
    Object getLastMessageOfChannel(String room, Continuation<? super Message> continuation);

    @Query("SELECT * FROM messages WHERE roomId = :room AND createAt < :actualDate AND payload = '' ORDER BY createAt DESC LIMIT 1")
    Object getLastMessageOfRoom(String room, long actualDate, Continuation<? super Message> continuation);

    @Query("SELECT * FROM messages WHERE roomId = :room ORDER BY createAt DESC LIMIT 1")
    Object getLastMessageOfRoomWithPayloadsIncluded(String room, Continuation<? super Message> continuation);

    @Query("SELECT * FROM messages WHERE roomId = :room AND createAt <= :actualDate ORDER BY createAt DESC LIMIT 1")
    Object getLastMessageToCheckDate(String room, long actualDate, Continuation<? super Message> continuation);

    @Query("SELECT * FROM messages INDEXED BY messages_createAt_index WHERE payload = '' and roomId = :roomId ORDER BY createAt desc LIMIT 3")
    Object getMessagesForNotifications(String roomId, Continuation<? super List<MessageWithPartnerWithRoomWithReactions>> continuation);

    @Query("SELECT COUNT (*) FROM messages WHERE id in (:ids) AND userSender != :me")
    Object getMessagesNotMy(List<String> ids, String me, Continuation<? super Integer> continuation);

    @Query("SELECT COUNT(*) FROM messages WHERE roomId = :roomId AND createAt >= (SELECT createAt FROM messages INDEXED BY messages_createAt_index WHERE roomId = :roomId AND id = :msgId ORDER BY createAt ASC LIMIT 1 )")
    Object getMsgPosition(String roomId, String msgId, Continuation<? super Integer> continuation);

    @Query("SELECT * FROM messages WHERE id in (:list) OR publId in (:list) ORDER BY createAt")
    Object getMsgsByIdIn(List<String> list, Continuation<? super List<MessageWithPartnerWithReactions>> continuation);

    @Query("SELECT COUNT (*) FROM messages WHERE id in (:ids) AND state != 1 AND state != 2 AND state != 3")
    Object getNoSent(List<String> ids, Continuation<? super Integer> continuation);

    @Query("SELECT * FROM messages WHERE state = 0 order by createAt asc LIMIT 1")
    Flow<MessageWithAttachments> getUnsentMessage();

    @Query("SELECT * FROM messages INDEXED BY messages_createAt_index WHERE state = -1 order by createAt asc")
    Object getWaitingForUploadMessages(Continuation<? super List<MessageWithAttachments>> continuation);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insert(Message message, Continuation<? super Unit> continuation);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    Object insertOrIgnore(Message message, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM messages WHERE id = :uid")
    Object messageAndAttachmentsById(String uid, Continuation<? super MessageWithAttachments> continuation);

    @Query("SELECT * FROM messages WHERE id = :uid")
    Object messageById(String uid, Continuation<? super Message> continuation);

    @Query("SELECT * FROM messages WHERE id = :uid")
    Object messageWithUserById(String uid, Continuation<? super MessageWithPartnerWithReactions> continuation);

    @Query("SELECT m.id, m.roomId, m.userSender, m.content, m.createAt, m.state, m.payload, m.messageEntities, m.publId FROM messages m INNER JOIN attachments a ON m.id = a.msg WHERE ((a.type = 16) AND (m.state == 1 OR m.state == 2 OR m.state == 3)) AND (m.roomId NOT LIKE '%ch')")
    Flow<List<MessageWithAttachments>> messagesToDelete();

    @Query("UPDATE messages SET state = 0 WHERE state = 4")
    Object prepareToSendMsgsWithError(Continuation<? super Unit> continuation);

    @Query("UPDATE messages SET state = 0 WHERE  state = 7")
    Object prepareToSendMsgsWithTimeout(Continuation<? super Unit> continuation);

    @Query("DELETE FROM messages WHERE id = :uid")
    Object removeById(String uid, Continuation<? super Unit> continuation);

    @Query("DELETE FROM messages WHERE id in (:uids)")
    Object removeById(List<String> uids, Continuation<? super Unit> continuation);

    @Query("DELETE FROM messages WHERE publId = :pubId")
    Object removeByPubIdInChannel(String pubId, Continuation<? super Unit> continuation);

    @Query("DELETE FROM messages WHERE roomId = :chId AND publId in (:pubIds)")
    Object removeByPubIdInChannel(String chId, List<String> pubIds, Continuation<? super Unit> continuation);

    @Query("DELETE FROM messages WHERE userSender = :ownerId AND roomId = :ownerId")
    Object removedSelfMsgs(String ownerId, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM messages WHERE userSender != :userId and state = 2 and roomId == :roomId")
    Object unreadMessageByRoom(String roomId, String userId, Continuation<? super List<Message>> continuation);

    @Query("SELECT COUNT(*) FROM messages WHERE roomId = :roomId AND createAt >= (SELECT createAt FROM  messages INDEXED BY messages_createAt_index WHERE payload = '' AND userSender != :userId and state = 2 and roomId = :roomId ORDER BY createAt ASC LIMIT 1 )")
    Object unreadPositionMessageByRoom(String roomId, String userId, Continuation<? super Integer> continuation);

    @Update(onConflict = OnConflictStrategy.REPLACE)
    Object update(Message message, Continuation<? super Unit> continuation);

    @Query("UPDATE messages SET publId = :newId, state = 1 WHERE id = :oldId")
    Object updateChannelMessageId(String oldId, String newId, Continuation<? super Unit> continuation);

    @Query("UPDATE messages SET content = :newContent WHERE id = :id")
    Object updateContent(String id, String newContent, Continuation<? super Unit> continuation);

    @Query("UPDATE messages SET state = :state WHERE id = :id and state < :state")
    Object updateStatusProgressive(String id, int state, Continuation<? super Unit> continuation);

    @Query("UPDATE messages SET state = :state WHERE id in (:ids) and state < :state")
    Object updateStatusProgressive(List<String> state, int ids, Continuation<? super Unit> continuation);

    @Upsert
    Object upsert(Message message, Continuation<? super Unit> continuation);
}
