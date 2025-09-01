package steps;

import io.cucumber.java.en.Given;
import utils.TestContext;

/**
 * Step definitions related to authentication.
 */
public class LoginSteps {
    private final TestContext context;
    private final String BASE_URL = "https://www.saucedemo.com";

    public LoginSteps(TestContext context) {
        this.context = context;
    }

    @Given("the user logs in with username {string} and password {string}")
    public void the_user_logs_in_with_credentials(String username, String password) {
        // Navigate to base URL
        context.getDriver().get(BASE_URL);
        context.getLoginPage().login(username, password);
        // After logging in, dismiss any password breach warning that Chrome might
        // display (e.g. "Change your password" pop‑up).  This call is safe even
        // if the dialog is not present.
        utils.PopupHandler.dismissPasswordBreachPopup(context.getDriver());
    }
}