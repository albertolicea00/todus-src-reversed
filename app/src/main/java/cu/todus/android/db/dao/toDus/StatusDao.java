package cu.todus.android.db.dao.toDus;

import androidx.paging.PagingSource;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import cu.todus.android.data.db.entity.toDus.Status;
import cu.todus.android.data.db.pojo.StatusWithPartnersOrRooms;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/**
 * Room DAO for user statuses/stories ({@code status} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.StatusDao
 */
@Dao
public interface StatusDao {
    @Query("UPDATE status SET uploadState = :newSate WHERE id = :id")
    Object changeStatusState(String id, int newSate, Continuation<? super Unit> continuation);

    @Query("DELETE FROM status WHERE createdAt <= :actualTime")
    Object deleteAfter(long actualTime, Continuation<? super Unit> continuation);

    @Query("DELETE FROM status WHERE id = :id")
    Object deleteById(String id, Continuation<? super Unit> continuation);

    @Query("DELETE FROM status WHERE repliedId = :repliedId")
    Object deleteByRepliedId(String repliedId, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM status WHERE createdAt <= :actualTime")
    Object getAfter(long actualTime, Continuation<? super List<Status>> continuation);

    @Query("SELECT COUNT(*) FROM status WHERE seen = 0 AND repliedId != :ownerId")
    Flow<Integer> getIfThereAreNewUnseenStatus(String ownerId);

    @Query("SELECT id FROM status WHERE repliedId == :repliedId ORDER BY seen, createdAt DESC LIMIT 1")
    Object getLastStatusId(String repliedId, Continuation<? super String> continuation);

    @Query("SELECT id FROM status WHERE uploadState == 6 AND repliedId != :ownerId ORDER BY closed DESC, createdAt ASC")
    Object getOtherStatusList(String ownerId, Continuation<? super List<String>> continuation);

    @Query("SELECT * FROM (SELECT * FROM status WHERE id != :first AND uploadState == 6 AND repliedId != :ownerId AND closed = 0 \nUNION ALL\nSELECT * FROM status WHERE id != :first AND uploadState == 6 AND repliedId != :ownerId AND closed = 1) LIMIT :limit OFFSET :offset")
    Object getOtherStatusListPaginated(String first, String ownerId, int limit, int offset, Continuation<? super List<StatusWithPartnersOrRooms>> continuation);

    @Query("SELECT (SELECT COUNT(*) FROM status WHERE repliedId != :ownerId) - COUNT(*) FROM status WHERE repliedId != :ownerId AND createdAt >= (SELECT createdAt FROM status WHERE repliedId != :ownerId AND id = :statusId ORDER BY closed, createdAt DESC LIMIT 1)")
    Object getOtherStatusPosition(String ownerId, String statusId, Continuation<? super Integer> continuation);

    @Query("SELECT id FROM status WHERE repliedId = :ownerId ORDER BY createdAt DESC")
    Object getOwnerStatusList(String ownerId, Continuation<? super List<String>> continuation);

    @Query("SELECT COUNT(*) FROM status WHERE repliedId == :ownerId AND createdAt >= (SELECT createdAt FROM status WHERE repliedId == :ownerId AND id = :statusId ORDER BY createdAt ASC LIMIT 1)")
    Object getOwnerStatusPosition(String ownerId, String statusId, Continuation<? super Integer> continuation);

    @Query("SELECT repliedId FROM status WHERE seen = 0 AND repliedId != :ownerId LIMIT 50")
    Flow<List<String>> getRoomsWithStatusUnseen(String ownerId);

    @Query("SELECT * FROM status WHERE uploadState != 7 AND id = :statusId LIMIT 1")
    Object getStatusById(String statusId, Continuation<? super Status> continuation);

    @Query("SELECT * FROM status WHERE id == :statusId LIMIT 1")
    Object getStatusFullDataById(String statusId, Continuation<? super StatusWithPartnersOrRooms> continuation);

    @Query("SELECT * FROM status WHERE uploadState = 1 LIMIT 1")
    Flow<Status> getUnsentStatus();

    @Query("SELECT * FROM status WHERE uploadState = 5 AND content LIKE '%'||:getUrl||'%' AND type = 'video_type' LIMIT 1")
    Object getVideoStatusNotProcessed(String getUrl, Continuation<? super Status> continuation);

    @Query("SELECT id FROM status WHERE uploadState = 2 AND repliedId = :ownerId AND type not in ('text_type')")
    Object getWaitingForUploadStatuses(String ownerId, Continuation<? super List<String>> continuation);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insert(Status status, Continuation<? super Long> continuation);

    @Query("SELECT * FROM status WHERE repliedId = :ownerId ORDER BY createdAt DESC LIMIT 1")
    Object myLastStatus(String ownerId, Continuation<? super Status> continuation);

    @Query("SELECT COUNT(*) FROM status WHERE uploadState != 7 AND repliedId != :ownerId")
    Flow<Integer> otherStatusCount(String ownerId);

    @Query("SELECT * FROM status WHERE uploadState == 6 AND repliedId != :ownerId ORDER BY closed, createdAt DESC")
    PagingSource<Integer, StatusWithPartnersOrRooms> otherStatusPaging(String ownerId);

    @Query("SELECT * FROM status WHERE uploadState == 6 AND repliedId != :ownerId ORDER BY closed DESC, createdAt ASC")
    PagingSource<Integer, StatusWithPartnersOrRooms> otherStatusPagingInverted(String ownerId);

    @Query("SELECT * FROM status WHERE uploadState != 7 AND repliedId = :ownerId ORDER BY createdAt DESC LIMIT 1")
    Flow<StatusWithPartnersOrRooms> ownerLastStatus(String ownerId);

    @Query("SELECT * FROM status WHERE repliedId = :ownerId ORDER BY createdAt DESC")
    PagingSource<Integer, StatusWithPartnersOrRooms> ownerStatusPaging(String ownerId);

    @Query("UPDATE status SET uploadState = 7 WHERE uploadState = 3 AND repliedId != :ownerId")
    Object prepareToRetryStatusWithError(String ownerId, Continuation<? super Unit> continuation);

    @Query("UPDATE status SET uploadState = 2 WHERE (uploadState = 3 OR uploadState = 4) AND repliedId = :ownerId AND type not in ('text_type')")
    Object prepareToSendStatusWithError(String ownerId, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM status WHERE uploadState == 6 AND repliedId == :profileUid ORDER BY closed, createdAt DESC")
    PagingSource<Integer, StatusWithPartnersOrRooms> profileStatusPaging(String profileUid);

    @Query("UPDATE status SET closed = seen WHERE closed != seen")
    Object setAsClosed(Continuation<? super Unit> continuation);

    @Query("UPDATE status SET isDelete = 1, uploadState = 1 WHERE id = :id")
    Object setAsDeleted(String id, Continuation<? super Unit> continuation);

    @Query("UPDATE status SET seen = 1 WHERE id = :statusId")
    Object setAsSeen(String statusId, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM status WHERE uploadState == 7 ORDER BY createdAt DESC LIMIT 1")
    Flow<Status> statusToDownload();

    @Query("SELECT * FROM status WHERE repliedId = :ownerId AND uploadState = 1 ORDER BY createdAt DESC LIMIT 1")
    Flow<Status> statusToUpload(String ownerId);

    @Update
    Object update(Status status, Continuation<? super Unit> continuation);
}
