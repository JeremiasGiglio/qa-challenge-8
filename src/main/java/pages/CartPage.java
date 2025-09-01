package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.ArrayList;
import java.util.List;

/**
 * Models the shopping cart contents and the related actions.  This page
 * object wraps all interactions with the cart page so that tests remain
 * readable and maintainable.
 */
public class CartPage extends BasePage {

    // Do not cache the cart items list at instantiation. The contents of
    // the cart page change as the user adds or removes items, and stale
    // element references will cause false negatives during assertions.  The
    // `isProductInCart` and `getCartItemNames` methods will retrieve the
    // elements fresh on every call.
    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Returns a list containing the names of the products present in the cart.
     *
     * @return list of product names currently displayed in the cart
     */
    public List<String> getCartItemNames() {
        // Re‑query the cart items from the current DOM.  Using the
        // WebDriver directly ensures we are not working with stale
        // references that were initialised before the cart page loaded.
        List<WebElement> currentItems = driver.findElements(By.className("cart_item"));
        List<String> names = new ArrayList<>();
        for (WebElement item : currentItems) {
            String name = item.findElement(By.className("inventory_item_name")).getText().trim();
            names.add(name);
        }
        return names;
    }

    /**
     * Checks whether a product is present in the cart.
     *
     * @param productName name to verify
     * @return true if the product is in the list
     */
    public boolean isProductInCart(String productName) {
        // Fetch the list of items dynamically each time to avoid stale
        // element problems. If any item's name matches the requested
        // productName, return true.
        List<WebElement> currentItems = driver.findElements(By.className("cart_item"));
        for (WebElement item : currentItems) {
            String name = item.findElement(By.className("inventory_item_name")).getText().trim();
            if (name.equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Continue to the checkout information page by clicking the checkout button.
     */
    public void clickCheckout() {
        click(checkoutButton);
    }
}