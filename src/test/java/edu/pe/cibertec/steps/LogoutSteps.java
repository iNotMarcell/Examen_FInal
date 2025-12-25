package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.ProfilePage;
import edu.pe.cibertec.pages.LoginPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;

public class LogoutSteps {

    private AndroidDriver driver;
    private ProfilePage profilePage;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        driver = AppiumConfig.getDriver();
        profilePage = new ProfilePage(driver);
        loginPage = new LoginPage(driver);

        Assertions.assertNotNull(driver, "Driver no inicializado");
    }

    @After
    public void tearDown() {
        AppiumConfig.quitDriver();
        driver = null;
        profilePage = null;
        loginPage = null;
    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void usuarioLogueado() {
        Assertions.assertNotNull(driver);
    }

    @When("hace clic en el menu de usuario")
    public void abreMenuUsuario() {
        profilePage.openProfileMenu();
        Assertions.assertTrue(profilePage.isLogoutButtonVisible());
    }

    @When("hace clic en cerrar sesion")
    public void cerrarSesion() {
        profilePage.clickLogout();
    }

    @Then("deberia regresar a la pantalla de login")
    public void regresaLogin() {
        Assertions.assertTrue(
                loginPage.isLoginButtonDisplayed(),
                "No se mostró la pantalla de login luego del logout"
        );
    }
}
