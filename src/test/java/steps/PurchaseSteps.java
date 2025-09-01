package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.CheckoutCompletePage;
import pages.CheckoutOverviewPage;
import utils.TestContext;
import java.util.List;
import java.util.Map;

/**
 * Step definitions for the standard purchase flow scenario.
 */
public class PurchaseSteps {
    private final TestContext context;

    public PurchaseSteps(TestContext context) {
        this.context = context;
    }

    @When("the user adds the following products to the cart:")
    public void the_user_adds_products_to_the_cart(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String productName = row.get("productName");
            // Add product to cart
            context.getProductsPage().addProductToCart(productName);
            // Update expected total and record product
            double price = context.getProductsPage().getProductPrice(productName);
            context.addToExpectedItemTotal(price);
            context.addProduct(productName);
        }
    }

    @When("the user proceeds to checkout")
    public void the_user_proceeds_to_checkout() {
        context.getProductsPage().openCart();
        context.getCartPage().clickCheckout();
    }

    @When("the user enters checkout information:")
    public void the_user_enters_checkout_information(DataTable table) {
        // Expect only one row with column headers firstName,lastName,postalCode
        Map<String, String> info = table.asMaps(String.class, String.class).get(0);
        context.getCheckoutInformationPage().fillInformation(
                info.get("firstName"),
                info.get("lastName"),
                info.get("postalCode")
        );
    }

    @Then("the item total on the overview page matches the sum of selected products")
    public void the_item_total_matches_sum() {
        CheckoutOverviewPage overview = context.getCheckoutOverviewPage();
        double actualItemTotal = overview.getItemTotal();
        double expected = context.getExpectedItemTotal();
        Assert.assertEquals("Item subtotal does not match the expected sum", expected, actualItemTotal, 0.01);
    }

    @Then("the final total equals the item total plus tax")
    public void the_final_total_equals_item_total_plus_tax() {
        CheckoutOverviewPage overview = context.getCheckoutOverviewPage();
        double itemTotal = overview.getItemTotal();
        double tax = overview.getTax();
        double total = overview.getTotal();
        Assert.assertEquals("Final total does not match the sum of subtotal and taxes", itemTotal + tax, total, 0.01);
    }

    @And("the user completes the purchase")
    public void the_user_completes_the_purchase() {
        context.getCheckoutOverviewPage().clickFinish();
    }

    @And("the user should see a confirmation message")
    public void the_user_should_see_a_confirmation_message() {
        CheckoutCompletePage complete = context.getCheckoutCompletePage();
        String header = complete.getCompleteHeader();
        Assert.assertTrue("Confirmation message not found", header.contains("Thank you"));
    }
}