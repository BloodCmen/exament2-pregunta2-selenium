package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.openqa.selenium.By;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class LoginSteps {

    private final WebDriver driver;

    public LoginSteps(GlobalSteps global) {
        this.driver = global.driver;
    }

    @Given("la página de login se encuentra abierta")
    public void verificarPaginaLogin() {
        String url = driver.getCurrentUrl();

        assertTrue(
                url.contains("login_acmebank.html"),
                "No se abrió correctamente la página de login"
        );
    }

    @When("se completa el formulario con el usuario {string} y la contraseña {string} y se presiona Login")
    public void completarFormularioLogin(String usuario, String contrasena) {
        driver.findElement(By.id("username")).sendKeys(usuario);
        driver.findElement(By.id("password")).sendKeys(contrasena);
        driver.findElement(By.id("loginBtn")).click();
    }

    @Then("se verifica que aparece el mensaje {string}")
    public void verificarMensaje(String mensaje) {
        String mensajeObtenido = driver.findElement(By.id("mensaje")).getText();

        assertEquals(mensaje, mensajeObtenido);
    }
}