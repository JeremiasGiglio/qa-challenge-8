package steps;

import io.cucumber.java.en.When;
import org.junit.Assert;
import utils.TestContext;

/**
 * Step definitions for validating that the item total in checkout equals
 * the sum of the selected product prices.
 */
public class DataIntegritySteps {
    private final TestContext context;

    public DataIntegritySteps(TestContext context) {
        this.context = context;
    }

    // The same step definition from PurchaseSteps is reused to add products.

    @When("the user proceeds directly to the overview page")
    public void the_user_proceeds_directly_to_the_overview_page() {
        // Go to the cart
        context.getProductsPage().openCart();
        // Proceed to checkout
        context.getCartPage().clickCheckout();
        // Provide minimal information
        context.getCheckoutInformationPage().fillInformation("QA", "User", "1000");
    }

    // The step definition for verifying the item total is shared with PurchaseSteps.
    // There is no separate implementation here to avoid duplicate step definitions.
}