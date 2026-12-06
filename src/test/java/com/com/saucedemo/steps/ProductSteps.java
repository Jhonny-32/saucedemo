package com.com.saucedemo.steps;

import com.com.saucedemo.page.CartPage;
import com.com.saucedemo.page.ProductDetailPage;
import com.com.saucedemo.page.ProductsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.telar.core.Telar;

public class ProductSteps {

    private ProductsPage productsPage() {
        return new ProductsPage();
    }

    @When("I select the case sort option")
    public void iSelectTheCaseSortOption() {
        productsPage().selectSortOption(Telar.data("sortOption"));
    }

    @And("I click on the first product")
    public void iClickOnTheFirstProduct() {
        productsPage().clickFirstProduct();
    }

    @Then("I should see the product detail page")
    public void iShouldSeeTheProductDetailPage() {
        new ProductDetailPage().verifyProductDetailPageLoaded();
    }

    @When("I click Add to cart on the first product")
    public void iClickAddToCartOnTheFirstProduct() {
        productsPage().clickAddToCartOnFirstProduct();
    }

    @Then("I should see the cart badge showing the case count")
    public void iShouldSeeTheCartBadgeShowingTheCaseCount() {
        productsPage().verifyCartBadge(Telar.data("cartCount"));
    }

    @And("the product should be in my cart")
    public void theProductShouldBeInMyCart() {
        productsPage().navigateToCart();
        CartPage cart = new CartPage();
        cart.verifyCartPageLoaded();
        cart.verifyProductInCart();
    }
}
