Feature: Filter and Select Products
  # The data of each case (username, password, sortOption) is stored in Telar under its Case ID.

  @Products
  Scenario Outline: TC-003 - Filter Products by Price and Select an Item [<Case ID>]
    Given I load the data of case "<Case ID>"
    And I am logged in with the case credentials
    When I select the case sort option
    And I click on the first product
    Then I should see the product detail page

    Examples:
      | Case ID                       |
      | SAUCE_PRODUCTS_PRICE_LOW_HIGH |
