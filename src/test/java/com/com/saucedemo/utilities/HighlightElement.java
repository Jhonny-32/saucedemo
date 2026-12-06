package com.com.saucedemo.utilities;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.Base64;

/** Utility that visually highlights an element during test execution. */
public class HighlightElement {

    /**
     * Adds a red border to the element, logs a screenshot with the highlight to ExtentReports,
     * then removes the border.
     */
    public static void highlight(Page page, Locator element) {
        try {
            element.evaluate("e => { e.style.border = '3px solid red'; e.style.backgroundColor = 'rgba(255,0,0,0.1)'; }");
            if (ReportUtils.test != null) {
                String base64 = Base64.getEncoder().encodeToString(page.screenshot());
                ReportUtils.test.log(
                        Status.INFO,
                        "Elemento seleccionado: " + getElementDescription(element),
                        MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build()
                );
            }
            element.evaluate("e => { e.style.border = ''; e.style.backgroundColor = ''; }");
        } catch (Exception e) {
            System.out.println("Error al hacer highlight: " + e.getMessage());
        }
    }

    /** Builds a short CSS-like descriptor (tag#id, tag[name=…], or tag "text") for the log message. */
    private static String getElementDescription(Locator element) {
        try {
            return (String) element.evaluate("""
                    e => {
                      const tag = e.tagName.toLowerCase(), text = (e.innerText || '').trim();
                      if (e.id) return tag + '#' + e.id;
                      if (e.getAttribute('name')) return tag + '[name=' + e.getAttribute('name') + ']';
                      return text ? tag + ' "' + text + '"' : tag;
                    }""");
        } catch (Exception e) {
            return "element";
        }
    }
}
