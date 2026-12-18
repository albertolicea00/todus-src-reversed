package cu.todus.android.data.xmpp;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/**
 * Group chat (MUC) snapshot: member affiliations, room JID, version and configuration map.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.Muc
 */
@StabilityInferred(parameters = 0)
public final class Muc {

    private final Map<String, Integer> aff;
    private final String muc;
    private final String version;
    private final Map<String, String> config;

    public Muc() {
        this(Collections.emptyMap(), "", "", Collections.emptyMap());
    }

    public Muc(Map<String, Integer> aff, String muc, String version, Map<String, String> config) {
        this.aff = Objects.requireNonNull(aff, "aff");
        this.muc = Objects.requireNonNull(muc, "muc");
        this.version = Objects.requireNonNull(version, "version");
        this.config = Objects.requireNonNull(config, "config");
    }

    public Map<String, Integer> getAff() {
        return aff;
    }

    public String getMuc() {
        return muc;
    }

    public String getVersion() {
        return version;
    }

    public Map<String, String> getConfig() {
        return config;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Muc)) {
            return false;
        }
        Muc that = (Muc) other;
        return Objects.equals(aff, that.aff)
                && Objects.equals(muc, that.muc)
                && Objects.equals(version, that.version)
                && Objects.equals(config, that.config);
    }

    @Override
    public int hashCode() {
        return (((((aff.hashCode() * 31) + muc.hashCode()) * 31) + version.hashCode()) * 31) + config.hashCode();
    }

    @Override
    public String toString() {
        return "Muc(aff=" + aff + ", muc=" + muc + ", version=" + version + ", config=" + config + ")";
    }
}
