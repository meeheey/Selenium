import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class Selenium8 {
    static void main(String[] args) {
        // Početni setup, kreiranje driver i wait objekta, maksimizovanje prozora
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Odlazak na stranicu
        driver.navigate().to("https://demoqa.com/");

        // Kreiranje liste svih kartica
        ArrayList <WebElement> cards = new ArrayList<>(driver.findElements(By.className("card-body")));

        // Traženje kartice s određenim natpisom
        for (WebElement card : cards) {
            if (card.getText().equals("Widgets")) {
                card.click();
                break;
            }
        }
    }
}
