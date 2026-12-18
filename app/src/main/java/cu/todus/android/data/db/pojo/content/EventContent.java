package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Content describing a shared calendar event with its ICS payload (attachment type 8).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.EventContent
 */
@Immutable
public final class EventContent extends Content {

    private final String title;
    private final String ics;
    private final long start;
    private final long end;
    private final boolean allDay;

    public EventContent() {
        this("", "", 0L, 0L, false);
    }

    public EventContent(String title, String ics, long start, long end, boolean allDay) {
        super(8);
        this.title = Objects.requireNonNull(title, "title");
        this.ics = Objects.requireNonNull(ics, "ics");
        this.start = start;
        this.end = end;
        this.allDay = allDay;
    }

    public String getTitle() {
        return title;
    }

    public String getIcs() {
        return ics;
    }

    public long getStart() {
        return start;
    }

    public long getEnd() {
        return end;
    }

    public boolean getAllDay() {
        return allDay;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventContent)) {
            return false;
        }
        EventContent that = (EventContent) other;
        return Objects.equals(title, that.title)
                && Objects.equals(ics, that.ics)
                && start == that.start
                && end == that.end
                && allDay == that.allDay;
    }

    @Override
    public int hashCode() {
        return (((((((title.hashCode() * 31) + ics.hashCode()) * 31) + Long.hashCode(start)) * 31)
                + Long.hashCode(end)) * 31) + Boolean.hashCode(allDay);
    }

    @Override
    public String toString() {
        return "EventContent(title=" + title
                + ", ics=" + ics
                + ", start=" + start
                + ", end=" + end
                + ", allDay=" + allDay + ")";
    }
}
