package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
public class LoginSteps {

    private final WebDriver driver;

    public LoginSteps(GlobalSteps global) {
        this.driver = global.driver;
    }

    @Given("la página de login se encuentra abierta")
    public void verificarPaginaLogin() {

    }

    @When("se completa el formulario con el usuario {string} y la contraseña {string} y se presiona Login")
    public void completarFormularioLogin(String usuario, String contrasena) {

    }

    @Then("se verifica que aparece el mensaje {string}")
    public void verificarMensaje(String mensaje) {

    }
}