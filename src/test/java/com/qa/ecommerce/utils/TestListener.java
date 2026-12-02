package com.qa.ecommerce.utils;

import com.aventstack.extentreports.ExtentTest;
import com.qa.ecommerce.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static final Logger LOGGER = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        String testName = buildTestName(result);
        ExtentManager.createTest(testName, result.getMethod().getDescription());
        ExtentTest test = ExtentManager.getTest();
        test.assignCategory(result.getTestClass().getRealClass().getSimpleName());
        test.assignDevice(ConfigReader.get("browser"));
        LOGGER.info("Inicio del test: {}", testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.getTest().pass("Test aprobado");
        LOGGER.info("Test aprobado: {}", buildTestName(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        if (test != null) {
            test.fail(result.getThrowable());
        }
        LOGGER.error("Test fallido: {}", buildTestName(result), result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        if (test != null) {
            if (result.getThrowable() != null) {
                test.skip(result.getThrowable());
            } else {
                test.skip("Test omitido");
            }
        }
        LOGGER.warn("Test omitido: {}", buildTestName(result));
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flush();
        LOGGER.info("Reporte generado en test-output/reports/ExtentReport.html");
    }

    private String buildTestName(ITestResult result) {
        String name = result.getTestClass().getRealClass().getSimpleName() + " - " + result.getMethod().getMethodName();
        Object[] parameters = result.getParameters();
        if (parameters != null && parameters.length > 0) {
            name += " [" + parameters[0] + "]";
        }
        return name;
    }
}
