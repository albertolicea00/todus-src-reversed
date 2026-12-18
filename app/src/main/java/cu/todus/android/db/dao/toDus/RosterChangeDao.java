package cu.todus.android.db.dao.toDus;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import cu.todus.android.data.db.entity.toDus.RosterChange;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/**
 * Room DAO for pending roster (contact list) changes awaiting server sync ({@code roster_change} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.RosterChangeDao
 */
@Dao
public interface RosterChangeDao {
    @Query("DELETE FROM roster_change WHERE synced = 1")
    Object clearSynced(Continuation<? super Unit> continuation);

    @Query("SELECT * FROM roster_change WHERE phone = :phone AND synced = 0 LIMIT 1")
    Object getPendingChangeForPhone(String phone, Continuation<? super RosterChange> continuation);

    @Query("SELECT * FROM roster_change WHERE synced = 0 ORDER BY timestamp ASC")
    Object getPendingChanges(Continuation<? super List<RosterChange>> continuation);

    @Query("SELECT COUNT(*) FROM roster_change WHERE synced = 0")
    Object getPendingCount(Continuation<? super Integer> continuation);

    @Query("SELECT * FROM roster_change WHERE phone = :phone AND changeType = 'delete' AND synced = 0 LIMIT 1")
    Object getPendingDeleteByPhone(String phone, Continuation<? super RosterChange> continuation);

    @Insert
    Object insert(RosterChange rosterChange, Continuation<? super Long> continuation);

    @Query("UPDATE roster_change SET synced = 1, targetVersion = :version WHERE id IN (:ids)")
    Object markAsSynced(List<Long> ids, int version, Continuation<? super Unit> continuation);

    @Update
    Object update(RosterChange rosterChange, Continuation<? super Unit> continuation);
}
