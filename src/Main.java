import io.opentelemetry.sdk.trace.data.ExceptionEventData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

class main{
    public static void main(String[] args){
        WebDriver dr = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(dr, Duration.ofSeconds(7));

        try {
            dr.get("https://the-internet.herokuapp.com/dynamic_controls");
            dr.manage().window().maximize();

            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#checkbox input"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button [text()='Remove']"))).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("#checkbox input")));
            String sincheck = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message"))).getText();
            if (sincheck.equals("It's gone!")){
                System.out.println("el mensaje es correcto es: "+sincheck);
            }else {
                System.out.println("hay un error el mensaje no es el esperado "+ sincheck);
            }
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button [text()='Add']"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkbox")));

            WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#input-example input")));

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button [text()='Enable']"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#input-example input")));

            if (input.isEnabled()){
                input.sendKeys("Prueba Selenium ADSO");
            }
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button [text()='Disable']"))).click();

            if (input.getAttribute("value").equals("Prueba Selenium ADSO")){
                System.out.println("la prueba ha sido realizada con exito");
            }
            else {
                System.out.println("La prueba fallo en un momento crucial");
            }
        } catch (Exception e) {
            System.out.println("error en: "+e);
            throw new RuntimeException(e);
        }finally {
            dr.quit();
        }
    }
}