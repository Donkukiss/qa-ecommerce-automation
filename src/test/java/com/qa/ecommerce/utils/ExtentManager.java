package com.qa.ecommerce.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.qa.ecommerce.config.ConfigReader;

public final class ExtentManager {

    private static final String REPORT_PATH = "test-output/reports/ExtentReport.html";
    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();
    private static ExtentReports extentReports;

    private ExtentManager() {
    }

    public static synchronized ExtentReports getInstance() {
        if (extentReports == null) {
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_PATH);
            sparkReporter.config().setDocumentTitle("QA Ecommerce Automation");
            sparkReporter.config().setReportName("Flujo de ventas - automationexercise.com");
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setEncoding("utf-8");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            extentReports.setSystemInfo("Navegador", ConfigReader.get("browser"));
            extentReports.setSystemInfo("URL", ConfigReader.get("base.url"));
            extentReports.setSystemInfo("Java", System.getProperty("java.version"));
            extentReports.setSystemInfo("Sistema operativo", System.getProperty("os.name"));
        }
        return extentReports;
    }

    public static void createTest(String name, String description) {
        CURRENT_TEST.set(getInstance().createTest(name, description == null ? "" : description));
    }

    public static ExtentTest getTest() {
        return CURRENT_TEST.get();
    }

    public static synchronized void flush() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }
}
