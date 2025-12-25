package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.HomePage;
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
    private HomePage homePage;

    @Before
    public void setUp() {
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);

        Assertions.assertNotNull(driver, "El driver no fue inicializado");
        Assertions.assertNotNull(loginPage, "LoginPage no fue inicializado");
    }

    @After
    public void tearDown() {
        AppiumConfig.quitDriver();
        driver = null;
        loginPage = null;
        homePage = null;
    }

    @Given("que el usuario esta en la pantalla de login")
    public void queElUsuarioEstaEnLaPantallaDeLogin() {
        Assertions.assertTrue(
                loginPage.isLoginButtonDisplayed(),
                "El usuario no se encuentra en la pantalla de login"
        );
    }

    @When("ingresa el email {string}")
    public void ingresaElEmail(String email) {
        loginPage.enterEmail(email);
    }

    @And("ingresa el password {string}")
    public void ingresaElPassword(String password) {
        loginPage.enterPassword(password);
    }

    @And("hacer clic en el boton login")
    public void haceClicEnElBotonLogin() {
        loginPage.clickLoginButton();
    }

    @Then("deberia acceder a la pantalla principal")
    public void deberiaAccederALaPantallaPrincipal() {
        Assertions.assertTrue(
                homePage.isHomeDisplayed(),
                "No se mostró la pantalla principal luego del login"
        );
    }

    @Then("deberia ver un mensaje de error")
    public void deberiaVerUnMensajeDeError() {
        Assertions.assertTrue(
                loginPage.isErrorMessageDisplayed(),
                "No se mostró el mensaje de error al fallar el login"
        );
    }
}
