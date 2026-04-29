package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ProfilePage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private ProfilePage profilePage;

    @Before("@login")
    public void setUp() {
        System.out.println("INICIANDO DRIVER y PAGE OBJECTS");
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        profilePage = new ProfilePage(driver);
        Assertions.assertNotNull(driver, "El driver no debería ser null");
        Assertions.assertNotNull(loginPage, "LoginPage no debería ser null");
        Assertions.assertNotNull(profilePage, "ProfilePage no debería ser null");
    }

    @After("@login")
    public void tearDown() {
        System.out.println("CERRANDO DRIVER");
        AppiumConfig.quitDriver();
        driver = null;
        loginPage = null;
        profilePage = null;
    }

    @Given("que el usuario esta en la pantalla de login")
    public void queElUsuarioEstaEnLaPantallaDeLogin() {
        // Arrange
        boolean isLoginDisplayed = loginPage.isLoginScreenDisplayed();
        Assertions.assertTrue(isLoginDisplayed,
                "La pantalla de login debería estar visible al iniciar la app");
    }

    @When("ingresa el email {string}")
    public void ingresaElEmail(String email) {
        // Act
        loginPage.enterEmail(email);
    }

    @And("ingresa el password {string}")
    public void ingresElPassword(String password) {
        // Act
        loginPage.enterPassword(password);
    }

    @And("hacer clic en el boton login")
    public void haceClicEnElBotonLogin() {
        // Act
        loginPage.clickLoginButton();
    }

    @Then("deberia acceder a la pantalla principal")
    public void deberiaAccederALaPantallaPrincipal() {
        // Assert
        String username = profilePage.getCurrentUsername();
        Assertions.assertNotNull(username,
                "El username no debería ser null tras login exitoso");
        Assertions.assertFalse(username.isEmpty(),
                "Debería mostrarse el nombre del usuario en la pantalla principal");
    }

    @Then("deberia ver un mensaje de error")
    public void deberiaVerUnMensajeDeError() {
        // Assert
        boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed();
        Assertions.assertTrue(isErrorDisplayed,
                "Debería mostrarse un mensaje de error con credenciales incorrectas");
    }
}