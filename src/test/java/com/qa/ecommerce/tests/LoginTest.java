package com.qa.ecommerce.tests;

import com.qa.ecommerce.base.BaseTest;
import com.qa.ecommerce.pages.LoginPage;
import com.qa.ecommerce.utils.TestUser;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "Login correcto con un usuario registrado")
    public void shouldLoginWithValidCredentials() {
        TestUser user = registerNewUser();

        step("Cerrar sesion");
        LoginPage loginPage = homePage.logout();
        Assert.assertTrue(loginPage.isLoginFormVisible(), "No se mostro el formulario Login to your account");

        step("Iniciar sesion con email y password validos");
        homePage = loginPage.login(user.getEmail(), user.getPassword());
        Assert.assertEquals(homePage.getLoggedInUsername(), user.getName(), "El usuario no quedo logueado");
        Assert.assertFalse(homePage.getCurrentUrl().contains("/login"), "El sistema no redirigio despues del login");

        deleteCurrentAccount();
    }
}
