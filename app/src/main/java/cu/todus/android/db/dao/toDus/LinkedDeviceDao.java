package cu.todus.android.db.dao.toDus;

import androidx.paging.PagingSource;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import cu.todus.android.data.db.entity.toDus.LinkedDevice;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/**
 * Room DAO for linked web/desktop sessions ({@code linked_device} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.LinkedDeviceDao
 */
@Dao
public interface LinkedDeviceDao {
    @Query("DELETE FROM 'linked_device'")
    Object cleanTable(Continuation<? super Unit> continuation);

    @Delete
    Object delete(LinkedDevice linkedDevice, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM 'linked_device' ORDER BY 'last_time' DESC")
    PagingSource<Integer, LinkedDevice> getAll();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insert(LinkedDevice linkedDevice, Continuation<? super Long> continuation);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insert(List<LinkedDevice> entities, Continuation<? super List<Long>> continuation);
}
