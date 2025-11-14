package com.bank.tests.extentreport;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    public static void initReport() {

        ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReport.html");
        spark.config().setReportName("SmartBanking Test Report");
        spark.config().setDocumentTitle("Extent Report");
        System.out.println("started extent");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }
    public static void flushReport() {
        if (extent != null) extent.flush();
    }

    public static void createTest(String scenarioName) {
        test.set(extent.createTest(scenarioName));
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    public static void logPass(String message) {
        if (getTest() != null) {
            getTest().pass(message);
        }
    }


    public static void logFail(String message) {
        if (getTest() != null) {
            getTest().fail(message);
        }
    }

    public static void logInfo(String message) {
        if (getTest() != null) {
            getTest().info(message);
        }
    }
}
