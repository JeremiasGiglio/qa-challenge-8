package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import java.util.List;

/**
 * Page object modelling the product listing page. Provides methods to
 * select items, retrieve their prices and open the cart.
 */
public class ProductsPage extends BasePage {

    @FindBy(className = "shopping_cart_link")
    private WebElement cartLink;

    @FindBy(className = "inventory_item")
    private List<WebElement> productCards;

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Adds a product to the cart by its visible name. Iterates over
     * all products on the page until a match is found and clicks the
     * corresponding 'Add to cart' button.
     *
     * @param productName name of the product to add
     */
    public void addProductToCart(String productName) {
        for (WebElement card : productCards) {
            String name = card.findElement(By.className("inventory_item_name")).getText().trim();
            if (name.equals(productName)) {
                WebElement addButton = card.findElement(By.tagName("button"));
                click(addButton);
                return;
            }
        }
        throw new RuntimeException("Product not found: " + productName);
    }

    /**
     * Obtains the price of a specified product by iterating through the
     * products listed on the page.  Returns the numeric value without
     * the dollar symbol.
     *
     * @param productName name of the product
     * @return price as a double
     */
    public double getProductPrice(String productName) {
        for (WebElement card : productCards) {
            String name = card.findElement(By.className("inventory_item_name")).getText().trim();
            if (name.equals(productName)) {
                String priceText = card.findElement(By.className("inventory_item_price")).getText().replace("$", "");
                return Double.parseDouble(priceText);
            }
        }
        throw new RuntimeException("Product not found: " + productName);
    }

    /**
     * Opens a product detail page by clicking on its name.
     *
     * @param productName name of the product to open
     */
    public void openProductDetail(String productName) {
        for (WebElement card : productCards) {
            String name = card.findElement(By.className("inventory_item_name")).getText().trim();
            if (name.equals(productName)) {
                WebElement nameLink = card.findElement(By.className("inventory_item_name"));
                click(nameLink);
                return;
            }
        }
        throw new RuntimeException("Product not found: " + productName);
    }

    /**
     * Redirects the user to the product detail page using its numeric
     * identifier. This method is used in scenarios where a faulty link
     * needs to be bypassed.
     *
     * @param id numeric identifier of the product (for example, 5)
     */
    public void openProductDetailById(int id) {
        String url = driver.getCurrentUrl();
        // Build the base URL (portion before "/inventory") to ensure we
        // correctly navigate even if already on a subpath.  We do not rely on
        // relative navigation because the path can differ per user account.
        String base = url.contains("/inventory") ? url.substring(0, url.indexOf("/inventory")) : url;
        // Some versions of the Swag Labs app serve product detail pages under
        // the `/v1` path.  Attempt to navigate to `/v1/inventory-item.html` first;
        // if that fails the browser will automatically fall back to the plain
        // `/inventory-item.html` as appropriate.  This increases robustness
        // across deployments and user accounts.
        try {
            driver.navigate().to(base + "/v1/inventory-item.html?id=" + id);
        } catch (Exception e) {
            driver.navigate().to(base + "/inventory-item.html?id=" + id);
        }
    }

    /**
     * Click the cart icon to view its contents.
     */
    public void openCart() {
        click(cartLink);
    }
}