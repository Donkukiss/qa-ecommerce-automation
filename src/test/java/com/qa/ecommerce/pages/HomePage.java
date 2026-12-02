package com.qa.ecommerce.pages;

import com.qa.ecommerce.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By homeSlider = By.id("slider-carousel");
    private final By signupLoginLink = By.cssSelector(".shop-menu a[href='/login']");
    private final By productsLink = By.cssSelector(".shop-menu a[href='/products']");
    private final By cartLink = By.cssSelector(".shop-menu a[href='/view_cart']");
    private final By logoutLink = By.cssSelector(".shop-menu a[href='/logout']");
    private final By deleteAccountLink = By.cssSelector(".shop-menu a[href='/delete_account']");
    private final By accountDeletedTitle = By.cssSelector("h2[data-qa='account-deleted']");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");
    private final By cookieConsentButton = By.cssSelector("button.fc-cta-consent");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        String url = ConfigReader.get("base.url");
        logger.info("Abriendo {}", url);
        driver.get(url);
        return this;
    }

    public void acceptCookiesIfPresent() {
        if (waitUtils.isElementVisibleWithin(cookieConsentButton, ConfigReader.getInt("cookie.wait"))) {
            click(cookieConsentButton);
            logger.info("Banner de cookies aceptado");
        }
    }

    public boolean isHomePageVisible() {
        return isVisible(homeSlider);
    }

    public LoginPage clickSignupLogin() {
        click(signupLoginLink);
        waitUtils.waitForUrlContains("/login");
        return new LoginPage(driver);
    }

    public ProductPage goToProducts() {
        click(productsLink);
        waitUtils.waitForUrlContains("/products");
        return new ProductPage(driver);
    }

    public CartPage goToCart() {
        click(cartLink);
        waitUtils.waitForUrlContains("/view_cart");
        return new CartPage(driver);
    }

    public LoginPage logout() {
        click(logoutLink);
        waitUtils.waitForUrlContains("/login");
        logger.info("Sesion cerrada");
        return new LoginPage(driver);
    }

    public boolean deleteAccount() {
        click(deleteAccountLink);
        boolean deleted = getText(accountDeletedTitle).equalsIgnoreCase("Account Deleted!");
        click(continueButton);
        logger.info("Cuenta eliminada: {}", deleted);
        return deleted;
    }
}
