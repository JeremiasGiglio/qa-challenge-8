package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.NoSuchElementException;

/**
 * Page object for product detail pages. Allows adding the item to the cart
 * and reading its name and price.
 */
public class ProductDetailPage extends BasePage {

    @FindBy(className = "inventory_details_name")
    private WebElement productName;

    @FindBy(className = "inventory_details_price")
    private WebElement productPrice;

    @FindBy(css = "button.btn_primary.btn_inventory, button.btn_small.btn_primary")
    private WebElement addToCartButton;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartLink;

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(productName);
    }

    public double getProductPrice() {
        String price = getText(productPrice).replace("$", "");
        return Double.parseDouble(price);
    }

    public void addToCart() {
        // Attempt to click the specific “Add to cart” button for the
        // Fleece Jacket by its unique id.  On the product detail page, the
        // button id follows the pattern `add-to-cart-sauce-labs-fleece-jacket`.
        // If that element is not present we fall back to clicking the generic
        // button located via a CSS selector.  We deliberately avoid waiting
        // for any UI changes here because the button may not update for
        // certain users (e.g. `problem_user`).  Validation happens when
        // inspecting the cart.
        try {
            WebElement specificButton = driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket"));
            click(specificButton);
        } catch (org.openqa.selenium.NoSuchElementException e) {
            click(addToCartButton);
        }
    }

    public void openCart() {
        click(cartLink);
    }
}