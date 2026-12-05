package steps;

import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;
public class ConfiguracionSteps {

    private final WebDriver driver;

    public ConfiguracionSteps(GlobalSteps global) {
        this.driver = global.driver;
    }

    @Given("la página de login se encuentra abierta")
    public void verificarPaginaLogin() {

        String url = driver.getCurrentUrl();

        assertTrue(
                url.contains("login_acmebank.html"),
                "No se abrió correctamente la página de login"
        );

        System.out.println("Página de login abierta correctamente");
    }
}
