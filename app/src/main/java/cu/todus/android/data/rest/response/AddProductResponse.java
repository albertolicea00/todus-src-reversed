package cu.todus.android.data.rest.response;

import androidx.compose.runtime.internal.StabilityInferred;

/**
 * Response returned after creating a catalogue product (product id and version).
 *
 * @obfuscated_class cu.todus.android.data.rest.response.AddProductResponse
 */
@StabilityInferred(parameters = 1)
public final class AddProductResponse {

    private final int id;
    private final int version;

    public AddProductResponse(int id, int version) {
        this.id = id;
        this.version = version;
    }

    public final int getId() {
        return id;
    }

    public final int getVersion() {
        return version;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddProductResponse)) {
            return false;
        }
        AddProductResponse that = (AddProductResponse) other;
        return id == that.id && version == that.version;
    }

    @Override
    public int hashCode() {
        return id * 31 + version;
    }

    @Override
    public String toString() {
        return "AddProductResponse(id=" + id + ", version=" + version + ")";
    }
}
