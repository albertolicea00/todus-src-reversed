package cu.todus.android.data.xmpp;

import androidx.compose.runtime.Immutable;

/**
 * Follow relationship between the current user and another user, with follower/following counts.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.FollowState
 */
@Immutable
public final class FollowState {

    private final boolean isFollowed;
    private final boolean isFollowingU;
    private final int followersCount;
    private final int followingCount;

    public FollowState(boolean isFollowed, boolean isFollowingU, int followersCount, int followingCount) {
        this.isFollowed = isFollowed;
        this.isFollowingU = isFollowingU;
        this.followersCount = followersCount;
        this.followingCount = followingCount;
    }

    public boolean isFollowed() {
        return isFollowed;
    }

    public boolean isFollowingU() {
        return isFollowingU;
    }

    public int getFollowersCount() {
        return followersCount;
    }

    public int getFollowingCount() {
        return followingCount;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FollowState)) {
            return false;
        }
        FollowState that = (FollowState) other;
        return isFollowed == that.isFollowed
                && isFollowingU == that.isFollowingU
                && followersCount == that.followersCount
                && followingCount == that.followingCount;
    }

    @Override
    public int hashCode() {
        return (((((Boolean.hashCode(isFollowed) * 31) + Boolean.hashCode(isFollowingU)) * 31)
                + followersCount) * 31) + followingCount;
    }

    @Override
    public String toString() {
        return "FollowState(isFollowed=" + isFollowed
                + ", isFollowingU=" + isFollowingU
                + ", followersCount=" + followersCount
                + ", followingCount=" + followingCount + ")";
    }
}
