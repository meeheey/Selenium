import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class SeleniumDomaci3B {
    // Testirati da li se knjiga obriše kada obrišete kolačiće
    static void main(String[] args) {

        // Početni setup, kreiranje driver i wait objekta, maksimizovanje prozora
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Odlazak na url, podešavanje implicitnog čekanja
        driver.navigate().to("https://www.amazon.com/Selenium-Framework-Design-Data-Driven-Testing/dp/1788473574?dchild=1&keywords=selenium+test&qid=1631829742&sr=8-2");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        // Tražimo button za dodavanje u cart, što treba da nas odvede na novu stranicu
        WebElement addToCartButton = driver.findElement(By.id("add-to-cart-button"));
        addToCartButton.click();

        // Nakon dodavanja bivamo redirektovani na novu stranicu, na kojoj biramo Go to Cart dugme
        WebElement goToCart = driver.findElement(By.cssSelector("a[href='/cart?ref_=sw_gtc']"));
        goToCart.click();
        wait.until(ExpectedConditions.urlToBe("https://www.amazon.com/cart?ref_=sw_gtc"));

        // Kada smo u cartu, brišemo sve kukije i osvežavamo stranicu
        driver.manage().deleteAllCookies();
        driver.navigate().refresh();

        // Tražimo odgovarajući web element koji je nosilac informacije da je korpa prazna i radimo asertaciju
        WebElement emptyCart = driver.findElement(By.id("sc-empty-cart"));
        Assert.assertTrue(emptyCart.isDisplayed());
    }
}
