package cu.todus.android.data.xmpp;

import androidx.compose.runtime.internal.StabilityInferred;
import cu.todus.android.data.db.entity.toDus.UserRoomJoin;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Channel metadata as returned by the channel info IQs (name, subject, link, picture, visibility,
 * subscriber count, own affiliation and rights).
 *
 * <p>The Kotlin property {@code public} is stored in the field {@code isPublic} because
 * {@code public} is a reserved word in Java; the accessor keeps its original name {@code getPublic()}.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.ChannelInfo
 */
@StabilityInferred(parameters = 0)
public final class ChannelInfo {

    private String id;
    private final String name;
    private final String created;
    private final String subject;
    private final String link;
    private final String picUrl;
    private final String pictureThumbnail;
    private final int isPublic;
    private final int subs;
    private final String aff;
    private final List<String> rights;
    private final String version;

    public ChannelInfo() {
        this("", "", "", "", "", "", "", -1, -1, UserRoomJoin.AFFILIATION_MEMBER, new ArrayList<>(), "");
    }

    public ChannelInfo(String id, String name, String created, String subject, String link, String picUrl,
                       String pictureThumbnail, int isPublic, int subs, String aff, List<String> rights,
                       String version) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = Objects.requireNonNull(name, "name");
        this.created = Objects.requireNonNull(created, "created");
        this.subject = Objects.requireNonNull(subject, "subject");
        this.link = Objects.requireNonNull(link, "link");
        this.picUrl = Objects.requireNonNull(picUrl, "picUrl");
        this.pictureThumbnail = Objects.requireNonNull(pictureThumbnail, "pictureThumbnail");
        this.isPublic = isPublic;
        this.subs = subs;
        this.aff = Objects.requireNonNull(aff, "aff");
        this.rights = Objects.requireNonNull(rights, "rights");
        this.version = Objects.requireNonNull(version, "version");
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = Objects.requireNonNull(id, "<set-?>");
    }

    public String getName() {
        return name;
    }

    public String getCreated() {
        return created;
    }

    public String getSubject() {
        return subject;
    }

    public String getLink() {
        return link;
    }

    public String getPicUrl() {
        return picUrl;
    }

    public String getPictureThumbnail() {
        return pictureThumbnail;
    }

    public int getPublic() {
        return isPublic;
    }

    public int getSubs() {
        return subs;
    }

    public String getAff() {
        return aff;
    }

    public List<String> getRights() {
        return rights;
    }

    public String getVersion() {
        return version;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelInfo)) {
            return false;
        }
        ChannelInfo that = (ChannelInfo) other;
        return Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(created, that.created)
                && Objects.equals(subject, that.subject)
                && Objects.equals(link, that.link)
                && Objects.equals(picUrl, that.picUrl)
                && Objects.equals(pictureThumbnail, that.pictureThumbnail)
                && isPublic == that.isPublic
                && subs == that.subs
                && Objects.equals(aff, that.aff)
                && Objects.equals(rights, that.rights)
                && Objects.equals(version, that.version);
    }

    @Override
    public int hashCode() {
        int result = id.hashCode();
        result = result * 31 + name.hashCode();
        result = result * 31 + created.hashCode();
        result = result * 31 + subject.hashCode();
        result = result * 31 + link.hashCode();
        result = result * 31 + picUrl.hashCode();
        result = result * 31 + pictureThumbnail.hashCode();
        result = result * 31 + isPublic;
        result = result * 31 + subs;
        result = result * 31 + aff.hashCode();
        result = result * 31 + rights.hashCode();
        result = result * 31 + version.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return "ChannelInfo(id=" + id
                + ", name=" + name
                + ", created=" + created
                + ", subject=" + subject
                + ", link=" + link
                + ", picUrl=" + picUrl
                + ", pictureThumbnail=" + pictureThumbnail
                + ", public=" + isPublic
                + ", subs=" + subs
                + ", aff=" + aff
                + ", rights=" + rights
                + ", version=" + version + ")";
    }
}
