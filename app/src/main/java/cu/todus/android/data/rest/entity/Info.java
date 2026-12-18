package cu.todus.android.data.rest.entity;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Objects;

/**
 * REST model of an entity's public info (alias, contact, description, name).
 *
 * @obfuscated_class cu.todus.android.data.rest.entity.Info
 */
@StabilityInferred(parameters = 1)
@Keep
public final class Info {

    private final String alias;
    private final Contact contact;
    private final String description;
    private final String name;

    public Info(String alias, Contact contact, String description, String name) {
        this.alias = Objects.requireNonNull(alias, "alias");
        this.contact = Objects.requireNonNull(contact, "contact");
        this.description = Objects.requireNonNull(description, "description");
        this.name = Objects.requireNonNull(name, "name");
    }

    public final String getAlias() {
        return alias;
    }

    public final Contact getContact() {
        return contact;
    }

    public final String getDescription() {
        return description;
    }

    public final String getName() {
        return name;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Info)) {
            return false;
        }
        Info that = (Info) other;
        return Objects.equals(alias, that.alias)
                && Objects.equals(contact, that.contact)
                && Objects.equals(description, that.description)
                && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        int result = alias.hashCode();
        result = result * 31 + contact.hashCode();
        result = result * 31 + description.hashCode();
        result = result * 31 + name.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return "Info(alias=" + alias
                + ", contact=" + contact
                + ", description=" + description
                + ", name=" + name + ")";
    }
}
