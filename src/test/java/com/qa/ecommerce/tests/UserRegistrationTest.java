package com.qa.ecommerce.tests;

import com.qa.ecommerce.base.BaseTest;
import com.qa.ecommerce.pages.AccountCreatedPage;
import com.qa.ecommerce.pages.LoginPage;
import com.qa.ecommerce.pages.SignupPage;
import com.qa.ecommerce.utils.TestDataGenerator;
import com.qa.ecommerce.utils.TestUser;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserRegistrationTest extends BaseTest {

    @Test(description = "Registro de un usuario nuevo con datos aleatorios")
    public void shouldRegisterNewUser() {
        TestUser user = TestDataGenerator.generateUser();

        step("Abrir la pagina Signup / Login");
        LoginPage loginPage = homePage.clickSignupLogin();
        Assert.assertTrue(loginPage.isSignupFormVisible(), "No se mostro el formulario New User Signup!");

        step("Ingresar nombre y email: " + user);
        SignupPage signupPage = loginPage.startSignup(user.getName(), user.getEmail());
        Assert.assertTrue(signupPage.isAccountInformationVisible(), "No se mostro Enter Account Information");

        step("Completar los datos de cuenta y direccion");
        AccountCreatedPage accountCreatedPage = signupPage.registerUser(user);
        Assert.assertTrue(accountCreatedPage.isAccountCreated(), "No se mostro el mensaje Account Created!");

        step("Continuar y validar sesion iniciada");
        homePage = accountCreatedPage.clickContinue();
        Assert.assertEquals(homePage.getLoggedInUsername(), user.getName(), "El nombre en Logged in as no coincide");

        deleteCurrentAccount();
    }
}
