package com.qa.ecommerce.tests;

import com.qa.ecommerce.base.BaseTest;
import com.qa.ecommerce.pages.CartPage;
import com.qa.ecommerce.pages.CheckoutPage;
import com.qa.ecommerce.pages.ProductPage;
import com.qa.ecommerce.utils.TestUser;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test(description = "Checkout completo con un usuario logueado")
    public void shouldCompleteCheckout() {
        TestUser user = registerNewUser();

        step("Agregar un producto al carrito");
        ProductPage productPage = homePage.goToProducts();
        productPage.addProductToCart(1);
        CartPage cartPage = productPage.viewCartFromModal();
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "El carrito deberia tener 1 producto");

        step("Ir al checkout y validar la direccion de entrega");
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        Assert.assertTrue(checkoutPage.isAddressDetailsVisible(), "No se mostro Address Details");
        String deliveryAddress = checkoutPage.getDeliveryAddress();
        Assert.assertTrue(deliveryAddress.contains(user.getFirstName()), "La direccion no contiene el nombre del usuario");
        Assert.assertTrue(deliveryAddress.contains(user.getAddress()), "La direccion no contiene la calle del usuario");
        Assert.assertEquals(checkoutPage.getOrderItemCount(), 1, "El resumen del pedido no coincide con el carrito");

        step("Confirmar pedido y pagar");
        checkoutPage.enterComment("Pedido generado por la suite de automatizacion QA")
                .placeOrder()
                .enterPaymentDetails(user)
                .confirmOrder();
        Assert.assertTrue(checkoutPage.isOrderPlaced(), "No se mostro el mensaje Order Placed!");
        Assert.assertTrue(checkoutPage.isOrderConfirmationMessageVisible(), "No se mostro la confirmacion del pedido");

        homePage = checkoutPage.clickContinue();
        deleteCurrentAccount();
    }
}
