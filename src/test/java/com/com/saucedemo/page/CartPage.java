package com.com.saucedemo.page;

import com.microsoft.playwright.Locator;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CartPage extends BasePage {

    private final Locator lbl_cartTitle = page.locator(".title");
    private final Locator tbl_cartItems = page.locator(".cart_item");
    private final Locator btn_checkout = page.locator("#checkout");

    /** Asserts that the page title equals "Your Cart", confirming navigation to the cart. */
    public void verifyCartPageLoaded() {
        assertThat(lbl_cartTitle).hasText("Your Cart");
        captureScreenshot("cart_page_loaded");
    }

    /** Asserts that the cart contains at least one visible item. */
    public void verifyProductInCart() {
        Locator firstItem = tbl_cartItems.first();
        assertThat(firstItem).isVisible();
        highlightElement(firstItem);
        captureScreenshot("product_in_cart_verified");
    }

    /** Clicks the Checkout button. */
    public void clickCheckout() {
        highlightElement(btn_checkout);
        btn_checkout.click();
        captureScreenshot("checkout_clicked");
    }
}
