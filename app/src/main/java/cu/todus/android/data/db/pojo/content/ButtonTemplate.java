package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.List;
import java.util.Objects;

/**
 * Bot button template: a placeholder message built from a list of input steps.
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.ButtonTemplate
 */
@Immutable
public final class ButtonTemplate {

    private final String msgPlaceholder;
    private final List<TemplateContent> msgSteps;
    private final boolean autoSend;

    public ButtonTemplate(String msgPlaceholder, List<TemplateContent> msgSteps) {
        this(msgPlaceholder, msgSteps, false);
    }

    public ButtonTemplate(String msgPlaceholder, List<TemplateContent> msgSteps, boolean autoSend) {
        this.msgPlaceholder = Objects.requireNonNull(msgPlaceholder, "msgPlaceholder");
        this.msgSteps = Objects.requireNonNull(msgSteps, "msgSteps");
        this.autoSend = autoSend;
    }

    public String getMsgPlaceholder() {
        return msgPlaceholder;
    }

    public List<TemplateContent> getMsgSteps() {
        return msgSteps;
    }

    public boolean getAutoSend() {
        return autoSend;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonTemplate)) {
            return false;
        }
        ButtonTemplate that = (ButtonTemplate) other;
        return Objects.equals(msgPlaceholder, that.msgPlaceholder)
                && Objects.equals(msgSteps, that.msgSteps)
                && autoSend == that.autoSend;
    }

    @Override
    public int hashCode() {
        return (((msgPlaceholder.hashCode() * 31) + msgSteps.hashCode()) * 31)
                + Boolean.hashCode(autoSend);
    }

    @Override
    public String toString() {
        return "ButtonTemplate(msgPlaceholder=" + msgPlaceholder
                + ", msgSteps=" + msgSteps
                + ", autoSend=" + autoSend + ")";
    }
}
