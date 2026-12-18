package cu.todus.android.data.db.pojo;

/**
 * Common read-only view over a user-like row (partner, friend, member, subscriber) used by list UIs.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.UserCommon
 */
public interface UserCommon {

    boolean exists();

    String getId();

    String getName();

    String getPicture();

    String getThumbnailPicture();
}
