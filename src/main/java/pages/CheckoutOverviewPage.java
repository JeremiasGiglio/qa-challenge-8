package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

/**
 * Final overview step of the checkout process. Shows a summary
 * of items, subtotal, tax and total before finishing the order.
 */
public class CheckoutOverviewPage extends BasePage {

    @FindBy(className = "cart_item")
    private List<WebElement> summaryItems;

    @FindBy(className = "summary_subtotal_label")
    private WebElement itemTotalLabel;

    @FindBy(className = "summary_tax_label")
    private WebElement taxLabel;

    @FindBy(className = "summary_total_label")
    private WebElement totalLabel;

    @FindBy(id = "finish")
    private WebElement finishButton;

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Returns the names of the products listed in the overview summary.
     */
    public List<String> getItemNames() {
        List<String> names = new ArrayList<>();
        for (WebElement item : summaryItems) {
            String name = item.findElement(By.className("inventory_item_name")).getText().trim();
            names.add(name);
        }
        return names;
    }

    /**
     * Returns the prices of the products listed in the overview summary.
     */
    public List<Double> getItemPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement item : summaryItems) {
            String priceText = item.findElement(By.className("inventory_item_price")).getText().replace("$", "").trim();
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }

    /**
     * Returns the numeric value of the item total.
     */
    public double getItemTotal() {
        // Example format: "Item total: $45.98".  Split on the dollar sign to
        // extract the numeric portion.  Because '$' is a special regex
        // character, escape it with a backslash.
        String text = getText(itemTotalLabel);
        String[] parts = text.split("\\$", 2);
        return Double.parseDouble(parts[1]);
    }

    /**
     * Returns the numeric value of the tax.
     */
    public double getTax() {
        String text = getText(taxLabel);
        String[] parts = text.split("\\$", 2);
        return Double.parseDouble(parts[1]);
    }

    /**
     * Returns the numeric value of the total (item total plus tax).
     */
    public double getTotal() {
        String text = getText(totalLabel);
        String[] parts = text.split("\\$", 2);
        return Double.parseDouble(parts[1]);
    }

    /**
     * Finishes the order by clicking the Finish button.
     */
    public void clickFinish() {
        click(finishButton);
    }
}