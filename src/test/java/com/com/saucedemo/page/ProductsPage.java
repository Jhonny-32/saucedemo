package com.com.saucedemo.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.SelectOption;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductsPage extends BasePage {

    private final Locator lbl_pageTitle = page.locator(".title");
    private final Locator ddl_sortContainer = page.locator("[data-test='product-sort-container']");
    private final Locator lbl_activeSort = page.locator(".active_option");
    private final Locator tbl_inventoryItems = page.locator(".inventory_item");
    private final Locator lbl_productNames = page.locator(".inventory_item_name");
    private final Locator lbl_cartBadge = page.locator(".shopping_cart_badge");
    private final Locator link_cart = page.locator(".shopping_cart_link");

    /** Asserts that the page title equals "Products", confirming successful navigation. */
    public void verifyProductsPageLoaded() {
        assertThat(lbl_pageTitle).hasText("Products");
        captureScreenshot("products_page_loaded");
    }

    /** Selects the given option from the sort dropdown and asserts it is the active selection. */
    public void selectSortOption(String sortText) {
        highlightElement(ddl_sortContainer);
        ddl_sortContainer.selectOption(new SelectOption().setLabel(sortText));
        assertThat(lbl_activeSort).hasText(sortText);
        captureScreenshot("sort_selected");
    }

    /** Clicks the first product name link, navigating to its detail page. */
    public void clickFirstProduct() {
        Locator firstProduct = lbl_productNames.first();
        highlightElement(firstProduct);
        firstProduct.click();
        captureScreenshot("product_clicked");
    }

    /** Clicks the "Add to cart" button on the first product in the inventory list. */
    public void clickAddToCartOnFirstProduct() {
        Locator addToCartBtn = tbl_inventoryItems.first().locator(".btn_primary.btn_inventory");
        highlightElement(addToCartBtn);
        addToCartBtn.click();
        captureScreenshot("add_to_cart_clicked");
    }

    /** Asserts that the cart badge counter matches the expected count. */
    public void verifyCartBadge(String expectedCount) {
        assertThat(lbl_cartBadge).isVisible();
        highlightElement(lbl_cartBadge);
        assertThat(lbl_cartBadge).hasText(expectedCount);
        captureScreenshot("cart_badge_verified");
    }

    /** Clicks the shopping cart icon. */
    public void navigateToCart() {
        highlightElement(link_cart);
        link_cart.click();
        captureScreenshot("navigated_to_cart");
    }
}
