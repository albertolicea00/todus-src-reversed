package cu.todus.android.data.rest.response;

import androidx.compose.runtime.internal.StabilityInferred;
import cu.todus.android.data.db.entity.cache.Product;
import java.util.List;
import java.util.Objects;

/**
 * Response wrapping a filtered list of catalogue products.
 *
 * @obfuscated_class cu.todus.android.data.rest.response.CatalogFilteredResponse
 */
@StabilityInferred(parameters = 0)
public final class CatalogFilteredResponse {

    private final List<Product> products;

    public CatalogFilteredResponse(List<Product> products) {
        this.products = products;
    }

    public final List<Product> getProducts() {
        return products;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CatalogFilteredResponse) && Objects.equals(products, ((CatalogFilteredResponse) other).products);
    }

    @Override
    public int hashCode() {
        return products == null ? 0 : products.hashCode();
    }

    @Override
    public String toString() {
        return "CatalogFilteredResponse(products=" + products + ")";
    }
}
