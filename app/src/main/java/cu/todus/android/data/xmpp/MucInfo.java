package cu.todus.android.data.xmpp;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/**
 * Group chat (MUC) details: room local part and server, version, configuration, admins,
 * affiliation count and the current user's affiliation.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.MucInfo
 */
@StabilityInferred(parameters = 0)
public final class MucInfo {

    private final String luser;
    private final String lserver;
    private final String version;
    private final Map<String, String> config;
    private final String[] admins;
    private final int cant_affs;
    private final String affiliation;

    /**
     * Kotlin default-argument form: {@code luser}, {@code lserver} and {@code version} default to "",
     * {@code config} to an empty map and {@code affiliation} to {@code "none"}.
     */
    public MucInfo(String[] admins, int cantAffs) {
        this("", "", "", Collections.emptyMap(), admins, cantAffs, "none");
    }

    public MucInfo(String luser, String lserver, String version, Map<String, String> config, String[] admins,
                   int cantAffs, String affiliation) {
        this.luser = Objects.requireNonNull(luser, "luser");
        this.lserver = Objects.requireNonNull(lserver, "lserver");
        this.version = Objects.requireNonNull(version, "version");
        this.config = Objects.requireNonNull(config, "config");
        this.admins = Objects.requireNonNull(admins, "admins");
        this.cant_affs = cantAffs;
        this.affiliation = Objects.requireNonNull(affiliation, "affiliation");
    }

    public String getLuser() {
        return luser;
    }

    public String getLserver() {
        return lserver;
    }

    public String getVersion() {
        return version;
    }

    public Map<String, String> getConfig() {
        return config;
    }

    public String[] getAdmins() {
        return admins;
    }

    public int getCant_affs() {
        return cant_affs;
    }

    public String getAffiliation() {
        return affiliation;
    }

    /** Note: compares {@code admins} by reference, as the Kotlin data class did. */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MucInfo)) {
            return false;
        }
        MucInfo that = (MucInfo) other;
        return Objects.equals(luser, that.luser)
                && Objects.equals(lserver, that.lserver)
                && Objects.equals(version, that.version)
                && Objects.equals(config, that.config)
                && Objects.equals(admins, that.admins)
                && cant_affs == that.cant_affs
                && Objects.equals(affiliation, that.affiliation);
    }

    @Override
    public int hashCode() {
        int result = luser.hashCode();
        result = result * 31 + lserver.hashCode();
        result = result * 31 + version.hashCode();
        result = result * 31 + config.hashCode();
        result = result * 31 + Arrays.hashCode(admins);
        result = result * 31 + cant_affs;
        result = result * 31 + affiliation.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return "MucInfo(luser=" + luser
                + ", lserver=" + lserver
                + ", version=" + version
                + ", config=" + config
                + ", admins=" + Arrays.toString(admins)
                + ", cant_affs=" + cant_affs
                + ", affiliation=" + affiliation + ")";
    }
}
