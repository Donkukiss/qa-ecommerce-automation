package com.qa.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {

    private final By cartTable = By.id("cart_info_table");
    private final By cartRows = By.cssSelector("#cart_info_table tbody tr[id^='product-']");
    private final By cartProductNames = By.cssSelector("#cart_info_table td.cart_description h4 a");
    private final By proceedToCheckoutButton = By.cssSelector("a.check_out");
    private final By loginRequiredModal = By.cssSelector("#checkoutModal .modal-content");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCartVisible() {
        return isVisible(cartTable);
    }

    public int getCartItemCount() {
        waitUtils.waitForElementVisible(cartTable);
        return driver.findElements(cartRows).size();
    }

    public List<String> getProductNames() {
        waitUtils.waitForElementVisible(cartTable);
        return driver.findElements(cartProductNames).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .collect(Collectors.toList());
    }

    public CheckoutPage proceedToCheckout() {
        click(proceedToCheckoutButton);
        waitUtils.waitForUrlContains("/checkout");
        return new CheckoutPage(driver);
    }

    public boolean isLoginRequiredModalVisible() {
        return isVisible(loginRequiredModal);
    }
}
