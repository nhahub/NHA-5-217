import com.depi.utils.ConfigReader;
import com.depi.utils.JsonDataReader;
import io.qameta.allure.*;
import org.testng.annotations.Test;

import java.util.List;

@Epic("SauceDemo E-commerce")
@Feature("Cart")
public class CartTest extends BaseTest {
    private static final JsonDataReader DATA = new JsonDataReader(ConfigReader.get("data.cart"));

    @Test(description = "TC-CART-1: Cart lists exactly the added products")
    @Story("View cart")
    @Severity(SeverityLevel.CRITICAL)
    public void cartContainsAddedProducts() {
        List<String> products = DATA.getStringList("products");
        CartPage cart = openCartWith(products);
        verify.assertEquals(cart.getTitle(), DATA.getString("messages", "cartTitle"), "Page title");
        verify.assertEquals(cart.getItemNames(), products, "Products in cart");
    }

    @Test(description = "TC-CART-2: Remove a product from the cart")
    @Story("Remove from cart")
    @Severity(SeverityLevel.NORMAL)
    public void removeProductFromCart() {
        List<String> products = DATA.getStringList("products");
        String toRemove = DATA.getString("productToRemove");
        CartPage cart = openCartWith(products).removeItem(toRemove);
        verify.assertEquals(cart.getItemsCount(), products.size() - 1, "Items left in cart");
        verify.assertFalse(cart.getItemNames().contains(toRemove), "Removed product still in cart");
    }

    @Test(description = "TC-CART-3: Continue Shopping returns to Products page")
    @Story("Navigation")
    @Severity(SeverityLevel.MINOR)
    public void continueShoppingReturnsToProducts() {
        InventoryPage inventory = openCartWith(DATA.getStringList("products")).continueShopping();
        verify.assertEquals(inventory.getTitle(), DATA.getString("messages", "productsTitle"), "Page title");
    }

    @Test(description = "TC-CART-4: Checkout button opens Checkout Information page")
    @Story("Navigation")
    @Severity(SeverityLevel.CRITICAL)
    public void checkoutOpensInformationPage() {
        CheckoutPage checkout = openCartWith(DATA.getStringList("products")).clickCheckout();
        verify.assertEquals(checkout.getTitle(), DATA.getString("messages", "checkoutInfoTitle"), "Page title");
    }
}
