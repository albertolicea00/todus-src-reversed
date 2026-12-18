package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * Content describing a shared phone contact card (attachment type 6).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.ContactContent
 */
@Immutable
public final class ContactContent extends Content {

    private final String phone;
    private final String fName;
    private final String phoneType;
    private final String photo;

    public ContactContent() {
        this("", "", "", "");
    }

    public ContactContent(String phone, String fName, String phoneType, String photo) {
        super(6);
        this.phone = Objects.requireNonNull(phone, "phone");
        this.fName = Objects.requireNonNull(fName, "fName");
        this.phoneType = Objects.requireNonNull(phoneType, "phoneType");
        this.photo = Objects.requireNonNull(photo, "photo");
    }

    public String getPhone() {
        return phone;
    }

    public String getFName() {
        return fName;
    }

    public String getPhoneType() {
        return phoneType;
    }

    public String getPhoto() {
        return photo;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactContent)) {
            return false;
        }
        ContactContent that = (ContactContent) other;
        return Objects.equals(phone, that.phone)
                && Objects.equals(fName, that.fName)
                && Objects.equals(phoneType, that.phoneType)
                && Objects.equals(photo, that.photo);
    }

    @Override
    public int hashCode() {
        return (((((phone.hashCode() * 31) + fName.hashCode()) * 31) + phoneType.hashCode()) * 31)
                + photo.hashCode();
    }

    @Override
    public String toString() {
        return "ContactContent(phone=" + phone
                + ", fName=" + fName
                + ", phoneType=" + phoneType
                + ", photo=" + photo + ")";
    }
}
