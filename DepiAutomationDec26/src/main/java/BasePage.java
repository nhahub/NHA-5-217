import com.depi.utils.ConfigReader;
import com.depi.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/** Parent of all pages: shared driver + common actions. Waiting is delegated to WaitUtils. */
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WaitUtils waits;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.waits = new WaitUtils(driver);
    }

    protected WebElement waitVisible(By locator) { return waits.forVisible(locator); }

    protected List<WebElement> waitAllVisible(By locator) { return waits.forAllVisible(locator); }

    protected void click(By locator) { waits.forClickable(locator).click(); }

    protected void type(By locator, String text) {
        WebElement el = waits.forVisible(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected String getText(By locator) { return waits.forVisible(locator).getText().trim(); }

    protected boolean isDisplayed(By locator) { return waits.isVisible(locator); }

    /** Waits for the URL fragment stored in config.properties under the given key (e.g. url.cart). */
    protected void waitForPage(String urlKey) { waits.forUrlContains(ConfigReader.get(urlKey)); }

    /** "$29.99" or "Total: $32.39" -> number; currency symbol is read from config. */
    protected static double parseMoney(String text) {
        return Double.parseDouble(text.replace(ConfigReader.get("currencySymbol"), "").replaceAll("[^0-9.]", ""));
    }

    public String getCurrentUrl() { return driver.getCurrentUrl(); }
}
