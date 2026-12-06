Feature: Shopping Cart Management
  # The data of each case (username, password, cartCount) is stored in Telar under its Case ID.

  @Cart
  Scenario Outline: TC-004 - Add Product to Shopping Cart [<Case ID>]
    Given I load the data of case "<Case ID>"
    And I am logged in with the case credentials
    When I click Add to cart on the first product
    Then I should see the cart badge showing the case count
    And the product should be in my cart

    Examples:
      | Case ID                      |
      | SAUCE_CART_ADD_FIRST_PRODUCT |
