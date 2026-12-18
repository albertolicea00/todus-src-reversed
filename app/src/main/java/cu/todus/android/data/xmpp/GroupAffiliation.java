package cu.todus.android.data.xmpp;

import java.util.Locale;

/**
 * Affiliation of a user within a group chat.
 *
 * @obfuscated_class cu.todus.android.data.xmpp.GroupAffiliation
 */
public enum GroupAffiliation {
    owner,
    member,
    admin,
    none;

    /**
     * Parses an affiliation name case-insensitively; returns {@code null} for a {@code null} input.
     * Unknown names throw {@link IllegalArgumentException} (as {@link #valueOf(String)} does).
     */
    public static GroupAffiliation fromString(String string) {
        if (string == null) {
            return null;
        }
        return valueOf(string.toLowerCase(Locale.ROOT));
    }
}
