import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.function.Function;

/** The burger (sidebar) menu available on every page after login. */
public class SidebarMenuPage extends BasePage {
    private final By openButton = By.id("react-burger-menu-btn");
    private final By closeButton = By.id("react-burger-cross-btn");
    private final By menu = By.className("bm-menu-wrap");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By resetLink = By.id("reset_sidebar_link");

    public SidebarMenuPage(WebDriver driver) { super(driver); }

    @Step("Open sidebar menu")
    public SidebarMenuPage open() {
        // The site adds "hidden" ~500ms after the menu settles closed;
        // clicking before that can leave the opened menu hidden.
        waitFor(d -> isClosed(), "Menu not ready before opening");
        click(openButton);
        waitFor(d -> isOpen(), "Menu did not open");
        return this;
    }

    @Step("Close sidebar menu")
    public SidebarMenuPage close() {
        click(closeButton);
        waitFor(d -> isClosed(), "Menu did not close");
        return this;
    }

    public boolean isOpen() {
        WebElement m = driver.findElement(menu);
        return "false".equals(m.getDomAttribute("aria-hidden"))
                && m.getDomAttribute("hidden") == null
                && m.getRect().getX() >= 0;
    }

    public boolean isClosed() {
        WebElement m = driver.findElement(menu);
        return "true".equals(m.getDomAttribute("aria-hidden"))
                && m.getDomAttribute("hidden") != null;
    }

    @Step("Check menu options are displayed")
    public boolean areOptionsDisplayed() {
        return isDisplayed(logoutLink) && isDisplayed(resetLink);
    }

    @Step("Click Logout")
    public LoginPage logout() {
        click(logoutLink);
        return new LoginPage(driver);
    }

    @Step("Click Reset App State")
    public SidebarMenuPage resetAppState() {
        click(resetLink);
        return this;
    }

    /** Explicit wait on a custom condition; reports the menu state if it times out. */
    private void waitFor(Function<WebDriver, Boolean> condition, String error) {
        try {
            waits.forCondition(condition);
        } catch (TimeoutException e) {
            WebElement m = driver.findElement(menu);
            throw new AssertionError(error
                    + " | aria-hidden=" + m.getDomAttribute("aria-hidden")
                    + " | hidden=" + m.getDomAttribute("hidden")
                    + " | x=" + m.getRect().getX(), e);
        }
    }
}
