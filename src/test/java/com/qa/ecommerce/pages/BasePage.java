package com.qa.ecommerce.pages;

import com.qa.ecommerce.config.ConfigReader;
import com.qa.ecommerce.utils.WaitUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public abstract class BasePage {

    private static final String REMOVE_ADS_SCRIPT =
            "document.querySelectorAll(\"ins.adsbygoogle, iframe[id^='aswift'], iframe[id^='google_ads']\")"
                    + ".forEach(function (element) { element.remove(); });";

    protected final WebDriver driver;
    protected final WaitUtils waitUtils;
    protected final Logger logger;

    private final By loggedInAsLabel = By.xpath("//a[contains(normalize-space(),'Logged in as')]");
    private final By loggedInUsername = By.xpath("//a[contains(normalize-space(),'Logged in as')]/b");

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        this.logger = LogManager.getLogger(getClass());
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isUserLoggedIn() {
        return waitUtils.isElementVisibleWithin(loggedInAsLabel, 3);
    }

    public String getLoggedInUsername() {
        return getText(loggedInUsername);
    }

    protected void click(By locator) {
        removeAds();
        WebElement element = waitUtils.waitForElementClickable(locator);
        scrollIntoView(element);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            logger.warn("Click interceptado en {}. Se reintenta con JavaScript", locator);
            executeScript("arguments[0].click();", element);
        }
    }

    protected void type(By locator, String text) {
        WebElement element = waitUtils.waitForElementVisible(locator);
        element.clear();
        if (text != null && !text.isEmpty()) {
            element.sendKeys(text);
        }
    }

    protected String getText(By locator) {
        return waitUtils.waitForElementVisible(locator).getText().trim();
    }

    protected boolean isVisible(By locator) {
        return waitUtils.isElementVisibleWithin(locator, ConfigReader.getInt("explicit.wait"));
    }

    protected void selectByValue(By locator, String value) {
        new Select(waitUtils.waitForElementVisible(locator)).selectByValue(value);
    }

    protected void selectByVisibleText(By locator, String text) {
        new Select(waitUtils.waitForElementVisible(locator)).selectByVisibleText(text);
    }

    protected void scrollIntoView(WebElement element) {
        executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    protected Object executeScript(String script, Object... arguments) {
        return ((JavascriptExecutor) driver).executeScript(script, arguments);
    }

    private void removeAds() {
        executeScript(REMOVE_ADS_SCRIPT);
    }
}
