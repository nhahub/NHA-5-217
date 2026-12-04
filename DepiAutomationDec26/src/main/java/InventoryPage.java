import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class InventoryPage extends BasePage {
    private final By title = By.className("title");
    private final By productItems = By.className("inventory_item");
    private final By productNames = By.className("inventory_item_name");
    private final By productPrices = By.className("inventory_item_price");
    private final By sortDropdown = By.className("product_sort_container");
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");

    public InventoryPage(WebDriver driver) { super(driver); }

    /** "Sauce Labs Backpack" -> "sauce-labs-backpack" (the id suffix Swag Labs uses for the product's buttons). */
    private static String slug(String productName) {
        return productName.trim().toLowerCase().replace(" ", "-").replace("'", "");
    }

    /** Dynamic locator: the Add to cart or Remove button of the product, whichever is currently shown (data-test ids, no XPath). */
    private By buttonFor(String productName) {
        String id = slug(productName);
        return By.cssSelector("[data-test='add-to-cart-" + id + "'], [data-test='remove-" + id + "']");
    }

    @Step("Get products page title")
    public String getTitle() { return getText(title); }

    @Step("Get number of products")
    public int getProductsCount() { return waitAllVisible(productItems).size(); }

    @Step("Get product names")
    public List<String> getProductNames() {
        return waitAllVisible(productNames).stream().map(WebElement::getText).toList();
    }

    @Step("Get product prices")
    public List<Double> getProductPrices() {
        return waitAllVisible(productPrices).stream()
                .map(e -> parseMoney(e.getText())).toList();
    }

    @Step("Sort products by: {visibleText}")
    public InventoryPage sortBy(String visibleText) {
        new Select(waitVisible(sortDropdown)).selectByVisibleText(visibleText);
        return this;
    }

    @Step("Add product to cart: {productName}")
    public InventoryPage addProduct(String productName) {
        click(buttonFor(productName));
        return this;
    }

    public InventoryPage addProducts(List<String> productNames) {
        productNames.forEach(this::addProduct);
        return this;
    }

    @Step("Remove product from products page: {productName}")
    public InventoryPage removeProduct(String productName) {
        click(buttonFor(productName));
        return this;
    }

    @Step("Get button text for: {productName}")
    public String getButtonText(String productName) { return getText(buttonFor(productName)); }

    @Step("Get cart badge count")
    public int getCartCount() {
        return driver.findElements(cartBadge).isEmpty() ? 0 : Integer.parseInt(getText(cartBadge));
    }

    @Step("Wait for cart badge to disappear")
    public boolean isCartBadgeGone() { return waits.forInvisible(cartBadge); }

    @Step("Open cart")
    public CartPage openCart() {
        click(cartLink);
        waitForPage("url.cart");
        return new CartPage(driver);
    }
}
