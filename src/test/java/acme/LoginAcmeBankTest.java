package acme;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Paths;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LoginAcmeBankTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        // 1 y 2. Configurar e inicializar el driver de Chrome
        driver = new ChromeDriver();
        // 3. Maximizar ventana
        driver.manage().window().maximize();
        // 4. Eliminar cookies
        driver.manage().deleteAllCookies();
        // 5. Implicit wait de 10 segundos
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // 6. Navegar a la página del ejercicio
        String url = Paths.get("src/test/resources/login_acmebank.html").toUri().toString();
        driver.get(url);
    }

    @Test
    @DisplayName("Escenario 1 - Login exitoso")
    void shouldShowWelcomeMessageWhenCredentialsAreValid() throws InterruptedException {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        Thread.sleep(2000);

        assertEquals("Bienvenido, admin", mensaje);
    }

    @Test
    @DisplayName("Escenario 2 - Credenciales inválidas")
    void shouldShowInvalidCredentialsMessageWhenCredentialsAreWrong() throws InterruptedException {
        driver.findElement(By.id("username")).sendKeys("usuario");
        driver.findElement(By.id("password")).sendKeys("clave");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        Thread.sleep(2000);

        assertEquals("Credenciales inválidas", mensaje);
    }

    @Test
    @DisplayName("Escenario 3 - Campos vacíos")
    void shouldShowRequiredFieldsMessageWhenFieldsAreEmpty() throws InterruptedException {
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        Thread.sleep(2000);

        assertEquals("Todos los campos son obligatorios", mensaje);
    }

    @AfterEach
    void tearDown() {
        // Cerrar la sesión del navegador
        if (driver != null) {
            driver.quit();
        }
    }
}