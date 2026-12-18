package cu.todus.android.db.dao.toDus;

import androidx.paging.PagingSource;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.RewriteQueriesToDropUnusedColumns;
import androidx.room.Update;
import androidx.room.Upsert;
import cu.todus.android.data.db.entity.toDus.Room;
import cu.todus.android.data.db.pojo.RoomItemView;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/**
 * Room DAO for chats, groups and channels ({@code rooms} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.RoomDao
 */
@Dao
@RewriteQueriesToDropUnusedColumns
public interface RoomDao {
    @Query("UPDATE rooms SET msgId = '', unreadMessages = 0  WHERE id = :uid")
    Object cleanRoomHistory(String uid, Continuation<? super Unit> continuation);

    @Query("DELETE FROM rooms WHERE id = :uid")
    Object delete(String uid, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM rooms r WHERE r.type == 2")
    Object getAllChannels(Continuation<? super List<Room>> continuation);

    @Query("SELECT * FROM rooms WHERE type != 2")
    Object getAllForSaves(Continuation<? super List<RoomItemView>> continuation);

    @Query("SELECT * FROM rooms r INDEXED BY rooms_pined_lastUpdate_index WHERE r.type != 0 AND r.name LIKE '%'||:filter||'%' AND ((r.msgId is not null AND not r.msgId ='') or ( r.type in (1, 2) AND not (r.version ='' AND r.type = 1))) order by r.pined desc, r.lastUpdate desc")
    PagingSource<Integer, RoomItemView> getAllGroupsAndChannels(String filter);

    @Query("SELECT * FROM rooms r INDEXED BY rooms_pined_lastUpdate_index WHERE ((r.msgId is not null AND not r.msgId ='') or ( r.type in (1, 2, 3) AND not (r.version ='' AND r.type = 1))) order by r.lastUpdate desc")
    Object getAllRoomList(Continuation<? super List<RoomItemView>> continuation);

    @Query("SELECT * FROM rooms r INDEXED BY rooms_pined_lastUpdate_index WHERE r.type in (:types) AND (r.secret != 1 AND r.name LIKE '%'||:filter||'%' AND ((r.msgId is not null AND not r.msgId ='') or ( r.type in (1, 2, 3) AND not (r.version ='' AND r.type = 1)))) order by r.pined desc, r.lastUpdate desc")
    PagingSource<Integer, RoomItemView> getAllRooms(String filter, List<Integer> types);

    @Query("SELECT * FROM rooms r INDEXED BY rooms_pined_lastUpdate_index WHERE r.type in (:types) AND ((r.type != 0 OR (r.config LIKE '%'||'unknown_ROOM'||'%' OR (SELECT EXISTS(SELECT * FROM contact c WHERE c.uid = r.id)) = 1)) AND r.secret != 1 AND r.name LIKE '%'||:filter||'%' AND ((r.msgId is not null AND not r.msgId ='') or ( r.type in (1, 2, 3) AND not (r.version ='' AND r.type = 1)))) order by r.pined desc, r.lastUpdate desc")
    PagingSource<Integer, RoomItemView> getAllRoomsWithRequestModeOn(String filter, List<Integer> types);

    @Query("SELECT * FROM rooms r INDEXED BY rooms_pined_lastUpdate_index WHERE r.isMuted == 1 AND r.name LIKE '%'||:filter||'%' order by r.pined desc, r.lastUpdate desc")
    PagingSource<Integer, RoomItemView> getMutedRooms(String filter);

    @Query("SELECT * FROM rooms WHERE type = 2")
    Object getMyChannels(Continuation<? super List<Room>> continuation);

    @Query("SELECT * FROM rooms r INDEXED BY rooms_pined_lastUpdate_index WHERE r.name LIKE '%'||:filter||'%' AND :filter != '' AND ((r.msgId is not null AND not r.msgId ='') or ( r.type in (1, 2) AND not (r.version ='' AND r.type = 1))) order by r.pined desc, r.lastUpdate desc")
    PagingSource<Integer, RoomItemView> getOpenRooms(String filter);

    @Query("SELECT * FROM rooms r INDEXED BY rooms_pined_lastUpdate_index WHERE (r.type == 0 AND (r.config NOT LIKE '%'||'unknown_ROOM'||'%' AND (SELECT EXISTS(SELECT * FROM contact c WHERE c.uid = r.id)) = 0)) AND (r.secret != 1 AND r.name LIKE '%'||:filter||'%' AND ((r.msgId is not null AND not r.msgId ='') or ( r.type in (1, 2, 3) AND not (r.version ='' AND r.type = 1)))) order by r.pined desc, r.lastUpdate desc")
    PagingSource<Integer, RoomItemView> getRequestRooms(String filter);

    @Query("SELECT COUNT(r.id) FROM rooms r WHERE (r.type == 0 AND (r.config NOT LIKE '%'||'unknown_ROOM'||'%' AND (SELECT EXISTS(SELECT * FROM contact c WHERE c.uid = r.id)) = 0)) AND (r.secret != 1 AND ((r.msgId is not null AND not r.msgId ='') or ( r.type in (1, 2, 3) AND not (r.version ='' AND r.type = 1)))) order by r.pined desc, r.lastUpdate desc")
    Flow<Integer> getRequestRoomsCount();

    @Query("SELECT * FROM rooms WHERE id = :uid")
    Object getRoomById(String uid, Continuation<? super Room> continuation);

    @Query("SELECT * FROM rooms WHERE id = :uid")
    Flow<Room> getRoomByIdFlow(String uid);

    @Query("SELECT * FROM rooms WHERE id = :uid")
    Object getRoomItemViewById(String uid, Continuation<? super RoomItemView> continuation);

    @Query("SELECT * FROM rooms r INDEXED BY rooms_pined_lastUpdate_index WHERE r.secret == 1 AND r.name LIKE '%'||:filter||'%' AND ((r.msgId is not null AND not r.msgId ='') or ( r.type in (1, 2, 3) AND not (r.version ='' AND r.type = 1))) order by r.pined desc, r.lastUpdate desc")
    PagingSource<Integer, RoomItemView> getSecretRooms(String filter);

    @Query("SELECT * FROM rooms WHERE secret = 1")
    Object getSecretRooms(Continuation<? super List<Room>> continuation);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insert(Room room, Continuation<? super Unit> continuation);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    Object insertIfNeed(Room room, Continuation<? super Long> continuation);

    @Query("UPDATE rooms SET pined = NOT pined  WHERE id = :uid")
    Object togglePin(String uid, Continuation<? super Unit> continuation);

    @Update
    Object update(Room room, Continuation<? super Unit> continuation);

    @Query("UPDATE rooms SET msgId = :msgId , lastUpdate = :lastUpdate WHERE id = :roomId")
    Object updateLastMessage(String roomId, String msgId, long lastUpdate, Continuation<? super Unit> continuation);

    @Upsert
    Object upsert(Room room, Continuation<? super Unit> continuation);
}
