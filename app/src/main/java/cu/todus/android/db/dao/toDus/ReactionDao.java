package cu.todus.android.db.dao.toDus;

import androidx.paging.PagingSource;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import cu.todus.android.data.db.entity.toDus.Reaction;
import cu.todus.android.data.db.pojo.ReactionWithPartner;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/**
 * Room DAO for reactions to messages and statuses ({@code reaction} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.ReactionDao
 */
@Dao
public interface ReactionDao {
    @Query("DELETE FROM reaction WHERE createdAt <= :actualTime AND entity LIKE '%'||:q")
    Object deleteAfter(long actualTime, String q, Continuation<? super Unit> continuation);

    @Query("DELETE FROM reaction")
    Object deleteAll(Continuation<? super Unit> continuation);

    @Query("DELETE FROM reaction WHERE entity = :entity")
    Object deleteByEntity(String entity, Continuation<? super Unit> continuation);

    @Query("DELETE FROM reaction WHERE id = :id")
    Object deleteById(String id, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM reaction WHERE entity = :entity")
    Object getReactionByEntity(String entity, Continuation<? super Reaction> continuation);

    @Query("SELECT * FROM reaction WHERE entity = :entity AND userId = :ownerId")
    Flow<Reaction> getReactionsByEntityFlow(String entity, String ownerId);

    @Query("SELECT * FROM reaction WHERE entity = :entityId order by createdAt DESC")
    PagingSource<Integer, ReactionWithPartner> getReactionsByEntityId(String entityId);

    @Query("SELECT * FROM reaction WHERE id = :reactionId")
    Object getReactionsById(String reactionId, Continuation<? super Reaction> continuation);

    @Query("SELECT COUNT(*) FROM reaction WHERE entity = :entity")
    Flow<Integer> getReactionsCountByEntityFlow(String entity);

    @Query("SELECT * FROM reaction WHERE reactionState = 1 LIMIT 1")
    Flow<Reaction> getUnsentReaction();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insert(Reaction reaction, Continuation<? super Long> continuation);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    Object insertOrIgnore(Reaction reaction, Continuation<? super Long> continuation);

    @Query("UPDATE reaction SET reactionState = 0 WHERE id = :id")
    Object setReactionAsSent(String id, Continuation<? super Unit> continuation);
}
