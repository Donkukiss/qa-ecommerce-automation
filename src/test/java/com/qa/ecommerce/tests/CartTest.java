package com.qa.ecommerce.tests;

import com.qa.ecommerce.base.BaseTest;
import com.qa.ecommerce.pages.CartPage;
import com.qa.ecommerce.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class CartTest extends BaseTest {

    @Test(description = "Agregar dos productos al carrito y validar su contenido")
    public void shouldAddProductsToCart() {
        step("Ir a la pagina de productos");
        ProductPage productPage = homePage.goToProducts();
        Assert.assertTrue(productPage.isAllProductsVisible(), "No se mostro la lista All Products");

        step("Agregar el primer producto");
        String firstProduct = productPage.addProductToCart(1);
        productPage.continueShopping();

        step("Agregar el segundo producto");
        String secondProduct = productPage.addProductToCart(2);

        step("Abrir el carrito");
        CartPage cartPage = productPage.viewCartFromModal();
        Assert.assertTrue(cartPage.isCartVisible(), "No se mostro la tabla del carrito");
        Assert.assertEquals(cartPage.getCartItemCount(), 2, "La cantidad de productos en el carrito no es la esperada");

        List<String> productNames = cartPage.getProductNames();
        Assert.assertTrue(productNames.contains(firstProduct), "Falta en el carrito: " + firstProduct);
        Assert.assertTrue(productNames.contains(secondProduct), "Falta en el carrito: " + secondProduct);
    }
}
