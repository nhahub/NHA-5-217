import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Covers the 3 checkout screens: Information -> Overview -> Complete. */
public class CheckoutPage extends BasePage {
    // Step one: your information
    private final By title = By.className("title");
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    // Step two: overview
    private final By itemPrices = By.className("inventory_item_price");
    private final By subtotalLabel = By.className("summary_subtotal_label");
    private final By taxLabel = By.className("summary_tax_label");
    private final By totalLabel = By.className("summary_total_label");
    private final By finishButton = By.id("finish");
    // Complete
    private final By completeHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver) { super(driver); }

    @Step("Get checkout page title")
    public String getTitle() { return getText(title); }

    @Step("Fill info: first=[{first}], last=[{last}], zip=[{zip}]")
    public CheckoutPage fillInformation(String first, String last, String zip) {
        type(firstNameInput, first);
        type(lastNameInput, last);
        type(postalCodeInput, zip);
        return this;
    }

    @Step("Click Continue")
    public CheckoutPage clickContinue() {
        click(continueButton);
        return this;
    }

    @Step("Click Cancel")
    public CartPage clickCancel() {
        click(cancelButton);
        waitForPage("url.cart");
        return new CartPage(driver);
    }

    @Step("Get error message")
    public String getErrorMessage() { return getText(errorMessage); }

    @Step("Sum item prices on overview")
    public double getItemsTotal() {
        return waitAllVisible(itemPrices).stream()
                .map(WebElement::getText)
                .mapToDouble(BasePage::parseMoney).sum();
    }

    @Step("Get subtotal")
    public double getSubtotal() { return parseMoney(getText(subtotalLabel)); }

    @Step("Get tax")
    public double getTax() { return parseMoney(getText(taxLabel)); }

    @Step("Get total")
    public double getTotal() { return parseMoney(getText(totalLabel)); }

    @Step("Click Finish")
    public CheckoutPage clickFinish() {
        click(finishButton);
        waitForPage("url.checkoutComplete");
        return this;
    }

    @Step("Get order complete message")
    public String getCompleteMessage() { return getText(completeHeader); }

}
