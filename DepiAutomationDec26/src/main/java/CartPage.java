import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {
    private final By title = By.className("title");
    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");

    public CartPage(WebDriver driver) { super(driver); }

    private By removeButtonFor(String productName) {
        return By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='cart_item']//button");
    }

    @Step("Get cart page title")
    public String getTitle() { return getText(title); }

    @Step("Get product names in cart")
    public List<String> getItemNames() {
        return waitAllVisible(itemNames).stream().map(WebElement::getText).toList();
    }

    @Step("Get number of items in cart")
    public int getItemsCount() {
        waitVisible(title);
        return driver.findElements(cartItems).size();
    }

    @Step("Remove from cart: {productName}")
    public CartPage removeItem(String productName) {
        By btn = removeButtonFor(productName);
        click(btn);
        waits.forInvisible(btn);
        return this;
    }

    @Step("Click Continue Shopping")
    public InventoryPage continueShopping() {
        click(continueShoppingButton);
        waitForPage("url.inventory");
        return new InventoryPage(driver);
    }

    @Step("Click Checkout")
    public CheckoutPage clickCheckout() {
        click(checkoutButton);
        waitForPage("url.checkoutInfo");
        return new CheckoutPage(driver);
    }
}
