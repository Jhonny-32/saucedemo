package com.com.saucedemo.page;

import com.microsoft.playwright.Locator;
import io.telar.core.Telar;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage extends BasePage {

    private final Locator ipt_username = page.locator("#user-name");
    private final Locator ipt_password = page.locator("#password");
    private final Locator btn_login = page.locator("#login-button");
    private final Locator lbl_errorMessage = page.locator(".error-message-container h3");

    /** Opens the application URL of the selected Telar configuration (environment.url). */
    public void open() {
        page.navigate(Telar.config().getProperty("environment.url"));
    }

    /** Asserts that the login button is visible, confirming the page is fully loaded. */
    public void verifyLoginPageLoaded() {
        assertThat(btn_login).isVisible();
        captureScreenshot("login_page_loaded");
    }

    /** Types the given username and asserts it was entered correctly. */
    public void enterUsername(String username) {
        ipt_username.fill(username);
        highlightElement(ipt_username);
        assertThat(ipt_username).hasValue(username);
        captureScreenshot("username_entered");
    }

    /** Types the given password and asserts it was entered correctly. */
    public void enterPassword(String password) {
        ipt_password.fill(password);
        highlightElement(ipt_password);
        assertThat(ipt_password).hasValue(password);
        captureScreenshot("password_entered");
    }

    /** Clicks the login button. */
    public void clickLoginButton() {
        highlightElement(btn_login);
        btn_login.click();
        captureScreenshot("login_clicked");
    }

    /** Opens the application and logs in with the given credentials. */
    public void loginAs(String username, String password) {
        open();
        verifyLoginPageLoaded();
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    /** Confirms a successful login by asserting that the Products page is displayed. */
    public void verifySuccessfulLogin() {
        new ProductsPage().verifyProductsPageLoaded();
        captureScreenshot("login_successful");
    }

    /** Asserts that the error banner is visible and contains the expected message (negative login scenario). */
    public void verifyErrorMessage(String expectedMessage) {
        assertThat(lbl_errorMessage).isVisible();
        highlightElement(lbl_errorMessage);
        assertThat(lbl_errorMessage).containsText(expectedMessage);
        captureScreenshot("error_message_displayed");
    }

    /** Asserts that the login button is still present, confirming the user stayed on the login page. */
    public void verifyRemainsOnLoginPage() {
        assertThat(btn_login).isVisible();
        captureScreenshot("remains_on_login_page");
    }
}
