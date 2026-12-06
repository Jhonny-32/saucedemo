package com.com.saucedemo.page;

import com.microsoft.playwright.Locator;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckoutPage extends BasePage {

    private final Locator ipt_firstName = page.locator("#first-name");
    private final Locator ipt_lastName = page.locator("#last-name");
    private final Locator ipt_postalCode = page.locator("#postal-code");
    private final Locator btn_continue = page.locator("#continue");
    private final Locator lbl_summaryInfo = page.locator(".summary_info");
    private final Locator lbl_totalLabel = page.locator(".summary_total_label");
    private final Locator btn_finish = page.locator("#finish");
    private final Locator lbl_completeHeader = page.locator(".complete-header");

    /** Types the given first name into the checkout form and asserts the field value. */
    public void enterFirstName(String firstName) {
        fill(ipt_firstName, firstName, "first_name_entered");
    }

    /** Types the given last name into the checkout form and asserts the field value. */
    public void enterLastName(String lastName) {
        fill(ipt_lastName, lastName, "last_name_entered");
    }

    /** Types the given postal code into the checkout form and asserts the field value. */
    public void enterPostalCode(String postalCode) {
        fill(ipt_postalCode, postalCode, "postal_code_entered");
    }

    private void fill(Locator field, String value, String screenshot) {
        highlightElement(field);
        field.fill(value);
        assertThat(field).hasValue(value);
        captureScreenshot(screenshot);
    }

    /** Clicks the Continue button to advance from the info form to the order summary. */
    public void clickContinue() {
        highlightElement(btn_continue);
        btn_continue.click();
        captureScreenshot("continue_clicked");
    }

    /** Asserts that the order summary block and total label are visible on the review screen. */
    public void verifyOrderSummary() {
        assertThat(lbl_summaryInfo).isVisible();
        highlightElement(lbl_summaryInfo);
        assertThat(lbl_totalLabel).containsText("Total");
        captureScreenshot("order_summary_verified");
    }

    /** Clicks the Finish button to complete the purchase and navigate to the confirmation screen. */
    public void clickFinish() {
        highlightElement(btn_finish);
        btn_finish.click();
        captureScreenshot("finish_clicked");
    }

    /** Asserts that the confirmation header matches the expected success message. */
    public void verifyOrderConfirmation(String expectedMessage) {
        assertThat(lbl_completeHeader).hasText(expectedMessage);
        highlightElement(lbl_completeHeader);
        captureScreenshot("order_confirmed");
    }
}
