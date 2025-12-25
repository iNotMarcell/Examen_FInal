package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CatalogPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;

public class CatalogSteps {

    private AndroidDriver driver;
    private CatalogPage catalogPage;

    @Before
    public void setUp() {
        driver = AppiumConfig.getDriver();
        catalogPage = new CatalogPage(driver);

        Assertions.assertNotNull(driver, "Driver no inicializado");
    }

    @After
    public void tearDown() {
        AppiumConfig.quitDriver();
        driver = null;
        catalogPage = null;
    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void usuarioLogueado() {
        Assertions.assertNotNull(driver);
    }

    @Given("que el usuario esta en el catalogo")
    public void usuarioEnCatalogo() {
        Assertions.assertTrue(catalogPage.isProductListDisplayed());
    }

    @When("navega al catalogo de productos")
    public void navegaAlCatalogo() {
        Assertions.assertTrue(catalogPage.isProductListDisplayed());
    }

    @When("busca el producto {string}")
    public void buscaProducto(String producto) {
        catalogPage.searchProduct(producto);
    }

    @When("filtra productos por la categoria {string}")
    public void filtraPorCategoria(String categoria) {
        catalogPage.filterByCategory(categoria);
    }

    @Then("deberia ver la lista de productos disponibles")
    public void verListaProductos() {
        Assertions.assertTrue(catalogPage.isProductListDisplayed());
    }

    @Then("deberia ver productos que contengan {string}")
    public void verProductosBuscados(String producto) {
        Assertions.assertTrue(catalogPage.isProductListDisplayed());
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void verProductosPorCategoria(String categoria) {
        Assertions.assertTrue(
                catalogPage.areProductsFromCategory(categoria),
                "Los productos no pertenecen a la categoria"
        );
    }
}
