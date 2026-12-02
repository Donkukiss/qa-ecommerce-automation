package com.qa.ecommerce.tests;

import com.qa.ecommerce.base.BaseTest;
import com.qa.ecommerce.pages.LoginPage;
import com.qa.ecommerce.utils.TestDataGenerator;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class NegativeLoginTest extends BaseTest {

    public enum ExpectedError {
        SERVER_MESSAGE,
        INVALID_EMAIL_FIELD,
        INVALID_PASSWORD_FIELD
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][]{
                {"Email inexistente", TestDataGenerator.uniqueEmail("no.existe"), "Password123", ExpectedError.SERVER_MESSAGE},
                {"Email con formato invalido", "usuario.qatest.com", "Password123", ExpectedError.INVALID_EMAIL_FIELD},
                {"Campos vacios", "", "", ExpectedError.INVALID_EMAIL_FIELD},
                {"Solo password", "", "Password123", ExpectedError.INVALID_EMAIL_FIELD},
                {"Solo email", "usuario@qatest.com", "", ExpectedError.INVALID_PASSWORD_FIELD},
                {"Password incorrecta", "qa.automation@qatest.com", "ClaveIncorrecta999", ExpectedError.SERVER_MESSAGE}
        };
    }

    @Test(dataProvider = "invalidCredentials", description = "Login fallido: el sistema debe bloquear el acceso")
    public void shouldBlockAccessWithInvalidCredentials(String scenario, String email, String password, ExpectedError expectedError) {
        step("Escenario: " + scenario);
        LoginPage loginPage = homePage.clickSignupLogin();
        loginPage.attemptLogin(email, password);

        Assert.assertTrue(loginPage.getCurrentUrl().contains("/login"),
                scenario + ": el sistema redirigio fuera de /login");
        Assert.assertFalse(loginPage.isUserLoggedIn(),
                scenario + ": el usuario quedo logueado con credenciales invalidas");

        switch (expectedError) {
            case SERVER_MESSAGE:
                Assert.assertTrue(loginPage.isLoginErrorVisible(),
                        scenario + ": no se mostro el mensaje de error");
                Assert.assertEquals(loginPage.getLoginErrorMessage(), LoginPage.LOGIN_ERROR_TEXT,
                        scenario + ": el texto del error no coincide");
                break;
            case INVALID_EMAIL_FIELD:
                Assert.assertFalse(loginPage.isEmailFieldValid(),
                        scenario + ": el campo email deberia ser invalido");
                Assert.assertFalse(loginPage.getEmailValidationMessage().isEmpty(),
                        scenario + ": el navegador no mostro mensaje de validacion en email");
                break;
            case INVALID_PASSWORD_FIELD:
                Assert.assertFalse(loginPage.isPasswordFieldValid(),
                        scenario + ": el campo password deberia ser invalido");
                Assert.assertFalse(loginPage.getPasswordValidationMessage().isEmpty(),
                        scenario + ": el navegador no mostro mensaje de validacion en password");
                break;
            default:
                Assert.fail("Tipo de error no soportado: " + expectedError);
        }
    }
}
