package com.qa.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountCreatedPage extends BasePage {

    private final By accountCreatedTitle = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public AccountCreatedPage(WebDriver driver) {
        super(driver);
    }

    public String getTitleText() {
        return getText(accountCreatedTitle);
    }

    public boolean isAccountCreated() {
        return getTitleText().equalsIgnoreCase("Account Created!");
    }

    public HomePage clickContinue() {
        click(continueButton);
        return new HomePage(driver);
    }
}
