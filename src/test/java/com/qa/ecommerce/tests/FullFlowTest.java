package com.qa.ecommerce.tests;

import com.qa.ecommerce.base.BaseTest;
import com.qa.ecommerce.pages.CartPage;
import com.qa.ecommerce.pages.CheckoutPage;
import com.qa.ecommerce.pages.LoginPage;
import com.qa.ecommerce.pages.ProductPage;
import com.qa.ecommerce.utils.TestUser;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class FullFlowTest extends BaseTest {

    @Test(description = "Flujo de venta end-to-end: registro, login, carrito y checkout")
    public void shouldCompleteFullSalesFlow() {
        TestUser user = registerNewUser();

        step("Cerrar sesion y volver a iniciar sesion");
        LoginPage loginPage = homePage.logout();
        homePage = loginPage.login(user.getEmail(), user.getPassword());
        Assert.assertEquals(homePage.getLoggedInUsername(), user.getName(), "El login no fue exitoso");

        step("Agregar dos productos al carrito");
        ProductPage productPage = homePage.goToProducts();
        String firstProduct = productPage.addProductToCart(1);
        productPage.continueShopping();
        String secondProduct = productPage.addProductToCart(3);
        CartPage cartPage = productPage.viewCartFromModal();

        step("Validar el contenido del carrito");
        List<String> productNames = cartPage.getProductNames();
        Assert.assertEquals(cartPage.getCartItemCount(), 2, "El carrito deberia tener 2 productos");
        Assert.assertTrue(productNames.contains(firstProduct), "Falta en el carrito: " + firstProduct);
        Assert.assertTrue(productNames.contains(secondProduct), "Falta en el carrito: " + secondProduct);

        step("Realizar el checkout");
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        Assert.assertTrue(checkoutPage.isAddressDetailsVisible(), "No se mostro Address Details");
        Assert.assertTrue(checkoutPage.getDeliveryAddress().contains(user.getCity()), "La direccion no contiene la ciudad del usuario");
        Assert.assertEquals(checkoutPage.getOrderItemCount(), 2, "El resumen del pedido no coincide con el carrito");

        step("Pagar y confirmar el pedido");
        checkoutPage.enterComment("Compra end-to-end automatizada")
                .placeOrder()
                .enterPaymentDetails(user)
                .confirmOrder();
        Assert.assertTrue(checkoutPage.isOrderPlaced(), "No se mostro el mensaje Order Placed!");

        homePage = checkoutPage.clickContinue();
        deleteCurrentAccount();
    }
}
