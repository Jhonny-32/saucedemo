package com.com.saucedemo.page;

import com.microsoft.playwright.Locator;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductDetailPage extends BasePage {

    private final Locator lbl_productName = page.locator(".inventory_details_name");
    private final Locator lbl_productPrice = page.locator(".inventory_details_price");

    /** Asserts that the product name and price are visible, confirming the detail page loaded. */
    public void verifyProductDetailPageLoaded() {
        assertThat(lbl_productName).isVisible();
        highlightElement(lbl_productName);
        assertThat(lbl_productPrice).isVisible();
        captureScreenshot("product_detail_page_loaded");
    }
}
