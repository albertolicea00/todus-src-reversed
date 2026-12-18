package cu.todus.android.data.xmpp;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.HashMap;
import java.util.Objects;

/**
 * Group chat configuration: room name, subject, version and custom configuration entries.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.GroupConfiguration
 */
@StabilityInferred(parameters = 0)
public final class GroupConfiguration {

    private final String roomName;
    private final String subject;
    private final String version;
    private final HashMap<String, String> customConfigs;

    public GroupConfiguration(String roomName, String subject, String version, HashMap<String, String> customConfigs) {
        this.roomName = Objects.requireNonNull(roomName, "roomName");
        this.subject = Objects.requireNonNull(subject, "subject");
        this.version = Objects.requireNonNull(version, "version");
        this.customConfigs = Objects.requireNonNull(customConfigs, "customConfigs");
    }

    public String getRoomName() {
        return roomName;
    }

    public String getSubject() {
        return subject;
    }

    public String getVersion() {
        return version;
    }

    public HashMap<String, String> getCustomConfigs() {
        return customConfigs;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupConfiguration)) {
            return false;
        }
        GroupConfiguration that = (GroupConfiguration) other;
        return Objects.equals(roomName, that.roomName)
                && Objects.equals(subject, that.subject)
                && Objects.equals(version, that.version)
                && Objects.equals(customConfigs, that.customConfigs);
    }

    @Override
    public int hashCode() {
        return (((((roomName.hashCode() * 31) + subject.hashCode()) * 31) + version.hashCode()) * 31)
                + customConfigs.hashCode();
    }

    @Override
    public String toString() {
        return "GroupConfiguration(roomName=" + roomName
                + ", subject=" + subject
                + ", version=" + version
                + ", customConfigs=" + customConfigs + ")";
    }
}
