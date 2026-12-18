package cu.todus.android.db.dao.toDus;

import androidx.paging.PagingSource;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.RewriteQueriesToDropUnusedColumns;
import androidx.room.Update;
import androidx.room.Upsert;
import cu.todus.android.data.db.entity.toDus.Attachment;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/**
 * Room DAO for message attachments ({@code attachments} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.AttachmentDao
 */
@Dao
@RewriteQueriesToDropUnusedColumns
public interface AttachmentDao {
    @Delete
    Object deleteAll(List<Attachment> entities, Continuation<? super Unit> continuation);

    @Query("DELETE FROM attachments WHERE msg = :messageId")
    Object deleteByMsgId(String messageId, Continuation<? super Unit> continuation);

    @Query("UPDATE attachments SET state = 4 WHERE state = 6 AND type = 5 AND content LIKE '%'||:q||'%'")
    Object fixAttachmentsBadSaved(String q, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM attachments WHERE id = :attachmentId")
    Object getAttachmentById(String attachmentId, Continuation<? super Attachment> continuation);

    @Query("SELECT * FROM attachments WHERE id = :attachmentId")
    Flow<Attachment> getAttachmentByIdFlow(String attachmentId);

    @Query("SELECT * FROM attachments WHERE id in (:ids)")
    Flow<List<Attachment>> getAttachmentsFlow(List<String> ids);

    @Query("SELECT * FROM attachments WHERE msg = :messageId")
    Object getByMessageId(String messageId, Continuation<? super List<Attachment>> continuation);

    @Query("SELECT * FROM attachments WHERE msg = :messageId AND type = :type ")
    Object getByMessageIdAndType(String messageId, int type, Continuation<? super List<Attachment>> continuation);

    @Query("SELECT * FROM attachments WHERE type = :type")
    Object getByType(int type, Continuation<? super List<Attachment>> continuation);

    @Query("SELECT a.* FROM messages as m, attachments as a WHERE a.msg = m.id AND m.roomId = :roomId AND a.type = 1 AND (a.state = 6 OR a.state = 2) ORDER BY m.createAt DESC")
    PagingSource<Integer, Attachment> getImagesAttachmentsByRoomId(String roomId);

    @Query("SELECT a.* FROM messages as m, attachments as a WHERE a.msg = m.id AND m.roomId = :roomId AND a.type = 20 AND (a.state = 6 OR a.state = 2) ORDER BY m.createAt DESC")
    PagingSource<Integer, Attachment> getLinksAttachmentsByRoomId(String roomId);

    @Query("SELECT a.* FROM messages as m, attachments as a WHERE a.msg = m.id AND m.roomId = :roomId AND a.type = 2 AND (a.state = 6 OR a.state = 2) ORDER BY m.createAt DESC")
    PagingSource<Integer, Attachment> getVideosAttachmentsByRoomId(String roomId);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    Object insert(Attachment attachment, Continuation<? super Unit> continuation);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    Object insert(List<Attachment> entities, Continuation<? super Unit> continuation);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    Object insertAllIfNeeded(List<Attachment> entities, Continuation<? super Unit> continuation);

    @Query("DELETE FROM attachments WHERE id = :uid OR msg = :uid")
    Object removeById(String uid, Continuation<? super Unit> continuation);

    @Update
    Object update(Attachment attachment, Continuation<? super Unit> continuation);

    @Query("UPDATE attachments SET state =:state WHERE id = :attachmentId")
    Object updateAttachmentState(String attachmentId, int state, Continuation<? super Unit> continuation);

    @Upsert
    Object upsert(List<Attachment> entities, Continuation<? super Unit> continuation);
}
