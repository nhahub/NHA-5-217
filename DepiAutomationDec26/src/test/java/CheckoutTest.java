import com.depi.utils.ConfigReader;
import com.depi.utils.JsonDataReader;
import io.qameta.allure.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.depi.asserts.LoggingSoftAssert;

import java.util.List;
import java.util.Map;

@Epic("SauceDemo E-commerce")
@Feature("Checkout")
public class CheckoutTest extends BaseTest {
    private static final JsonDataReader DATA = new JsonDataReader(ConfigReader.get("data.checkout"));

    private List<String> products() { return DATA.getStringList("products"); }

    @DataProvider(name = "validCustomers")
    public Object[][] validCustomers() { return DATA.getRows("validCustomers"); }

    @DataProvider(name = "invalidCustomers")
    public Object[][] invalidCustomers() { return DATA.getRows("invalidCustomers"); }

    @Test(dataProvider = "validCustomers", description = "Complete checkout with valid customer data")
    @Story("Successful order")
    @Severity(SeverityLevel.BLOCKER)
    public void completeCheckoutWithValidData(Map<String, String> c) {
        Allure.parameter("tcId", c.get("tcId"));
        CheckoutPage checkout = goToCheckout(products())
                .fillInformation(c.get("firstName"), c.get("lastName"), c.get("postalCode"))
                .clickContinue();

        verify.assertEquals(checkout.getTitle(), DATA.getString("messages", "overviewTitle"), "Page title");
        checkout.clickFinish();
        verify.assertEquals(checkout.getCompleteMessage(), DATA.getString("messages", "orderComplete"), "Order complete message");
    }

    @Test(dataProvider = "invalidCustomers", description = "Required-field validation on checkout information")
    @Story("Form validation")
    @Severity(SeverityLevel.NORMAL)
    public void checkoutValidationErrors(Map<String, String> c) {
        Allure.parameter("tcId", c.get("tcId"));
        CheckoutPage checkout = goToCheckout(products())
                .fillInformation(c.get("firstName"), c.get("lastName"), c.get("postalCode"))
                .clickContinue();

        verify.assertEquals(checkout.getErrorMessage(), c.get("expectedError"), "Error message");
    }

    @Test(description = "TC-CHK-6: Overview totals: item total = sum of prices, total = subtotal + tax")
    @Story("Order summary")
    @Severity(SeverityLevel.CRITICAL)
    @SuppressWarnings("unchecked")
    public void overviewTotalsAreCorrect() {
        Map<String, String> c = (Map<String, String>) validCustomers()[0][0];
        CheckoutPage checkout = goToCheckout(products())
                .fillInformation(c.get("firstName"), c.get("lastName"), c.get("postalCode"))
                .clickContinue();

        LoggingSoftAssert soft = new LoggingSoftAssert();
        soft.assertEquals(checkout.getSubtotal(), checkout.getItemsTotal(), 0.01, "Subtotal");
        soft.assertEquals(checkout.getTotal(), checkout.getSubtotal() + checkout.getTax(), 0.01, "Total");
        soft.assertAll();
    }

    @Test(description = "TC-CHK-7: Cancel on checkout information returns to cart")
    @Story("Cancel checkout")
    @Severity(SeverityLevel.MINOR)
    public void cancelCheckoutReturnsToCart() {
        CartPage cart = goToCheckout(products()).clickCancel();
        verify.assertEquals(cart.getTitle(), DATA.getString("messages", "cartTitle"), "Page title");
    }
}
