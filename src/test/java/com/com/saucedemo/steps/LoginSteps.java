package com.com.saucedemo.steps;

import com.com.saucedemo.page.LoginPage;
import com.com.saucedemo.page.ProductsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.telar.core.Telar;

public class LoginSteps {

    private LoginPage loginPage() {
        return new LoginPage();
    }

    @Given("I navigate to SauceDemo")
    public void iNavigateToSauceDemo() {
        loginPage().open();
        loginPage().verifyLoginPageLoaded();
    }

    @Given("I am logged in with the case credentials")
    public void iAmLoggedInWithTheCaseCredentials() {
        loginPage().loginAs(Telar.data("username"), Telar.data("password"));
        new ProductsPage().verifyProductsPageLoaded();
    }

    @When("I enter the case username")
    public void iEnterTheCaseUsername() {
        loginPage().enterUsername(Telar.data("username"));
    }

    @And("I enter the case password")
    public void iEnterTheCasePassword() {
        loginPage().enterPassword(Telar.data("password"));
    }

    @And("I click the login button")
    public void iClickTheLoginButton() {
        loginPage().clickLoginButton();
    }

    @Then("I should be logged in successfully")
    public void iShouldBeLoggedInSuccessfully() {
        loginPage().verifySuccessfulLogin();
    }

    @And("I should see the products page")
    public void iShouldSeeTheProductsPage() {
        new ProductsPage().verifyProductsPageLoaded();
    }

    @Then("I should see the case error message")
    public void iShouldSeeTheCaseErrorMessage() {
        loginPage().verifyErrorMessage(Telar.data("errorMessage"));
    }

    @And("I should remain on the login page")
    public void iShouldRemainOnTheLoginPage() {
        loginPage().verifyRemainsOnLoginPage();
    }
}
