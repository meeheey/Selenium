import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class SeleniumDomaci3A {
    // Testirati dodavanje knjige u korpu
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

        // Čekamo dok se ne učitaju dva button (Proceed to Checkout i Go to Cart)
        wait.until(ExpectedConditions.and(
                ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("input[name='proceedToRetailCheckout']"))),
                ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("a[href='/cart?ref_=sw_gtc']"))))
        );

        // Proveravao ima li Proceed to Checkout button
        WebElement proceedToCheckoutButton = driver.findElement(By.cssSelector("input[name='proceedToRetailCheckout']"));
        Assert.assertTrue(proceedToCheckoutButton.isDisplayed());

        // Proveravamo ima li Go to Cart buttona
        WebElement goToCart = driver.findElement(By.cssSelector("a[href='/cart?ref_=sw_gtc']"));
        Assert.assertTrue(goToCart.isDisplayed());

        // Idemo u cart
        goToCart.click();

        // Proveravamo da li je cart aktivan (tj. nije prazan)
        WebElement activeCart = driver.findElement(By.id("activeCartViewForm"));
        Assert.assertTrue(activeCart.isDisplayed());
    }
}
