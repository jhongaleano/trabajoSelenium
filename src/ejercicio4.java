import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ejercicio4 {
    public static void main(){
        WebDriver dr = new ChromeDriver();
        WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(7));

        try {
            dr.get("https://qaplayground.vercel.app/ ");
            dr.manage().window().maximize();
            //((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", seccionDropdowns);



            ((JavascriptExecutor)dr).executeScript("arguments[0].scrollIntoView({block: 'center'})", wt.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#s4"))));

            WebElement listaDesplegable = wt.until(ExpectedConditions.elementToBeClickable(By.id("sel-dynamic")));

            WebElement boton = wt.until(ExpectedConditions.elementToBeClickable(By.id("btn-load-dropdown")));


            Select lista = new Select(listaDesplegable);

            List<WebElement> opciones = lista.getOptions();
            int opciones_iniciales = opciones.size();

            System.out.println("La cantidad inicial de elementos es: "+ opciones_iniciales);

            boton.click();

            int total = wt.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                    By.cssSelector("#sel-dynamic option"), opciones_iniciales
            )).size();

            lista.selectByVisibleText("Option Beta");

            String primera_opcion = lista.getFirstSelectedOption().getText();

            lista.selectByVisibleText("Option Epsilon");

            String segunda_opcion = lista.getFirstSelectedOption().getText();

            if (primera_opcion.equals("Option Beta") && segunda_opcion.equals("Option Epsilon")){
                System.out.println("las opciones selecionadas son: "+primera_opcion+", "+segunda_opcion);

                System.out.println("la prueba ha sido realizada con exito");
            }else {
                System.out.println("la prueba ha fallado.");
            }

        } catch (Exception e) {
            System.out.println("Error en: "+e);
            throw new RuntimeException(e);
        }finally {
            dr.quit();
        }
    }
}
