import com.depi.utils.ConfigReader;
import com.depi.utils.JsonDataReader;
import io.qameta.allure.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

@Epic("SauceDemo E-commerce")
@Feature("Logout")
public class LogoutTest extends BaseTest {
    private static final JsonDataReader DATA = new JsonDataReader(ConfigReader.get("data.logout"));

    @DataProvider(name = "users")
    public Object[][] users() { return DATA.getRows("users"); }

    @DataProvider(name = "protectedPages")
    public Object[][] protectedPages() { return DATA.getRows("protectedPages"); }

    private void assertOnLoginPage(LoginPage login) {
        verify.assertTrue(login.isDisplayed(), "Login page should appear");
        verify.assertEquals(login.getCurrentUrl(), ConfigReader.get("baseUrl"), "Current URL");
    }

    @Test(dataProvider = "users", description = "TC-OUT-1: Logout from Products page returns to login")
    @Story("Logout from each page")
    @Severity(SeverityLevel.CRITICAL)
    public void logoutFromProductsPage(Map<String, String> u) {
        Allure.parameter("user", u.get("username"));
        openLoginPage().login(u.get("username"), u.get("password"));
        assertOnLoginPage(new SidebarMenuPage(driver).open().logout());
    }

    @Test(description = "TC-OUT-2: Logout from Cart page returns to login")
    @Story("Logout from each page")
    @Severity(SeverityLevel.NORMAL)
    public void logoutFromCartPage() {
        openCartWith(DATA.getStringList("products"));
        assertOnLoginPage(new SidebarMenuPage(driver).open().logout());
    }

    @Test(description = "TC-OUT-3: Logout from Checkout page returns to login")
    @Story("Logout from each page")
    @Severity(SeverityLevel.NORMAL)
    public void logoutFromCheckoutPage() {
        goToCheckout(DATA.getStringList("products"));
        assertOnLoginPage(new SidebarMenuPage(driver).open().logout());
    }

    @Test(description = "TC-OUT-4: Browser Back after logout does not reopen the session")
    @Story("Session ended")
    @Severity(SeverityLevel.CRITICAL)
    public void backButtonAfterLogoutStaysLoggedOut() {
        loginAsStandardUser();
        LoginPage login = new SidebarMenuPage(driver).open().logout().navigateBack();
        assertOnLoginPage(login);
    }

    @Test(dataProvider = "protectedPages", description = "Opening a protected page by URL after logout is blocked")
    @Story("Session ended")
    @Severity(SeverityLevel.CRITICAL)
    public void protectedPageBlockedAfterLogout(Map<String, String> p) {
        Allure.parameter("tcId", p.get("tcId"));
        loginAsStandardUser();
        LoginPage login = new SidebarMenuPage(driver).open().logout()
                .openProtectedPage(ConfigReader.get("baseUrl") + p.get("path"));
        verify.assertEquals(login.getErrorMessage(), p.get("expectedError"), "Error message");
    }
}
