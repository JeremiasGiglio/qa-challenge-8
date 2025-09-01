# SauceDemo QA Automation Suite

This repository provides a complete solution to the **Swag Labs** automation challenge.  It demonstrates how to automate a simple e‑commerce flow using Java, Selenium WebDriver, Cucumber and the Page Object Model (POM).  The project includes tests for a successful purchase, validation of cart totals, and reproduction of a known visual anomaly.

## Prerequisites

To run the tests you will need:

* **Java 11** or higher installed and available on your `PATH`.
* **Maven 3.6+** for dependency management and test execution.
* An Internet connection – WebDriverManager will download the appropriate browser driver automatically.

## Quick start

1. **Clone or download** the repository and open a terminal in the project root.
2. Install dependencies and compile the code:

   ```bash
   mvn clean compile
   ```

   The first time you run this command Maven will download all required dependencies (Selenium, Cucumber, WebDriverManager, Allure, etc.).

3. **Run the test suite**:

   ```bash
   mvn test
   ```

   By default the tests run on Google Chrome via WebDriverManager.  If you wish to use a different browser, modify `DriverFactory` accordingly.

4. **View an Allure report (optional)**:

   After executing the tests you can generate a rich HTML report with:

   ```bash
   mvn allure:report
   mvn allure:serve
   ```

   This will build the report into `target/site/allure-maven-plugin` and open it in your browser.

## Project structure

The code is organised according to the Page Object Model.  Each page in the Swag Labs application has a corresponding class in `src/main/java/pages` encapsulating its locators and actions.  The main page objects are:

* **`LoginPage`** – handles authentication.
* **`ProductsPage`** – lists all inventory items and provides methods to add products to the cart and retrieve their prices.
* **`ProductDetailPage`** – represents an individual product’s detail view; used to work around a visual bug when the default link is broken.
* **`CartPage`** – displays items added to the cart and provides actions to continue to checkout.
* **`CheckoutInformationPage`**, **`CheckoutOverviewPage`** and **`CheckoutCompletePage`** – represent the three steps of the checkout flow: entering personal information, reviewing the order, and viewing the confirmation message.

Step definitions live in `src/test/java/steps`.  They orchestrate interactions between page objects to implement scenarios defined in the Gherkin feature files under `src/test/resources/features`.  The features are:

1. **`purchase.feature`** – verifies that a standard user can complete a purchase and that the final total displayed on the overview page matches the sum of the selected product prices plus tax.
2. **`anomaly.feature`** – reproduces the visual bug reported for `problem_user` when adding the *Fleece Jacket* to the cart, then demonstrates a workaround by navigating directly to the correct product detail.
3. **`data_integrity.feature`** – checks that the item subtotal shown during checkout equals the sum of prices fetched dynamically from the product list.

## Design choices

### Page Object Model

Each page class encapsulates its locators and behaviours, enabling tests to express business actions without referencing low‑level Selenium code.  According to automation best practices, the Page Object Pattern improves maintainability and reusability: if the UI changes, only the page class needs updating【518128801956223†L141-L160】.  Shared helper methods live in the abstract `BasePage` class to avoid duplication.

### Element selection

Locators are defined using CSS selectors and class names where possible.  The test code avoids brittle XPath expressions.  When iterating over products, the `ProductsPage` retrieves the collection of `.inventory_item` elements and matches by visible text, ensuring independence from the order of items.

### Visual anomaly handling

The `anomaly.feature` scenario demonstrates a known issue where the `problem_user` account sees a broken link for the *Fleece Jacket*.  The first scenario attempts to add the product from the list and verifies that it is not present in the cart.  The workaround scenario navigates directly to `/inventory-item.html?id=5` using a helper method and adds the product from its detail page.  This bypasses the defective link (`id=6`) that renders an “ITEM NOT FOUND” message.

### Dynamic price verification

Rather than hard‑coding prices, the tests obtain item prices directly from the UI at runtime (`ProductsPage#getProductPrice`) and calculate the expected subtotal in the test context.  On the overview page, the tests parse the displayed **Item total**, **Tax** and **Total** values and assert that the numbers are consistent.  This approach ensures that changes in pricing are automatically covered.

### Future improvements

Should you wish to extend this project further, consider:

* Adding support for running tests on multiple browsers or in headless mode via configuration.
* Integrating the tests into a CI pipeline (e.g. GitHub Actions) to run on every push and publish Allure reports as build artefacts.
* Implementing additional design patterns (such as a builder for user data) to streamline test data management.

## Contributing

This project was created for educational purposes.  Feel free to fork it, report issues or submit pull requests if you have improvements or bug fixes.