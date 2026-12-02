package com.qa.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    public static final String LOGIN_ERROR_TEXT = "Your email or password is incorrect!";

    private final By loginFormTitle = By.xpath("//div[@class='login-form']/h2");
    private final By loginEmailInput = By.cssSelector("input[data-qa='login-email']");
    private final By loginPasswordInput = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");
    private final By loginErrorMessage = By.xpath("//form[@action='/login']/p");
    private final By signupFormTitle = By.xpath("//div[@class='signup-form']/h2");
    private final By signupNameInput = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmailInput = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("button[data-qa='signup-button']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoginFormVisible() {
        return isVisible(loginFormTitle);
    }

    public boolean isSignupFormVisible() {
        return isVisible(signupFormTitle);
    }

    public HomePage login(String email, String password) {
        fillLoginForm(email, password);
        click(loginButton);
        logger.info("Login enviado para {}", email);
        return new HomePage(driver);
    }

    public LoginPage attemptLogin(String email, String password) {
        fillLoginForm(email, password);
        click(loginButton);
        logger.info("Intento de login con email='{}'", email);
        return this;
    }

    public boolean isLoginErrorVisible() {
        return isVisible(loginErrorMessage);
    }

    public String getLoginErrorMessage() {
        return getText(loginErrorMessage);
    }

    public boolean isEmailFieldValid() {
        return isFieldValid(loginEmailInput);
    }

    public boolean isPasswordFieldValid() {
        return isFieldValid(loginPasswordInput);
    }

    public String getEmailValidationMessage() {
        return getValidationMessage(loginEmailInput);
    }

    public String getPasswordValidationMessage() {
        return getValidationMessage(loginPasswordInput);
    }

    public SignupPage startSignup(String name, String email) {
        type(signupNameInput, name);
        type(signupEmailInput, email);
        click(signupButton);
        waitUtils.waitForUrlContains("/signup");
        logger.info("Registro iniciado para {}", email);
        return new SignupPage(driver);
    }

    private void fillLoginForm(String email, String password) {
        type(loginEmailInput, email);
        type(loginPasswordInput, password);
    }

    private boolean isFieldValid(By locator) {
        WebElement field = waitUtils.waitForElementVisible(locator);
        return Boolean.TRUE.equals(executeScript("return arguments[0].validity.valid;", field));
    }

    private String getValidationMessage(By locator) {
        WebElement field = waitUtils.waitForElementVisible(locator);
        Object message = executeScript("return arguments[0].validationMessage;", field);
        return message == null ? "" : message.toString();
    }
}
