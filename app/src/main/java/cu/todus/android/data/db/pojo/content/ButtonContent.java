package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Content describing an interactive bot button and the command it sends (attachment type 21).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.ButtonContent
 */
@Immutable
public class ButtonContent extends Content {

    private final String btnTitle;
    private final String btnDesc;
    private final String msgCmd;
    private final String msgContent;
    private final float btnSize;

    public ButtonContent() {
        this("", "", "", "", 0.82f);
    }

    public ButtonContent(String btnTitle, String btnDesc, String msgCmd, String msgContent, float btnSize) {
        super(21);
        this.btnTitle = Objects.requireNonNull(btnTitle, "btnTitle");
        this.btnDesc = Objects.requireNonNull(btnDesc, "btnDesc");
        this.msgCmd = Objects.requireNonNull(msgCmd, "msgCmd");
        this.msgContent = Objects.requireNonNull(msgContent, "msgContent");
        this.btnSize = btnSize;
    }

    public final String getBtnTitle() {
        return btnTitle;
    }

    public final String getBtnDesc() {
        return btnDesc;
    }

    public final String getMsgCmd() {
        return msgCmd;
    }

    public final String getMsgContent() {
        return msgContent;
    }

    public final float getBtnSize() {
        return btnSize;
    }
}
