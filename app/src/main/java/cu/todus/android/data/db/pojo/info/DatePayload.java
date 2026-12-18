package cu.todus.android.data.db.pojo.info;

import androidx.compose.runtime.Immutable;
import cu.todus.android.utils.DateFormatter;
import java.util.Date;
import java.util.Locale;

/**
 * Informational payload for a day-separator row in a chat, carrying the day's timestamp.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.info.DatePayload
 */
@Immutable
public final class DatePayload extends MessagePayload {

    /** Kotlin companion object (Java field name {@code Companion}; kept as {@code INSTANCE} like JADX output). */
    public static final Companion INSTANCE = new Companion();

    private final long date;

    public DatePayload(long date) {
        super(TYPE.DATE_PAYLOAD);
        this.date = date;
    }

    public long getDate() {
        return date;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DatePayload) && date == ((DatePayload) other).date;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(date);
    }

    @Override
    public String toString() {
        return "DatePayload(date=" + date + ")";
    }

    public static final class Companion {

        private Companion() {
        }

        /**
         * Deterministic id for the day-separator message of {@code roomId}:
         * lowercase(trim("d MMMM yyyy"-formatted date + roomId)).
         */
        public String generateMsgId(long date, String roomId) {
            java.util.Objects.requireNonNull(roomId, "roomId");
            String raw = DateFormatter.INSTANCE.format(new Date(date), DateFormatter.Template.STRING_DAY_MONTH_YEAR)
                    + roomId;
            return trim(raw).toLowerCase(Locale.ROOT);
        }

        /** Kotlin {@code CharSequence.trim()} semantics (strips Kotlin-whitespace from both ends). */
        private static String trim(String value) {
            int start = 0;
            int end = value.length() - 1;
            while (start <= end && isKotlinWhitespace(value.charAt(start))) {
                start++;
            }
            while (end >= start && isKotlinWhitespace(value.charAt(end))) {
                end--;
            }
            return value.substring(start, end + 1);
        }

        private static boolean isKotlinWhitespace(char c) {
            return Character.isWhitespace(c) || Character.isSpaceChar(c);
        }
    }
}
