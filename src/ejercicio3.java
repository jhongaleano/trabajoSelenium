import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ejercicio3 {
    public static void main(){
        WebDriver dr = new ChromeDriver();
        WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(7));

        try {
            dr.get("https://playwrightlab.github.io/index.html ");
            dr.manage().window().maximize();

            WebElement input = wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("toggleInput")));
            WebElement disable = wt.until(ExpectedConditions.elementToBeClickable(By.id("disableBtn")));
            WebElement enable = wt.until(ExpectedConditions.elementToBeClickable(By.id("enableBtn")));

            input.sendKeys("Automatización ADSO");
            disable.click();

            wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("toggleInput")));
            if (!input.isDisplayed()){
                System.out.println("error no se desahabilito el campo");
            }

            enable.click();
            wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("toggleInput")));
            if (!input.isDisplayed()){
                System.out.println(" se habilito el campo");
            }

            input.clear();
            input.sendKeys("Prueba exitosa");

            if (input.getAttribute("value").equals("Prueba exitosa")){
                System.out.println("La prueba se realizo con exito");
            }else {
                System.out.println("La prueba fallo en algun punto");
            }

        } catch (Exception e) {
            System.out.println("Error en: "+e);
            throw new RuntimeException(e);
        }finally {
            dr.quit();
        }
    }
}
