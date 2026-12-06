Feature: Login to SauceDemo Application
  # The data of each case (username, password, errorMessage) is stored in Telar under its Case ID.

  @Login @Positive
  Scenario Outline: TC-001 - Successful Login with Valid Credentials [<Case ID>]
    Given I load the data of case "<Case ID>"
    And I navigate to SauceDemo
    When I enter the case username
    And I enter the case password
    And I click the login button
    Then I should be logged in successfully
    And I should see the products page

    Examples:
      | Case ID                   |
      | SAUCE_LOGIN_STANDARD_USER |

  @Login @Negative
  Scenario Outline: TC-002 - Login Failure with Invalid Credentials [<Case ID>]
    Given I load the data of case "<Case ID>"
    And I navigate to SauceDemo
    When I enter the case username
    And I enter the case password
    And I click the login button
    Then I should see the case error message
    And I should remain on the login page

    Examples:
      | Case ID                         |
      | SAUCE_LOGIN_INVALID_CREDENTIALS |
