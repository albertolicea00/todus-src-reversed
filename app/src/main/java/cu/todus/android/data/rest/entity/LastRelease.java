package cu.todus.android.data.rest.entity;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * REST model of the latest published APK release (apklis.cu update check).
 *
 * @obfuscated_class cu.todus.android.data.rest.entity.LastRelease
 */
@StabilityInferred(parameters = 1)
public final class LastRelease {

    private final long id;
    private final String apk_file;
    private final long version_code;
    private final String version_name;
    private final String changelog;
    private final String human_readable_size;
    private final String sha256;

    public LastRelease(long id, String apk_file, long version_code, String version_name, String changelog,
            String human_readable_size, String sha256) {
        this.id = id;
        this.apk_file = Objects.requireNonNull(apk_file, "apk_file");
        this.version_code = version_code;
        this.version_name = Objects.requireNonNull(version_name, "version_name");
        this.changelog = Objects.requireNonNull(changelog, "changelog");
        this.human_readable_size = Objects.requireNonNull(human_readable_size, "human_readable_size");
        this.sha256 = Objects.requireNonNull(sha256, "sha256");
    }

    public final long getId() {
        return id;
    }

    public final String getApk_file() {
        return apk_file;
    }

    public final long getVersion_code() {
        return version_code;
    }

    public final String getVersion_name() {
        return version_name;
    }

    public final String getChangelog() {
        return changelog;
    }

    public final String getHuman_readable_size() {
        return human_readable_size;
    }

    public final String getSha256() {
        return sha256;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastRelease)) {
            return false;
        }
        LastRelease that = (LastRelease) other;
        return id == that.id
                && Objects.equals(apk_file, that.apk_file)
                && version_code == that.version_code
                && Objects.equals(version_name, that.version_name)
                && Objects.equals(changelog, that.changelog)
                && Objects.equals(human_readable_size, that.human_readable_size)
                && Objects.equals(sha256, that.sha256);
    }

    @Override
    public int hashCode() {
        int result = Long.hashCode(id);
        result = result * 31 + apk_file.hashCode();
        result = result * 31 + Long.hashCode(version_code);
        result = result * 31 + version_name.hashCode();
        result = result * 31 + changelog.hashCode();
        result = result * 31 + human_readable_size.hashCode();
        result = result * 31 + sha256.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return "LastRelease(id=" + id
                + ", apk_file=" + apk_file
                + ", version_code=" + version_code
                + ", version_name=" + version_name
                + ", changelog=" + changelog
                + ", human_readable_size=" + human_readable_size
                + ", sha256=" + sha256 + ")";
    }
}
