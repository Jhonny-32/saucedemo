package com.com.saucedemo.page;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.com.saucedemo.utilities.HighlightElement;
import com.com.saucedemo.utilities.ReportUtils;
import com.com.saucedemo.utilities.ScreenshotUtils;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.telar.core.Telar;

public class BasePage {

    /**
     * Browser page shared by the whole scenario. Telar opens it with the selected configuration
     * (channel, headless, default timeout), so subclasses only declare their locators.
     */
    protected final Page page = Telar.page();

    /** Highlights the element with a red border and logs a screenshot while it is visible. */
    protected void highlightElement(Locator element) {
        HighlightElement.highlight(page, element);
    }

    /** Saves a screenshot to disk and attaches it to the current ExtentReports step with the given label. */
    protected void captureScreenshot(String stepName) {
        String base64 = ScreenshotUtils.captureAndSave(page, stepName);
        if (ReportUtils.test != null && !base64.isEmpty()) {
            ReportUtils.test.log(Status.INFO, stepName, MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
        }
    }
}
