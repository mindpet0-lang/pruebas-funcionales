package clase3.pruebasproyecto.register;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class prueba1 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("http://localhost:4200/register");
            driver.manage().window().maximize();

            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                System.out.println("--- Iniciando pruebas de Registro en MindPet ---");

                WebElement inputNombre = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[formControlName='nombre']")));
                WebElement inputCorreo = driver.findElement(By.cssSelector("input[formControlName='correo']"));
                WebElement inputPass = driver.findElement(By.cssSelector("input[formControlName='contrasena']"));
                WebElement inputPassC = driver.findElement(By.cssSelector("input[formControlName='contrasenaC']"));
                WebElement inputFecha = driver.findElement(By.cssSelector("input[formControlName='fechaNacimiento']"));
                WebElement checkTerminos = driver.findElement(By.cssSelector("input[formControlName='terminos']"));
                WebElement btnRegistrar = driver.findElement(By.cssSelector("button.boton"));



                System.out.println("\n[Test 1] Probando validación de edad mínima...");

                inputFecha.sendKeys("01/01/2024");

                inputNombre.click();

                WebElement errorEdad = wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//p[contains(text(), 'Debes tener al menos 13 años')]")
                ));
                System.out.println(" Validación de edad funciona: '" + errorEdad.getText() + "'");

                inputFecha.clear();



                System.out.println("\n[Test 2] Llenando formulario con datos válidos...");

                inputNombre.sendKeys("OtterDevJava");
                inputCorreo.sendKeys("java_tester@mindpet.com");

                inputPass.sendKeys("Nutria2026");
                inputPassC.sendKeys("Nutria2026");

                inputFecha.sendKeys("15/05/2000");

                if (!checkTerminos.isSelected()) {
                    checkTerminos.click();
                }

                if (btnRegistrar.isEnabled()) {
                    System.out.println(" Formulario válido detectado. El botón de registro está habilitado.");
                    btnRegistrar.click();
                    System.out.println(" Formulario enviado con éxito desde Java.");

                } else {
                    System.out.println(" Error: El botón sigue deshabilitado. Revisa si alguna validación reactiva falló.");
                }

            } catch (Exception e) {
                System.out.println(" Ocurrió un error durante la prueba: " + e.getMessage());
            } finally {
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    driver.quit();
                }
            }
        } finally {

        }
    }
}