package com.com.saucedemo.utilities;

import com.microsoft.playwright.Page;

import java.nio.file.Paths;
import java.util.Base64;

/** Utility for capturing and persisting screenshots during test execution. */
public class ScreenshotUtils {

    private static final String SCREENSHOT_DIR = "reports/screenshots/";

    /**
     * Takes a screenshot, writes the PNG to {@code reports/screenshots/},
     * and returns it as BASE64 so ExtentReports can embed it inline in the HTML.
     */
    public static String captureAndSave(Page page, String name) {
        try {
            String path = SCREENSHOT_DIR + name + "_" + System.currentTimeMillis() + ".png";
            return Base64.getEncoder().encodeToString(page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path))));
        } catch (Exception e) {
            System.out.println("Error capturando screenshot: " + e.getMessage());
            return "";
        }
    }
}
