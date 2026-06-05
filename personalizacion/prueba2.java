package clase3.pruebasproyecto.personalizacion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class prueba2 {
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
            contrasena.sendKeys("Prueba190908*");
            Thread.sleep(Duration.ofMillis(1000));

            WebElement login = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("login"))
            );
            Thread.sleep(Duration.ofMillis(1000));
            login.click();
            Thread.sleep(Duration.ofMillis(1000));

            WebElement user2 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("profile-img"))
            );

            Thread.sleep(Duration.ofMillis(1000));
            user2.click();
            Thread.sleep(Duration.ofMillis(1000));

            WebElement menu2 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("btn-settings"))
            );
            Thread.sleep(Duration.ofMillis(1000));
            menu2.click();
            Thread.sleep(Duration.ofMillis(1000));

            WebElement contrasenaA = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("contrasenaA"))
            );
            Thread.sleep(Duration.ofMillis(1000));
            contrasenaA.click();
            contrasenaA.sendKeys("Prueba190908*");
            Thread.sleep(Duration.ofMillis(1000));

            WebElement contrasenaN = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("contrasenaN"))
            );
            Thread.sleep(Duration.ofMillis(1000));
            contrasenaN.click();
            contrasenaN.sendKeys("Prueba190908*9");
            Thread.sleep(Duration.ofMillis(1000));

            WebElement cambioC = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("cambioC"))
            );


            Thread.sleep(Duration.ofMillis(1000));

            if (cambioC.isEnabled()) {
                cambioC.click();
                System.out.println( "prueba exitosa");
            }else {
                System.out.println("prueba fallida");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();
        }
    }
}

