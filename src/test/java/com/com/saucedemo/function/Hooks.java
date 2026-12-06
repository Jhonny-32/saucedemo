package com.com.saucedemo.function;

import com.com.saucedemo.utilities.ReportUtils;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.telar.core.Telar;

public class Hooks {

    /** Loads from Telar the data stored for this Case ID. */
    @Given("I load the data of case {string}")
    public void loadCaseData(String caseId) {
        Telar.loadTestData(caseId);
    }

    /** Saves the final screenshot as evidence in Telar, closes the browser and writes the HTML report. */
    @After
    public void tearDown() {
        Telar.close();
        ReportUtils.getInstance().flush();
    }
}
