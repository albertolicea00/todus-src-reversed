package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * One input step of a bot button template (title, label, input type and minimum lines).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.TemplateContent
 */
@Immutable
public final class TemplateContent {

    public static final String CONTACT_TYPE = "contact";
    public static final String NUMBER_TYPE = "number";
    public static final String TEXT_TYPE = "text";

    private final int step;
    private final String title;
    private final String label;
    private final String type;
    private final int minLines;

    public TemplateContent(int step, String title, String label, String type, int minLines) {
        this.step = step;
        this.title = Objects.requireNonNull(title, "title");
        this.label = Objects.requireNonNull(label, "label");
        this.type = Objects.requireNonNull(type, "type");
        this.minLines = minLines;
    }

    public int getStep() {
        return step;
    }

    public String getTitle() {
        return title;
    }

    public String getLabel() {
        return label;
    }

    public String getType() {
        return type;
    }

    public int getMinLines() {
        return minLines;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateContent)) {
            return false;
        }
        TemplateContent that = (TemplateContent) other;
        return step == that.step
                && Objects.equals(title, that.title)
                && Objects.equals(label, that.label)
                && Objects.equals(type, that.type)
                && minLines == that.minLines;
    }

    @Override
    public int hashCode() {
        return (((((((step * 31) + title.hashCode()) * 31) + label.hashCode()) * 31)
                + type.hashCode()) * 31) + minLines;
    }

    @Override
    public String toString() {
        return "TemplateContent(step=" + step
                + ", title=" + title
                + ", label=" + label
                + ", type=" + type
                + ", minLines=" + minLines + ")";
    }
}
