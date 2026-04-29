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

public class LogoutSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private ProfilePage profilePage;

    @Before("@logout")
    public void setUp() {
        System.out.println("INICIANDO DRIVER PARA LOGOUT");
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        profilePage = new ProfilePage(driver);
        System.out.println("DRIVER INICIADO: " + (driver != null));
    }

    @After("@logout")
    public void tearDown() {
        System.out.println("CERRANDO DRIVER LOGOUT");
        AppiumConfig.quitDriver();
        driver = null;
        loginPage = null;
        profilePage = null;
    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void queElUsuarioEstaLogueadoEnLaAplicacion() {
        System.out.println("INICIANDO SESION PARA PRUEBA DE LOGOUT");
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        loginPage.clickLoginButton();

        String username = profilePage.getCurrentUsername();
        Assertions.assertNotNull(username,
                "El nombre de usuario no debería ser null tras el login");
        Assertions.assertFalse(username.isEmpty(),
                "El nombre de usuario debería estar visible tras el login");
    }

    @When("hace clic en el menu de usuario")
    public void haceClicEnElMenuDeUsuario() {
        System.out.println("HACIENDO CLIC EN MENÚ DE USUARIO");
        profilePage.clickUserMenu();

        boolean isLogoutVisible = profilePage.isLogoutButtonVisible();
        Assertions.assertTrue(isLogoutVisible,
                "El botón de logout debería estar visible tras abrir el menú");
    }

    @And("hace clic en cerrar sesion")
    public void haceClicEnCerrarSesion() {
        System.out.println("HACIENDO CLIC EN CERRAR SESIÓN");
        profilePage.clickLogout();
    }

    @Then("deberia regresar a la pantalla de login")
    public void deberiaRegresarALaPantallaDeLogin() {
        boolean isLoginScreenVisible = profilePage.isLoginScreenDisplayed();
        Assertions.assertTrue(isLoginScreenVisible,
                "Debería mostrarse la pantalla de login tras cerrar sesión");
    }
}