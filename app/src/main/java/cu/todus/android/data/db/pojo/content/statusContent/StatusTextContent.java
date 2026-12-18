package cu.todus.android.data.db.pojo.content.statusContent;

import androidx.compose.runtime.Immutable;
import cu.todus.android.data.db.pojo.content.Content;
import java.util.Objects;

/**
 * Status (story) content consisting of styled text (attachment type 26).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.statusContent.StatusTextContent
 */
@Immutable
public final class StatusTextContent extends Content {

    private final String textContent;
    private final int fontColor;
    private final int backgroundColor;
    private final int fontType;

    public StatusTextContent(String textContent, int fontColor, int backgroundColor, int fontType) {
        super(26);
        this.textContent = Objects.requireNonNull(textContent, "textContent");
        this.fontColor = fontColor;
        this.backgroundColor = backgroundColor;
        this.fontType = fontType;
    }

    public String getTextContent() {
        return textContent;
    }

    public int getFontColor() {
        return fontColor;
    }

    public int getBackgroundColor() {
        return backgroundColor;
    }

    public int getFontType() {
        return fontType;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatusTextContent)) {
            return false;
        }
        StatusTextContent that = (StatusTextContent) other;
        return Objects.equals(textContent, that.textContent)
                && fontColor == that.fontColor
                && backgroundColor == that.backgroundColor
                && fontType == that.fontType;
    }

    @Override
    public int hashCode() {
        return (((((textContent.hashCode() * 31) + fontColor) * 31) + backgroundColor) * 31) + fontType;
    }

    @Override
    public String toString() {
        return "StatusTextContent(textContent=" + textContent
                + ", fontColor=" + fontColor
                + ", backgroundColor=" + backgroundColor
                + ", fontType=" + fontType + ")";
    }
}
