import com.depi.utils.ConfigReader;
import com.depi.utils.JsonDataReader;
import io.qameta.allure.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

@Epic("SauceDemo E-commerce")
@Feature("Sidebar Menu")
public class SidebarMenuTest extends BaseTest {
    private static final JsonDataReader DATA = new JsonDataReader(ConfigReader.get("data.sidebar"));

    @DataProvider(name = "users")
    public Object[][] users() { return DATA.getRows("users"); }

    private InventoryPage loginAs(Map<String, String> u) {
        Allure.parameter("user", u.get("username"));
        return openLoginPage().login(u.get("username"), u.get("password"));
    }

    @Test(dataProvider = "users", description = "TC-MENU-1: Open and close the sidebar menu")
    @Story("Open / close menu")
    @Severity(SeverityLevel.NORMAL)
    public void openAndCloseMenu(Map<String, String> u) {
        loginAs(u);
        SidebarMenuPage menu = new SidebarMenuPage(driver).open();
        verify.assertTrue(menu.isOpen(), "Menu should be open");
        verify.assertTrue(menu.areOptionsDisplayed(), "Options should be visible");

        menu.close();
        verify.assertTrue(menu.isClosed(), "Menu should be closed");
    }

    // Logout scenarios live in LogoutTest.

    @Test(dataProvider = "users", description = "TC-MENU-2: Reset App State empties the cart")
    @Story("Reset app state")
    @Severity(SeverityLevel.NORMAL)
    public void resetAppState(Map<String, String> u) {
        InventoryPage inventory = loginAs(u).addProduct(u.get("product"));
        verify.assertEquals(inventory.getCartCount(), 1, "Cart badge");

        new SidebarMenuPage(driver).open().resetAppState();
        verify.assertTrue(inventory.isCartBadgeGone(), "Cart should be empty");
    }
}
