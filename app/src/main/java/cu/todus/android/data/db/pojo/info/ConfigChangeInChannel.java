package cu.todus.android.data.db.pojo.info;

import androidx.compose.runtime.Immutable;
import java.util.HashMap;
import java.util.Objects;

/**
 * Informational payload describing a configuration change (name, subject, custom configs) in a channel,
 * between two room versions.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.info.ConfigChangeInChannel
 */
@Immutable
public final class ConfigChangeInChannel extends MessagePayload {

    private final String prevVersion;
    private final String version;
    private final String roomName;
    private final String subject;
    private final HashMap<String, String> customConfigs;

    public ConfigChangeInChannel(
            String prevVersion,
            String version,
            String roomName,
            String subject,
            HashMap<String, String> customConfigs
    ) {
        super(TYPE.CONFIG_CHANGE_IN_CHANNEL);
        this.prevVersion = Objects.requireNonNull(prevVersion, "prevVersion");
        this.version = Objects.requireNonNull(version, "version");
        this.roomName = roomName;
        this.subject = subject;
        this.customConfigs = customConfigs;
    }

    public String getPrevVersion() {
        return prevVersion;
    }

    public String getVersion() {
        return version;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getSubject() {
        return subject;
    }

    public HashMap<String, String> getCustomConfigs() {
        return customConfigs;
    }

    /** True when no name/subject changed and the custom-config map is present but empty. */
    public boolean isEmpty() {
        if (roomName != null && roomName.length() != 0) {
            return false;
        }
        return (subject == null || subject.length() == 0)
                && customConfigs != null
                && customConfigs.isEmpty();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigChangeInChannel)) {
            return false;
        }
        ConfigChangeInChannel that = (ConfigChangeInChannel) other;
        return Objects.equals(prevVersion, that.prevVersion)
                && Objects.equals(version, that.version)
                && Objects.equals(roomName, that.roomName)
                && Objects.equals(subject, that.subject)
                && Objects.equals(customConfigs, that.customConfigs);
    }

    @Override
    public int hashCode() {
        int result = prevVersion.hashCode();
        result = 31 * result + version.hashCode();
        result = 31 * result + (roomName == null ? 0 : roomName.hashCode());
        result = 31 * result + (subject == null ? 0 : subject.hashCode());
        result = 31 * result + (customConfigs == null ? 0 : customConfigs.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "ConfigChangeInChannel(prevVersion=" + prevVersion
                + ", version=" + version
                + ", roomName=" + roomName
                + ", subject=" + subject
                + ", customConfigs=" + customConfigs + ")";
    }
}
