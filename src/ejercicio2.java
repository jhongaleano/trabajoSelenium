import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ejercicio2 {
    public static void main(){
        WebDriver dr = new ChromeDriver();
        WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(7));

        try {
            dr.get("https://the-internet.herokuapp.com/dynamic_loading");
            dr.manage().window().maximize();

            wt.until(ExpectedConditions.elementToBeClickable(By.linkText("Example 1: Element on page that is hidden"))).click();

            wt.until(ExpectedConditions.elementToBeClickable(By.xpath("//button [text()='Start']"))).click();

            String texto = wt.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#finish h4"))).getText();

            if (texto.equals("Hello World!")){
                System.out.println("el texto es valido: "+texto);
            }else {
                System.out.println("El primer texto es incorrecto");
            }

            dr.get("https://the-internet.herokuapp.com/dynamic_loading");


            wt.until(ExpectedConditions.elementToBeClickable(By.linkText("Example 2: Element rendered after the fact"))).click();

            wt.until(ExpectedConditions.elementToBeClickable(By.xpath("//button [text()='Start']"))).click();

            String texto2 = wt.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#finish h4"))).getText();

            if (texto2.equals("Hello World!")){
                System.out.println("el segundo texto es valido: "+texto2);

                System.out.println("La prueba ha sido exitosa");
            }else {
                System.out.println("El segundo texto es incorrecto");
                System.out.println("la prueba fallo");
            }
        } catch (Exception e) {
            System.out.println("error en "+ e);
            throw new RuntimeException(e);
        }finally {
           dr.quit();
        }
    }
}
