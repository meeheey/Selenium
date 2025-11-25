import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zadatak1 {
    static void main(String[] args) {
        //Zadatak 1
//Pokrenite browser, idite na Linkedin sajt, uradite refresh, idite na Joberty sajt
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://rs.linkedin.com/");
        driver.navigate().refresh();
        driver.navigate().to("https://www.joberty.com/sr/");
//vratite se nazad i odstampajte poslednji URL na kom se nalazite
        driver.navigate().back();
        System.out.print("Trenutni url: ");
        System.out.println(driver.getCurrentUrl());
//na kraju zatvorite driver
        driver.quit();
    }
}
