package cu.todus.android.db.dao.toDus;

import androidx.paging.PagingSource;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.RewriteQueriesToDropUnusedColumns;
import androidx.room.Update;
import androidx.room.Upsert;
import cu.todus.android.data.db.entity.toDus.UserRoomJoin;
import cu.todus.android.data.db.pojo.RoomMember;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/**
 * Room DAO for group/channel membership rows ({@code user_room_join} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.UserRoomJoinDao
 */
@Dao
@RewriteQueriesToDropUnusedColumns
public interface UserRoomJoinDao {
    @Query("DELETE FROM user_room_join WHERE roomId = :roomId and userId not in (:usersId)")
    Object deleteNotIn(String roomId, List<String> usersId, Continuation<? super Unit> continuation);

    @Query("SELECT affiliation FROM user_room_join WHERE roomId =:roomId AND userId = :ownerId")
    Object getAffiliationByRoom(String roomId, String ownerId, Continuation<? super String> continuation);

    @Query("SELECT affiliation FROM user_room_join WHERE roomId =:roomId AND userId = :ownerId")
    Flow<String> getAffiliationByRoomFlow(String roomId, String ownerId);

    @Query("SELECT urj.userId FROM user_room_join AS urj LEFT JOIN user AS u ON urj.userId = u.uid WHERE u.uid IS NULL")
    Object getUsersForLoad(Continuation<? super List<String>> continuation);

    @Query("SELECT userId FROM user_room_join WHERE roomId = :roomId AND affiliation != 'none' ")
    Flow<List<String>> groupMemberIds(String roomId);

    @Query("SELECT * FROM user_room_join WHERE roomId =:roomId AND userId != :ownerId AND affiliation != 'none'")
    Object groupMembers(String roomId, String ownerId, Continuation<? super List<RoomMember>> continuation);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insert(UserRoomJoin userRoomJoin, Continuation<? super Unit> continuation);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    Object insertIfNeedIgnore(UserRoomJoin userRoomJoin, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM user_room_join WHERE roomId =:roomId AND userId != :ownerId AND affiliation != 'none' ORDER BY affiliation")
    PagingSource<Integer, RoomMember> roomMembers(String roomId, String ownerId);

    @Query("UPDATE user_room_join SET affiliation = 'none' where roomId = :roomId and userId = :userId")
    Object setAffiliationToNone(String roomId, String userId, Continuation<? super Unit> continuation);

    @Update
    Object update(UserRoomJoin userRoomJoin, Continuation<? super Unit> continuation);

    @Upsert
    Object upsert(UserRoomJoin userRoomJoin, Continuation<? super Unit> continuation);

    @Upsert
    Object upsert(List<UserRoomJoin> entities, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM user_room_join WHERE roomId = :roomId AND userId = :currentUser")
    Object userInRoom(String roomId, String currentUser, Continuation<? super UserRoomJoin> continuation);

    @Query("SELECT * FROM user_room_join WHERE roomId = :roomId AND userId = :currentUser")
    Object userInRoomDirect(String roomId, String currentUser, Continuation<? super UserRoomJoin> continuation);
}
