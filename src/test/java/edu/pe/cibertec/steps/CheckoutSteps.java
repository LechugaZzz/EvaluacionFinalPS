package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CheckoutPage;
import edu.pe.cibertec.pages.ShippingPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {

    private AndroidDriver driver;
    private CheckoutPage checkoutPage;
    private ShippingPage shippingPage;

    @Before("@checkout")
    public void setUp() {
        System.out.println("INICIANDO DRIVER PARA CHECKOUT");
        driver = AppiumConfig.getDriver();
        checkoutPage = new CheckoutPage(driver);
        shippingPage = new ShippingPage(driver);
        System.out.println("DRIVER INICIADO: " + (driver != null));
    }

    @After("@checkout")
    public void tearDown() {
        System.out.println("CERRANDO DRIVER CHECKOUT");
        AppiumConfig.quitDriver();
        driver = null;
        checkoutPage = null;
        shippingPage = null;
    }

    @Given("que el usuario tiene productos en el carrito")
    public void queElUsuarioTieneProductosEnElCarrito() {
        System.out.println("VERIFICANDO PRODUCTOS EN EL CARRITO");
        boolean hasItems = checkoutPage.isCartItemListDisplayed();
        Assertions.assertTrue(hasItems,
                "El carrito debería tener al menos un producto");
    }

    @When("procede al checkout")
    public void procedeAlCheckout() {
        System.out.println("PROCEDIENDO AL CHECKOUT");
        checkoutPage.clickCheckoutButton();
    }

    @And("ingresa los datos de envio")
    public void ingresaLosDatosDeEnvio() {
        System.out.println("INGRESANDO DATOS DE ENVÍO");
        shippingPage.enterShippingData("Av. Lima 123", "Lima", "15001");
    }

    @And("confirma la compra")
    public void confirmaLaCompra() {
        System.out.println("CONFIRMANDO LA COMPRA");
        shippingPage.clickConfirmPurchase();
    }

    @Then("deberia ver el mensaje de compra exitosa")
    public void deberiaVerElMensajeDeCompraExitosa() {
        boolean isSuccessDisplayed = shippingPage.isSuccessMessageDisplayed();
        Assertions.assertTrue(isSuccessDisplayed,
                "Debería mostrarse el mensaje de compra exitosa");
    }

    @Given("que el usuario tiene el carrito vacio")
    public void queElUsuarioTieneElCarritoVacio() {
        System.out.println("CARRITO VACÍO");
        boolean isEmpty = !checkoutPage.isCartItemListDisplayed();
        Assertions.assertTrue(isEmpty,
                "El carrito debería estar vacío para este escenario");
    }

    @When("intenta proceder al checkout")
    public void intentaProcederAlCheckout() {
        System.out.println("INTENTANDO CHECKOUT CON CARRITO VACÍO");
        checkoutPage.clickCheckoutButton();
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void deberiaVerMensajeDeCarritoVacio() {
        boolean isEmptyMsgDisplayed = checkoutPage.isEmptyCartMessageDisplayed();
        Assertions.assertTrue(isEmptyMsgDisplayed,
                "Debería mostrarse el mensaje de carrito vacío");
    }

    @And("deja los datos de envio vacios")
    public void dejaLosDatosDeEnvioVacios() {
        System.out.println("DEJANDO DATOS DE ENVÍO VACÍOS");
        shippingPage.leaveShippingDataEmpty();
    }

    @Then("deberia ver un mensaje de error de direccion requerida")
    public void deberiaVerUnMensajeDeErrorDeDireccionRequerida() {
        boolean isErrorDisplayed = shippingPage.isAddressErrorMessageDisplayed();
        Assertions.assertTrue(isErrorDisplayed,
                "Debería mostrarse el mensaje de error: dirección requerida");
    }
}