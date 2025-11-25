import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class SeleniumDomaci4 {
    /*
    Testirati prijavu na sajt https://demoqa.com/login pomocu kolačića.
    Test postavlja potrebne kolačiće i otvara stranicu za prijavu kako bi simulirao ulogovanog korisnika, zatim briše kolačiće i proverava da li je korisnik izlogovan.
    Koristiti anotacije
     */

    WebDriver driver;
    WebDriverWait wait;

    @Test
    public void sessionTokenDeletion() {
        // Početni setup, kreiranje driver i wait objekta, maksimizovanje prozora
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        driver.manage().window().maximize();

        // Odlazak na stranicu za testiranje
        driver.navigate().to("https://demoqa.com/login");

        // Kreiranje objekata za polja, unos kredencijala i klik na submit
        WebElement usernameField = driver.findElement(By.id("userName"));
        usernameField.clear();
        WebElement passwordField = driver.findElement(By.id("password"));
        usernameField.clear();
        WebElement loginButton = driver.findElement(By.id("login"));
        usernameField.sendKeys("testUser");
        passwordField.sendKeys("Password@123");
        loginButton.click();

        // Proveravamo da li smo se ulogovali
        wait.until(ExpectedConditions.urlToBe("https://demoqa.com/profile"));
        String expectedUrl = "https://demoqa.com/profile";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);

        // Brišemo token za ovu sesiju (ne možemo napraviti objekat Cookie pošto je nasumično generisana vrednost, ali ga možemo naći po imenu i obrisati)
        driver.manage().deleteCookieNamed("token");
        driver.navigate().refresh();

        // Proveravamo da li je label koji nosi informaciju o tome da nismo ulogovani prikazan
        WebElement label = driver.findElement(By.id("notLoggin-label"));
        Assert.assertTrue(label.isDisplayed());
    }
    }
