package steps;

import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;

public class ConfiguracionSteps {

    private final WebDriver driver;

    public ConfiguracionSteps(GlobalSteps global) {
        this.driver = global.driver;
    }

    @Given("la página de login se encuentra abierta")
    public void verificarPaginaLogin() {
        // Pendiente de implementación
    }
}
