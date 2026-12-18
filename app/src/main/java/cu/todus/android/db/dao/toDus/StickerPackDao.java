package cu.todus.android.db.dao.toDus;

import androidx.paging.PagingSource;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import cu.todus.android.data.db.entity.toDus.StickerPack;
import cu.todus.android.data.db.pojo.StickerGroup;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/**
 * Room DAO for sticker packs ({@code stickerPack} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.StickerPackDao
 */
@Dao
public interface StickerPackDao {
    @Query("DELETE FROM 'stickerPack' WHERE name = :id")
    Object deleteById(String id, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM stickerPack ORDER by createAt DESC")
    PagingSource<Integer, StickerGroup> getStickerGroups();

    @Query("SELECT name FROM stickerPack")
    Flow<List<String>> getStickerIds();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insert(StickerPack stickerPack, Continuation<? super Long> continuation);
}
