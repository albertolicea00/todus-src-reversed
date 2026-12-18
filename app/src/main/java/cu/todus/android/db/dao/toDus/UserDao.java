package cu.todus.android.db.dao.toDus;

import androidx.paging.PagingSource;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.RewriteQueriesToDropUnusedColumns;
import androidx.room.Upsert;
import cu.todus.android.data.db.entity.toDus.User;
import cu.todus.android.data.db.pojo.Partner;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/**
 * Room DAO for known users ({@code user} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.UserDao
 */
@Dao
@RewriteQueriesToDropUnusedColumns
public interface UserDao {
    @Query("UPDATE user SET blocked = :newState WHERE uid = :uid")
    Object changeBlockState(boolean newState, String uid, Continuation<? super Unit> continuation);

    @Query("SELECT uid FROM user WHERE blocked = 1")
    Flow<List<String>> getAllBlocked();

    @Query("SELECT * FROM user WHERE uid != :ownerId AND  toDusId LIKE '%'||:filter||'%'")
    PagingSource<Integer, Partner> getAllPartners(String filter, String ownerId);

    @Query("SELECT * FROM user WHERE blocked = 1")
    PagingSource<Integer, Partner> getBlockedPartners();

    @Query("SELECT * FROM user WHERE uid =:userId")
    Object getById(String userId, Continuation<? super User> continuation);

    @Query("SELECT * FROM user WHERE toDusId =:toDusId")
    Object getByToDusId(String toDusId, Continuation<? super User> continuation);

    @Query("SELECT * FROM user WHERE uid != :ownerId AND alias LIKE '%'||:filter||'%' OR toDusId LIKE '%'||:filter||'%'")
    PagingSource<Integer, Partner> getOtherUsers(String filter, String ownerId);

    @Query("SELECT * FROM user WHERE uid =:userId")
    Object getPartnerById(String userId, Continuation<? super Partner> continuation);

    @Query("SELECT * FROM user WHERE uid =:userId")
    Flow<Partner> getPartnerByIdFlow(String userId);

    @Query("SELECT * FROM user WHERE username in (:numbers) LIMIT 1")
    Object getUserByPossibleNumbers(List<String> numbers, Continuation<? super User> continuation);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    Object insert(User user, Continuation<? super Unit> continuation);

    @Query("UPDATE user SET toDusId = :toDusId WHERE username = :userId")
    Object updateToDusId(String userId, String toDusId, Continuation<? super Unit> continuation);

    @Upsert
    Object upsert(User user, Continuation<? super Unit> continuation);

    @Upsert
    Object upsert(List<User> entities, Continuation<? super Unit> continuation);
}
