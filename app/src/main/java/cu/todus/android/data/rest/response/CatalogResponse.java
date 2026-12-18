package cu.todus.android.data.rest.response;

import androidx.compose.runtime.internal.StabilityInferred;
import cu.todus.android.data.db.entity.cache.Product;
import java.util.List;
import java.util.Objects;

/**
 * Response wrapping a business catalogue (list of products).
 *
 * @obfuscated_class cu.todus.android.data.rest.response.CatalogResponse
 */
@StabilityInferred(parameters = 0)
public final class CatalogResponse {

    private final List<Product> catalog;

    public CatalogResponse(List<Product> catalog) {
        this.catalog = catalog;
    }

    public final List<Product> getCatalog() {
        return catalog;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CatalogResponse) && Objects.equals(catalog, ((CatalogResponse) other).catalog);
    }

    @Override
    public int hashCode() {
        return catalog == null ? 0 : catalog.hashCode();
    }

    @Override
    public String toString() {
        return "CatalogResponse(catalog=" + catalog + ")";
    }
}
