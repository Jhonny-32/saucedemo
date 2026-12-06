package com.com.saucedemo.steps;

import com.com.saucedemo.page.CheckoutPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.telar.core.Telar;

public class CheckoutSteps {

    private CheckoutPage checkoutPage() {
        return new CheckoutPage();
    }

    @And("I enter the case first name")
    public void iEnterTheCaseFirstName() {
        checkoutPage().enterFirstName(Telar.data("firstName"));
    }

    @And("I enter the case last name")
    public void iEnterTheCaseLastName() {
        checkoutPage().enterLastName(Telar.data("lastName"));
    }

    @And("I enter the case postal code")
    public void iEnterTheCasePostalCode() {
        checkoutPage().enterPostalCode(Telar.data("postalCode"));
    }

    @And("I click the continue button")
    public void iClickTheContinueButton() {
        checkoutPage().clickContinue();
    }

    @Then("I should see the order summary")
    public void iShouldSeeTheOrderSummary() {
        checkoutPage().verifyOrderSummary();
    }

    @When("I click the finish button")
    public void iClickTheFinishButton() {
        checkoutPage().clickFinish();
    }

    @Then("I should see the case confirmation message")
    public void iShouldSeeTheCaseConfirmationMessage() {
        checkoutPage().verifyOrderConfirmation(Telar.data("confirmationMessage"));
    }
}
