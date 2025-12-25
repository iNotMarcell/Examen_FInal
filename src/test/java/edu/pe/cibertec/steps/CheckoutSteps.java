package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CheckoutPage;
import edu.pe.cibertec.pages.ShippingPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {

    private AndroidDriver driver;
    private CheckoutPage checkoutPage;
    private ShippingPage shippingPage;

    @Before
    public void setUp() {
        driver = AppiumConfig.getDriver();
        checkoutPage = new CheckoutPage(driver);
        shippingPage = new ShippingPage(driver);

        Assertions.assertNotNull(driver, "Driver no inicializado");
    }

    @After
    public void tearDown() {
        AppiumConfig.quitDriver();
        driver = null;
        checkoutPage = null;
        shippingPage = null;
    }

    @Given("que el usuario tiene productos en el carrito")
    public void usuarioConProductos() {
        Assertions.assertNotNull(driver);
    }

    @When("procede al checkout")
    public void procedeCheckout() {
        checkoutPage.proceedToCheckout();
    }

    @When("ingresa los datos de envio")
    public void ingresaDatosEnvio() {
        shippingPage.enterAddress("Av. Siempre Viva 742");
    }

    @When("confirma la compra")
    public void confirmaCompra() {
        shippingPage.confirmPurchase();
    }

    @Then("deberia ver el mensaje de compra exitosa")
    public void verMensajeExitoso() {
        Assertions.assertTrue(
                shippingPage.isSuccessMessageDisplayed(),
                "No se mostró mensaje de compra exitosa"
        );
    }

    @Given("que el usuario tiene el carrito vacio")
    public void carritoVacio() {
        Assertions.assertNotNull(driver);
    }

    @When("intenta proceder al checkout")
    public void intentaCheckout() {
        checkoutPage.proceedToCheckout();
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void verMensajeCarritoVacio() {
        Assertions.assertTrue(
                checkoutPage.isEmptyCartMessageDisplayed(),
                "No se mostró mensaje de carrito vacío"
        );
    }
}
