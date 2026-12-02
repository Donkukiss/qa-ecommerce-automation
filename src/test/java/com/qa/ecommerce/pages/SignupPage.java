package com.qa.ecommerce.pages;

import com.qa.ecommerce.utils.TestUser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupPage extends BasePage {

    private final By accountInformationTitle = By.xpath("//b[normalize-space()='Enter Account Information']");
    private final By titleMrRadio = By.id("id_gender1");
    private final By passwordInput = By.cssSelector("input[data-qa='password']");
    private final By daysSelect = By.cssSelector("select[data-qa='days']");
    private final By monthsSelect = By.cssSelector("select[data-qa='months']");
    private final By yearsSelect = By.cssSelector("select[data-qa='years']");
    private final By newsletterCheckbox = By.id("newsletter");
    private final By specialOffersCheckbox = By.id("optin");
    private final By firstNameInput = By.cssSelector("input[data-qa='first_name']");
    private final By lastNameInput = By.cssSelector("input[data-qa='last_name']");
    private final By companyInput = By.cssSelector("input[data-qa='company']");
    private final By addressInput = By.cssSelector("input[data-qa='address']");
    private final By address2Input = By.cssSelector("input[data-qa='address2']");
    private final By countrySelect = By.cssSelector("select[data-qa='country']");
    private final By stateInput = By.cssSelector("input[data-qa='state']");
    private final By cityInput = By.cssSelector("input[data-qa='city']");
    private final By zipcodeInput = By.cssSelector("input[data-qa='zipcode']");
    private final By mobileNumberInput = By.cssSelector("input[data-qa='mobile_number']");
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountInformationVisible() {
        return isVisible(accountInformationTitle);
    }

    public SignupPage fillAccountInformation(TestUser user) {
        click(titleMrRadio);
        type(passwordInput, user.getPassword());
        selectByValue(daysSelect, user.getBirthDay());
        selectByValue(monthsSelect, user.getBirthMonth());
        selectByValue(yearsSelect, user.getBirthYear());
        click(newsletterCheckbox);
        click(specialOffersCheckbox);
        return this;
    }

    public SignupPage fillAddressInformation(TestUser user) {
        type(firstNameInput, user.getFirstName());
        type(lastNameInput, user.getLastName());
        type(companyInput, user.getCompany());
        type(addressInput, user.getAddress());
        type(address2Input, user.getAddress2());
        selectByVisibleText(countrySelect, user.getCountry());
        type(stateInput, user.getState());
        type(cityInput, user.getCity());
        type(zipcodeInput, user.getZipcode());
        type(mobileNumberInput, user.getMobileNumber());
        return this;
    }

    public AccountCreatedPage createAccount() {
        click(createAccountButton);
        waitUtils.waitForUrlContains("/account_created");
        return new AccountCreatedPage(driver);
    }

    public AccountCreatedPage registerUser(TestUser user) {
        fillAccountInformation(user);
        fillAddressInformation(user);
        logger.info("Formulario de registro completado para {}", user);
        return createAccount();
    }
}
