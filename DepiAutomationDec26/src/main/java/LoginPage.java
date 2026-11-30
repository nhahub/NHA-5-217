import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) { super(driver); }

    @Step("Open login page: {url}")
    public LoginPage open(String url) {
        driver.get(url);
        waitVisible(usernameInput);
        return this;
    }

    @Step("Enter credentials: [{username}]")
    public LoginPage enterCredentials(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        return this;
    }

    @Step("Click Login")
    public LoginPage clickLogin() {
        click(loginButton);
        return this;
    }

    /** Happy path: logs in and waits for the products page. */
    @Step("Login as {username}")
    public InventoryPage login(String username, String password) {
        enterCredentials(username, password).clickLogin();
        waitForPage("url.inventory");
        return new InventoryPage(driver);
    }

    /** Tries to open a page that needs login (e.g. after logout); the site sends the user back here. */
    @Step("Open protected page directly: {url}")
    public LoginPage openProtectedPage(String url) {
        driver.get(url);
        waitVisible(errorMessage);
        return this;
    }

    @Step("Go back in browser history")
    public LoginPage navigateBack() {
        driver.navigate().back();
        waitVisible(loginButton);
        return this;
    }

    @Step("Check login page is displayed")
    public boolean isDisplayed() { return isDisplayed(loginButton); }

    @Step("Get login error message")
    public String getErrorMessage() { return getText(errorMessage); }
}
