import com.depi.asserts.LoggingAssert;
import com.depi.utils.ConfigReader;
import com.depi.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import com.depi.listeners.TestListener;

import java.util.List;

/** Parent of all tests: fresh browser per test + shared preconditions.
 *  Each test class loads its own data file (loginData.json, cartData.json, ...). */
@Listeners(TestListener.class)  // screenshots for every test, even when a single class is run
public abstract class BaseTest {
    protected WebDriver driver;
    /** Use verify.assertXxx(...) in tests: prints Expected vs Actual to the console and Allure. */
    protected final LoggingAssert verify = new LoggingAssert();

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = DriverFactory.initDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    /** Precondition: on the login page. */
    protected LoginPage openLoginPage() {
        return new LoginPage(driver).open(ConfigReader.get("baseUrl"));
    }

    /** Precondition: logged in with the configured user. */
    protected InventoryPage loginAsStandardUser() {
        return openLoginPage().login(ConfigReader.get("username"), ConfigReader.get("password"));
    }

    /** Precondition: given products added, cart page open. */
    protected CartPage openCartWith(List<String> products) {
        return loginAsStandardUser().addProducts(products).openCart();
    }

    /** Precondition: given products in cart, on Checkout Information page. */
    protected CheckoutPage goToCheckout(List<String> products) {
        return openCartWith(products).clickCheckout();
    }
}
