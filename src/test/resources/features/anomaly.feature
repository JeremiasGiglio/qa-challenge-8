Feature: UI anomaly handling for problem user

  Background:
    Given the user logs in with username "problem_user" and password "secret_sauce"

  Scenario: Reproduce the Fleece Jacket bug
    When the user adds "Sauce Labs Fleece Jacket" to the cart from the products list
    Then the cart should not contain "Sauce Labs Fleece Jacket"

  Scenario: Add Fleece Jacket by bypassing the visual glitch
    When the user adds "Sauce Labs Fleece Jacket" to the cart via product detail workaround
    Then the cart should contain "Sauce Labs Fleece Jacket"