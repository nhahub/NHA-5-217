import com.depi.utils.ConfigReader;
import com.depi.utils.JsonDataReader;
import io.qameta.allure.*;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Epic("SauceDemo E-commerce")
@Feature("Inventory")
public class InventoryTest extends BaseTest {
    private static final JsonDataReader DATA = new JsonDataReader(ConfigReader.get("data.inventory"));

    @Test(description = "TC-INV-1: Products page shows the expected number of products")
    @Story("Product listing")
    @Severity(SeverityLevel.NORMAL)
    public void productsCountIsCorrect() {
        verify.assertEquals(loginAsStandardUser().getProductsCount(), DATA.getInt("expectedProductsCount"), "Number of products");
    }

    @Test(description = "TC-INV-2: Add product changes button to Remove and badge to 1")
    @Story("Add to cart")
    @Severity(SeverityLevel.CRITICAL)
    public void addProductUpdatesBadgeAndButton() {
        String product = DATA.getString("productToAdd");
        InventoryPage inventory = loginAsStandardUser().addProduct(product);
        verify.assertEquals(inventory.getCartCount(), 1, "Cart badge");
        verify.assertEquals(inventory.getButtonText(product), DATA.getString("buttons", "remove"), "Button text");
    }

    @Test(description = "TC-INV-3: Adding several products updates the badge count")
    @Story("Add to cart")
    @Severity(SeverityLevel.CRITICAL)
    public void addMultipleProducts() {
        List<String> products = DATA.getStringList("products");
        InventoryPage inventory = loginAsStandardUser().addProducts(products);
        verify.assertEquals(inventory.getCartCount(), products.size(), "Cart badge");
    }

    @Test(description = "TC-INV-4: Removing a product from Products page clears the badge")
    @Story("Remove from cart")
    @Severity(SeverityLevel.NORMAL)
    public void removeProductFromInventory() {
        String product = DATA.getString("productToAdd");
        InventoryPage inventory = loginAsStandardUser().addProduct(product).removeProduct(product);
        verify.assertEquals(inventory.getCartCount(), 0, "Cart badge");
        verify.assertEquals(inventory.getButtonText(product), DATA.getString("buttons", "add"), "Button text");
    }

    @Test(description = "TC-INV-5: Sort by name Z to A")
    @Story("Sorting")
    @Severity(SeverityLevel.MINOR)
    public void sortByNameZtoA() {
        List<String> names = loginAsStandardUser()
                .sortBy(DATA.getString("sortOptions", "nameZA"))
                .getProductNames();
        List<String> expected = new ArrayList<>(names);
        expected.sort(Collections.reverseOrder());
        verify.assertEquals(names, expected, "Names sorted Z to A");
    }

    @Test(description = "TC-INV-6: Sort by price low to high")
    @Story("Sorting")
    @Severity(SeverityLevel.MINOR)
    public void sortByPriceLowToHigh() {
        List<Double> prices = loginAsStandardUser()
                .sortBy(DATA.getString("sortOptions", "priceLowHigh"))
                .getProductPrices();
        List<Double> expected = new ArrayList<>(prices);
        expected.sort(Comparator.naturalOrder());
        verify.assertEquals(prices, expected, "Prices sorted low to high");
    }
}
