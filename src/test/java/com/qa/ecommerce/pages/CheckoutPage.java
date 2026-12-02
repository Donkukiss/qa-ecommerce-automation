package com.qa.ecommerce.pages;

import com.qa.ecommerce.utils.TestUser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private final By addressDetailsTitle = By.xpath("//h2[normalize-space()='Address Details']");
    private final By deliveryAddress = By.id("address_delivery");
    private final By orderRows = By.cssSelector("tr[id^='product-']");
    private final By commentTextarea = By.cssSelector("textarea[name='message']");
    private final By placeOrderButton = By.cssSelector("a[href='/payment']");
    private final By nameOnCardInput = By.cssSelector("input[data-qa='name-on-card']");
    private final By cardNumberInput = By.cssSelector("input[data-qa='card-number']");
    private final By cvcInput = By.cssSelector("input[data-qa='cvc']");
    private final By expiryMonthInput = By.cssSelector("input[data-qa='expiry-month']");
    private final By expiryYearInput = By.cssSelector("input[data-qa='expiry-year']");
    private final By payButton = By.cssSelector("button[data-qa='pay-button']");
    private final By orderPlacedTitle = By.cssSelector("h2[data-qa='order-placed']");
    private final By orderConfirmedMessage = By.xpath("//p[contains(normalize-space(),'Your order has been confirmed')]");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAddressDetailsVisible() {
        return isVisible(addressDetailsTitle);
    }

    public String getDeliveryAddress() {
        return getText(deliveryAddress);
    }

    public int getOrderItemCount() {
        waitUtils.waitForElementVisible(orderRows);
        return driver.findElements(orderRows).size();
    }

    public CheckoutPage enterComment(String comment) {
        type(commentTextarea, comment);
        return this;
    }

    public CheckoutPage placeOrder() {
        click(placeOrderButton);
        waitUtils.waitForUrlContains("/payment");
        logger.info("Pedido enviado a la pagina de pago");
        return this;
    }

    public CheckoutPage enterPaymentDetails(TestUser user) {
        type(nameOnCardInput, user.getName());
        type(cardNumberInput, user.getCardNumber());
        type(cvcInput, user.getCvc());
        type(expiryMonthInput, user.getExpiryMonth());
        type(expiryYearInput, user.getExpiryYear());
        return this;
    }

    public CheckoutPage confirmOrder() {
        click(payButton);
        waitUtils.waitForElementVisible(orderPlacedTitle);
        logger.info("Pago confirmado");
        return this;
    }

    public boolean isOrderPlaced() {
        return getText(orderPlacedTitle).equalsIgnoreCase("Order Placed!");
    }

    public boolean isOrderConfirmationMessageVisible() {
        return isVisible(orderConfirmedMessage);
    }

    public HomePage clickContinue() {
        click(continueButton);
        return new HomePage(driver);
    }
}
