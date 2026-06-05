package clase3.pruebasproyecto.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class prueba1 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("http://localhost:4200/");
            driver.manage().window().maximize();

            WebElement user = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("profile-img"))
            );

            Thread.sleep(Duration.ofMillis(1000));
            user.click();
            Thread.sleep(Duration.ofMillis(1000));


            WebElement menu = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("btn-login"))
            );
            Thread.sleep(Duration.ofMillis(1000));
            menu.click();
            Thread.sleep(Duration.ofMillis(1000));

            WebElement correo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("correo"))
            );
            Thread.sleep(Duration.ofMillis(1000));
            correo.sendKeys("prueba@gmail.com");
            Thread.sleep(Duration.ofMillis(1000));

            WebElement contrasena = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("contrasena"))
            );
            Thread.sleep(Duration.ofMillis(1000));
            contrasena.sendKeys("Prueba1234");
            Thread.sleep(Duration.ofMillis(1000));

            WebElement login = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("login"))
            );
            Thread.sleep(Duration.ofMillis(1000));
            login.click();
            Thread.sleep(Duration.ofMillis(1000));

            WebElement texto = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.tagName("h6"))
            );
            Thread.sleep(Duration.ofMillis(1000));


            if (!texto.getText().equals("Cuida tu mente,")) {
                System.out.println( "texto encontrado: "+ texto.getText() + " Prueba Exitosa :D");
            }else {
                System.out.println(texto.getText() + "prueba fallida");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();
        }


    }
}
