package com.qa.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    private static final String PRODUCT_NAME_XPATH = "(//div[contains(@class,'productinfo')]/p)[%d]";
    private static final String ADD_TO_CART_XPATH = "(//div[contains(@class,'productinfo')]/a[contains(@class,'add-to-cart')])[%d]";

    private final By allProductsTitle = By.xpath("//h2[contains(@class,'title') and normalize-space()='All Products']");
    private final By cartModalContent = By.cssSelector("#cartModal .modal-content");
    private final By continueShoppingButton = By.cssSelector("#cartModal button.close-modal");
    private final By viewCartLink = By.cssSelector("#cartModal a[href='/view_cart']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAllProductsVisible() {
        return isVisible(allProductsTitle);
    }

    public String getProductName(int position) {
        return getText(By.xpath(String.format(PRODUCT_NAME_XPATH, position)));
    }

    public String addProductToCart(int position) {
        String productName = getProductName(position);
        click(By.xpath(String.format(ADD_TO_CART_XPATH, position)));
        waitUtils.waitForElementVisible(cartModalContent);
        logger.info("Producto agregado al carrito: {}", productName);
        return productName;
    }

    public ProductPage continueShopping() {
        click(continueShoppingButton);
        waitUtils.waitForElementInvisible(cartModalContent);
        return this;
    }

    public CartPage viewCartFromModal() {
        click(viewCartLink);
        waitUtils.waitForUrlContains("/view_cart");
        return new CartPage(driver);
    }
}
