package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Content holding the downloaded link preview of a message (attachment type 20).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.LinkInfoContent
 */
@Immutable
public final class LinkInfoContent extends Content {

    private final boolean downloadedInfo;
    private final LinkEntity linkEntity;

    public LinkInfoContent() {
        this(false, null);
    }

    public LinkInfoContent(boolean downloadedInfo, LinkEntity linkEntity) {
        super(20);
        this.downloadedInfo = downloadedInfo;
        this.linkEntity = linkEntity;
    }

    public boolean getDownloadedInfo() {
        return downloadedInfo;
    }

    public LinkEntity getLinkEntity() {
        return linkEntity;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkInfoContent)) {
            return false;
        }
        LinkInfoContent that = (LinkInfoContent) other;
        return downloadedInfo == that.downloadedInfo
                && Objects.equals(linkEntity, that.linkEntity);
    }

    @Override
    public int hashCode() {
        return (Boolean.hashCode(downloadedInfo) * 31)
                + (linkEntity == null ? 0 : linkEntity.hashCode());
    }

    @Override
    public String toString() {
        return "LinkInfoContent(downloadedInfo=" + downloadedInfo
                + ", linkEntity=" + linkEntity + ")";
    }
}
