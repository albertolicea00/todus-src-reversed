package cu.todus.android.db.dao.toDus;

import androidx.paging.PagingSource;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.RewriteQueriesToDropUnusedColumns;
import cu.todus.android.data.db.entity.toDus.MarkerAction;
import cu.todus.android.data.db.pojo.MarkerWithPartner;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/**
 * Room DAO for chat marker actions (receipts) pending or received ({@code marker} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.MarkerActionDao
 */
@Dao
@RewriteQueriesToDropUnusedColumns
public interface MarkerActionDao {
    @Delete
    Object delete(MarkerAction markerAction, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM marker WHERE uid = :uid")
    Object getMarker(String uid, Continuation<? super MarkerAction> continuation);

    @Query("SELECT * FROM marker WHERE msg = :msgId AND marker IN (4, 5) ORDER BY marker DESC, createdAt DESC")
    PagingSource<Integer, MarkerWithPartner> getMarkerFromMsg(String msgId);

    @Query("SELECT * FROM marker WHERE marker NOT IN (4, 5) LIMIT 1")
    Flow<MarkerAction> getMarkerToSend();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insertOrReplace(MarkerAction markerAction, Continuation<? super Unit> continuation);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insertOrReplace(List<MarkerAction> entities, Continuation<? super Unit> continuation);
}
