package cu.todus.android.db.dao.toDus;

import androidx.paging.PagingSource;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import cu.todus.android.data.db.entity.toDus.Sticker;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/**
 * Room DAO for individual stickers ({@code sticker} table).
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.StickerDao
 */
@Dao
public interface StickerDao {
    @Query("SELECT * FROM sticker WHERE favorite = 1 ORDER BY lastUse")
    PagingSource<Integer, Sticker> getFavoriteStickers();

    @Query("SELECT * FROM sticker WHERE lastUse != 0 ORDER BY lastUse LIMIT 10")
    PagingSource<Integer, Sticker> getRecentStickers();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insert(Sticker sticker, Continuation<? super Long> continuation);

    @Query("UPDATE sticker SET favorite = :status WHERE id = :id")
    Object onChangeStickerFavoriteStatus(String id, boolean status, Continuation<? super Unit> continuation);

    @Query("UPDATE sticker SET lastUse = :date WHERE id = :id")
    Object updateStickerLastUse(String id, long date, Continuation<? super Unit> continuation);
}
