Feature: Complete Checkout Process
  # The data of each case (username, password, firstName, lastName, postalCode, confirmationMessage)
  # is stored in Telar under its Case ID.

  @Checkout @E2E
  Scenario Outline: TC-005 - Complete End-to-End Checkout Process [<Case ID>]
    Given I load the data of case "<Case ID>"
    And I am logged in with the case credentials
    And I have added a product to my cart
    When I navigate to the shopping cart
    And I click the checkout button
    And I enter the case first name
    And I enter the case last name
    And I enter the case postal code
    And I click the continue button
    Then I should see the order summary
    When I click the finish button
    Then I should see the case confirmation message

    Examples:
      | Case ID            |
      | SAUCE_CHECKOUT_E2E |
