package com.bank.tests.hooks;

import com.bank.framework.core.DriverFactory;
import com.bank.framework.utils.ConfigReader;
import com.bank.tests.extentreport.ExtentReportManager;
import io.cucumber.java.*;

import java.io.IOException;

public class Hooks {

    @BeforeAll
    public static void beforeAll() throws IOException {
        ExtentReportManager.initReport();

    }
    @Before
    public void setup(Scenario scenario) throws IOException {
        ConfigReader.loadInfo();
        DriverFactory.init();
        ExtentReportManager.createTest(scenario.getName()); // ✅ Initializes test entry
        ExtentReportManager.logInfo("Starting scenario: " + scenario.getName());

    }

    @After
    public void tearDown(Scenario scenario){
        if (scenario.isFailed()) {
            ExtentReportManager.logFail("❌ Scenario failed: " + scenario.getName());
        } else {
            ExtentReportManager.logPass("✅ Scenario passed: " + scenario.getName());
        }
        DriverFactory.quit();
    }
    @AfterAll
    public static void afterAll() {
        ExtentReportManager.flushReport();
    }
}
