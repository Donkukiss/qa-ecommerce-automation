package com.qa.ecommerce.base;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.qa.ecommerce.config.ConfigReader;
import com.qa.ecommerce.pages.AccountCreatedPage;
import com.qa.ecommerce.pages.HomePage;
import com.qa.ecommerce.pages.LoginPage;
import com.qa.ecommerce.pages.SignupPage;
import com.qa.ecommerce.utils.ExtentManager;
import com.qa.ecommerce.utils.ScreenshotUtils;
import com.qa.ecommerce.utils.TestDataGenerator;
import com.qa.ecommerce.utils.TestUser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    protected final Logger logger = LogManager.getLogger(getClass());
    protected WebDriver driver;
    protected HomePage homePage;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver(ConfigReader.get("browser"));
        driver = DriverManager.getDriver();
        homePage = new HomePage(driver).open();
        homePage.acceptCookiesIfPresent();
        Assert.assertTrue(homePage.isHomePageVisible(), "La pagina principal no cargo correctamente");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE && DriverManager.hasDriver()) {
            attachScreenshot(result.getMethod().getMethodName());
        }
        DriverManager.quitDriver();
    }

    protected void step(String message) {
        logger.info(message);
        ExtentTest test = ExtentManager.getTest();
        if (test != null) {
            test.info(message);
        }
    }

    protected TestUser registerNewUser() {
        TestUser user = TestDataGenerator.generateUser();
        step("Registrar usuario nuevo: " + user);
        LoginPage loginPage = homePage.clickSignupLogin();
        SignupPage signupPage = loginPage.startSignup(user.getName(), user.getEmail());
        Assert.assertTrue(signupPage.isAccountInformationVisible(), "No se mostro el formulario de informacion de cuenta");
        AccountCreatedPage accountCreatedPage = signupPage.registerUser(user);
        Assert.assertTrue(accountCreatedPage.isAccountCreated(), "No se mostro el mensaje Account Created!");
        homePage = accountCreatedPage.clickContinue();
        Assert.assertEquals(homePage.getLoggedInUsername(), user.getName(), "El usuario registrado no quedo logueado");
        return user;
    }

    protected void deleteCurrentAccount() {
        step("Eliminar la cuenta de prueba");
        Assert.assertTrue(homePage.deleteAccount(), "No se mostro el mensaje Account Deleted!");
    }

    private void attachScreenshot(String testName) {
        try {
            WebDriver currentDriver = DriverManager.getDriver();
            String path = ScreenshotUtils.capture(currentDriver, testName);
            logger.error("Captura del fallo guardada en {}", path);
            ExtentTest test = ExtentManager.getTest();
            if (test != null) {
                test.fail("Captura del fallo", MediaEntityBuilder
                        .createScreenCaptureFromBase64String(ScreenshotUtils.captureAsBase64(currentDriver))
                        .build());
            }
        } catch (Exception e) {
            logger.warn("No se pudo tomar la captura: {}", e.getMessage());
        }
    }
}
