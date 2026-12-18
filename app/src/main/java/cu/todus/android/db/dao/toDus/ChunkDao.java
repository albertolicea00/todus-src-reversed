package cu.todus.android.db.dao.toDus;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.RewriteQueriesToDropUnusedColumns;
import cu.todus.android.data.db.entity.toDus.ChunkEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/**
 * Room DAO for chunks of large messages being reassembled ({@code message_chunks} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.ChunkDao
 */
@Dao
@RewriteQueriesToDropUnusedColumns
public interface ChunkDao {
    @Query("SELECT COUNT(*) FROM message_chunks WHERE originalMsgId = :msgId")
    Object countChunksForMsg(String msgId, Continuation<? super Integer> continuation);

    @Query("DELETE FROM message_chunks WHERE originalMsgId = :msgId")
    Object deleteChunksByMsgId(String msgId, Continuation<? super Unit> continuation);

    @Query("SELECT textContent FROM message_chunks WHERE originalMsgId = :msgId ORDER BY chunkIndex ASC")
    Object getAllChunksOrdered(String msgId, Continuation<? super List<String>> continuation);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insert(ChunkEntity chunkEntity, Continuation<? super Unit> continuation);
}
