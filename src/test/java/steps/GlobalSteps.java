
package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.net.URL;
import java.util.Objects;

public class GlobalSteps {

    public static WebDriver driver;

    @Before
    public void setup() {

        // Inicializar Chrome
        driver = new ChromeDriver();

        // Maximizar ventana
        driver.manage().window().maximize();

        // Eliminar cookies
        driver.manage().deleteAllCookies();

        // Implicit Wait de 10 segundos
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        // Navegar al HTML del examen
        URL pagina = Objects.requireNonNull(
                getClass().getClassLoader()
                        .getResource("login_acmebank.html")
        );

        driver.get(pagina.toExternalForm());
    }

    @After
    public void teardown() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (driver != null) {
            driver.quit();
        }
    }
}
