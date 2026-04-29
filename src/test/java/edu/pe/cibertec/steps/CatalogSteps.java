package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ScrenPlayCatalogPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CatalogSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private ScrenPlayCatalogPage catalogPage;

    @Before("@catalogo")
    public void setUp() {
        System.out.println("INICIANDO DRIVER PARA CATÁLOGO");
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        catalogPage = new ScrenPlayCatalogPage(driver);
        System.out.println("DRIVER INICIADO: " + (driver != null));
    }

    @After("@catalogo")
    public void tearDown() {
        System.out.println("CERRANDO DRIVER CATÁLOGO");
        AppiumConfig.quitDriver();
        driver = null;
        loginPage = null;
        catalogPage = null;
    }


    @Given("que el usuario esta logueado en la aplicacion")
    public void queElUsuarioEstaLogueadoEnLaAplicacion() {

        System.out.println("USUARIO LOGUEADO EN LA APLICACION");
        loginPage.enterEmail("user@test.com");
        loginPage.enterPassword("password123");
        loginPage.clickLoginButton();
    }

    @When("navega al catalogo de productos")
    public void navegaAlCatalogDeProductos() {

        System.out.println("NAVEGANDO AL CATÁLOGO");
        Assertions.assertNotNull(catalogPage, "CatalogPage no debe ser null");
    }

    @Then("deberia ver la lista de productos disponibles")
    public void deberiaVerLaListaDeProductosDisponibles() {

        boolean isVisible = catalogPage.isProductListVisible();
        Assertions.assertTrue(isVisible,
                "La lista de productos debería estar visible en el catálogo");
    }



    @Given("que el usuario esta en el catalogo")
    public void queElUsuarioEstaEnElCatalogo() {

        System.out.println("USUARIO EN EL CATÁLOGO");
        boolean isCatalogDisplayed = catalogPage.isCatalogDisplayed();
        Assertions.assertTrue(isCatalogDisplayed,
                "El catálogo debería estar visible");
    }

    @When("busca el producto {string}")
    public void buscaElProducto(String productName) {

        System.out.println("BUSCANDO PRODUCTO: " + productName);
        catalogPage.searchProduct(productName);
    }

    @Then("deberia ver productos que contengan {string}")
    public void deberiaVerProductosQueContengan(String keyword) {

        boolean containsKeyword = catalogPage.areProductsContaining(keyword);
        Assertions.assertTrue(containsKeyword,
                "Los productos mostrados deberían contener el término: " + keyword);
    }


    @When("filtra los productos por la categoria {string}")
    public void filtraLosProductosPorLaCategoria(String category) {

        System.out.println("FILTRANDO POR CATEGORÍA: " + category);
        catalogPage.filterByCategory(category);
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void deberiaVerSoloProductosDeLaCategoria(String category) {

        boolean onlyFromCategory = catalogPage.areProductsFromCategory(category);
        Assertions.assertTrue(onlyFromCategory,
                "Solo deberían mostrarse productos de la categoría: " + category);
    }
}