import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak2 {
    static void main() {
        //Zadatak 2
//Otvoriti browser i jos 5 tabova

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.google.com");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");

        //Na svakom tabu otvoriti URL po zelji
        ArrayList<String> listaTabova = new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(listaTabova.get(1));
        driver.navigate().to("https://rs.linkedin.com/");

        driver.switchTo().window(listaTabova.get(2));
        driver.navigate().to("https://www.joberty.com/sr/");

        driver.switchTo().window(listaTabova.get(3));
        driver.navigate().to("https://poslovi.infostud.com/");

        driver.switchTo().window(listaTabova.get(4));
        driver.navigate().to("https://www.helloworld.rs/");

        driver.switchTo().window(listaTabova.get(5));
        driver.navigate().to("https://itbootcamp.rs/?script=cir");

        //Zatvoriti sve tabove osim onog gde je otvoren Google

        for (int i = 0; i < listaTabova.size(); i++) {
            driver.switchTo().window(listaTabova.get(i));
            if (!driver.getCurrentUrl().equals("https://www.google.com/")) {
                driver.close();
            }
        }

        /*
        driver.close();
        driver.switchTo().window(listaTabova.get(4));
        driver.close();
        driver.switchTo().window(listaTabova.get(3));
        driver.close();
        driver.switchTo().window(listaTabova.get(2));
        driver.close();
        driver.switchTo().window(listaTabova.get(1));
        driver.close();

         */
    }
}
