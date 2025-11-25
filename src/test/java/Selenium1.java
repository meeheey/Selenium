import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium1 {
    static void main(String[] args) {

        WebDriverManager.chromedriver().setup(); // U ovoj komandi postavljam drajver
        WebDriver driver = new ChromeDriver(); // Kreiranje objekta

        //driver.get("https://www.google.com"); // Jedan nacin za otvaranje linka
        driver.manage().window().maximize(); // uvecati prozor

        driver.navigate().to("https://www.google.com"); // drugi način za otvaranje linka
        //url mora biti u url formi, sa https://
        System.out.print("Trenutni url: ");
        System.out.println(driver.getCurrentUrl()); //vraća trenutni url

        driver.navigate().to("https://www.youtube.com");
        System.out.print("Trenutni url: ");
        System.out.println(driver.getCurrentUrl());

        driver.navigate().back();
        System.out.print("Trenutni url: ");
        System.out.println(driver.getCurrentUrl());

        driver.navigate().forward();
        System.out.print("Trenutni url: ");
        System.out.println(driver.getCurrentUrl());

        driver.navigate().refresh();

        driver.quit();
    }
}
