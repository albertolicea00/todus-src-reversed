package cu.todus.android.data.rest.entity;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * REST model of an entity's contact details (mail, phone, site).
 *
 * @obfuscated_class cu.todus.android.data.rest.entity.Contact
 */
@StabilityInferred(parameters = 1)
@Keep
public final class Contact {

    private final String mail;
    private final String phone;
    private final String site;

    public Contact(String mail, String phone, String site) {
        this.mail = Objects.requireNonNull(mail, "mail");
        this.phone = Objects.requireNonNull(phone, "phone");
        this.site = Objects.requireNonNull(site, "site");
    }

    public final String getMail() {
        return mail;
    }

    public final String getPhone() {
        return phone;
    }

    public final String getSite() {
        return site;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Contact)) {
            return false;
        }
        Contact that = (Contact) other;
        return Objects.equals(mail, that.mail)
                && Objects.equals(phone, that.phone)
                && Objects.equals(site, that.site);
    }

    @Override
    public int hashCode() {
        return ((mail.hashCode() * 31) + phone.hashCode()) * 31 + site.hashCode();
    }

    @Override
    public String toString() {
        return "Contact(mail=" + mail + ", phone=" + phone + ", site=" + site + ")";
    }
}
