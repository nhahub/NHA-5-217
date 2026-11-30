import com.depi.utils.ConfigReader;
import com.depi.utils.JsonDataReader;
import io.qameta.allure.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

@Epic("SauceDemo E-commerce")
@Feature("Login")
public class LoginTest extends BaseTest {
    private static final JsonDataReader DATA = new JsonDataReader(ConfigReader.get("data.login"));

    @DataProvider(name = "invalidLogins")
    public Object[][] invalidLogins() { return DATA.getRows("invalidLogins"); }

    @Test(description = "TC-LOG-1: Valid user logs in and lands on Products page")
    @Story("Successful login")
    @Severity(SeverityLevel.BLOCKER)
    public void validLogin() {
        InventoryPage inventory = openLoginPage()
                .login(ConfigReader.get("username"), ConfigReader.get("password"));
        verify.assertEquals(inventory.getTitle(), DATA.getString("messages", "productsTitle"), "Page title");
        verify.assertTrue(inventory.getCurrentUrl().contains("inventory"), "URL should contain inventory");
    }

    @Test(dataProvider = "invalidLogins", description = "Invalid / locked / empty credentials show the right error")
    @Story("Login validation")
    @Severity(SeverityLevel.CRITICAL)
    public void invalidLoginShowsError(Map<String, String> d) {
        Allure.parameter("tcId", d.get("tcId"));
        LoginPage login = openLoginPage()
                .enterCredentials(d.get("username"), d.get("password"))
                .clickLogin();
        verify.assertEquals(login.getErrorMessage(), d.get("expectedError"), "Error message");
    }
}
