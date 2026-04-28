import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Scanner;

public class AutomatizacionSelenium {
    public static void main(String[] args) {
        System.out.println("--- Automatización de Consulta de Código y Acceso ---");

        // 1. Solicitar la matrícula al usuario por consola
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa tu matrícula: ");
        String matricula = scanner.nextLine().trim();

        if (matricula.isEmpty()) {
            System.out.println("Error: No ingresaste ninguna matrícula.");
            scanner.close();
            return;
        }

        // Inicializar WebDriver (Abre el navegador Chrome)
        // Nota: Asegúrate de tener la librería de Selenium añadida a tu proyecto (build path/lib)
        System.out.println("Iniciando el navegador...");
        WebDriver driver = new ChromeDriver();

        try {
            // Configurar espera implícita
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 2. Abrir el navegador e ir a la primera página
            String urlCodigo = "http://www.pino.mx/ti/codigo01.php";
            System.out.println("Navegando a " + urlCodigo + " ...");
            driver.get(urlCodigo);

            // 3. Ingresar la matrícula en el cuadro de texto y enviar el formulario
            WebElement campoMatricula1 = driver.findElement(By.id("matricula"));
            campoMatricula1.sendKeys(matricula);

            WebElement botonEnviar1 = driver.findElement(By.name("Enviar"));
            botonEnviar1.click();

            // 4. Recuperar el código correspondiente a esa matrícula
            WebElement campoCodigo = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("codigo")));
            String codigoObtenido = campoCodigo.getAttribute("value");
            System.out.println("Código obtenido: " + codigoObtenido);

            // 5. Ir a la segunda página
            String urlAcceso = "http://www.pino.mx/ti/acceso01.php";
            System.out.println("Navegando a " + urlAcceso + " ...");
            driver.get(urlAcceso);

            // 6. Ingresar la matrícula y el código, y enviar el formulario
            WebElement campoMatricula2 = driver.findElement(By.id("matricula"));
            campoMatricula2.sendKeys(matricula);

            WebElement campoCodigo2 = driver.findElement(By.id("codigo"));
            campoCodigo2.sendKeys(codigoObtenido);

            WebElement botonEnviar2 = driver.findElement(By.name("Enviar"));
            botonEnviar2.click();

            // 7. Obtener el ID de confirmación resultante
            WebElement campoConfirmacion = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("confirmacion")));
            String idConfirmacion = campoConfirmacion.getAttribute("value");

            // 8. Mostrar en consola el resultado final
            System.out.println("\n==================================================");
            System.out.println("                 RESULTADO FINAL                  ");
            System.out.println("Matrícula: " + matricula + " | Código: " + codigoObtenido + " | ID Confirmación: " + idConfirmacion);
            System.out.println("==================================================\n");

            // Pausa breve para observar el resultado antes de cerrar
            Thread.sleep(3000);

        } catch (Exception e) {
            System.out.println("Ocurrió un error durante la ejecución: " + e.getMessage());
        } finally {
            // 9. Cerrar el navegador al finalizar (aunque ocurra un error)
            System.out.println("Cerrando el navegador...");
            driver.quit();
            scanner.close();
        }
    }
}
