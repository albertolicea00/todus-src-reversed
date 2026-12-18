package cu.todus.android.db.dao.toDus;

import androidx.paging.PagingSource;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.RewriteQueriesToDropUnusedColumns;
import cu.todus.android.data.db.entity.toDus.Contact;
import cu.todus.android.data.db.pojo.Friend;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/**
 * Room DAO for phone-book contacts ({@code contact} table) and the friend list derived from them.
 *
 * @obfuscated_class cu.todus.android.db.dao.toDus.ContactDao
 */
@Dao
@RewriteQueriesToDropUnusedColumns
public interface ContactDao {
    @Query("DELETE FROM contact WHERE phone IN (:phones)")
    Object deleteByPhones(List<String> phones, Continuation<? super Unit> continuation);

    @Query("SELECT * FROM contact")
    Object getAll(Continuation<? super List<Contact>> continuation);

    @Query("SELECT * FROM contact WHERE state = 'uploaded'")
    Object getAllUploaded(Continuation<? super List<Contact>> continuation);

    @Query("SELECT * FROM contact WHERE state = 'waiting'")
    Object getAllWaiting(Continuation<? super List<Contact>> continuation);

    @Query("SELECT * FROM contact WHERE phone = :phone LIMIT 1")
    Object getByPhone(String phone, Continuation<? super Contact> continuation);

    @Query("\n        SELECT * FROM contact \n        WHERE NOT EXISTS (\n            SELECT 1 FROM user \n            WHERE user.username = contact.phone\n        )\n    ")
    Object getContactsNotInUser(Continuation<? super List<Contact>> continuation);

    @Query("SELECT * FROM contact WHERE uid = :friendId LIMIT 1")
    Object getFriendById(String friendId, Continuation<? super Friend> continuation);

    @Query("\n        SELECT c.* FROM contact as c \n        JOIN user as u ON c.uid = u.uid \n        WHERE c.uid != :ownerId \n        AND u.uid IS NOT NULL \n        AND (c.fName LIKE '%' || :filter || '%' OR c.phone LIKE '%' || :filter || '%') \n        ORDER BY c.fName COLLATE NOCASE ASC\n    ")
    PagingSource<Integer, Friend> getFriends(String filter, String ownerId);

    @Query("SELECT c.uid FROM contact c, user u WHERE u.uid == c.uid AND u.uid != :ownerId")
    Object getFriendsIds(String ownerId, Continuation<? super List<String>> continuation);

    @Query("SELECT COUNT(*) FROM contact WHERE phone IN (:list)")
    Object getIn(List<String> list, Continuation<? super Integer> continuation);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Object insert(List<Contact> entities, Continuation<? super Unit> continuation);

    @Query("UPDATE contact SET state = 'uploaded' WHERE phone IN (:contactPhones)")
    Object updatedToUploaded(List<String> contactPhones, Continuation<? super Unit> continuation);
}
