import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class SeleniumDomaci2A {
    // 2. Na sajtu https://www.saucedemo.com/ otvoriti login stranicu i izvršiti logovanje koristeći:
    // 1) validne kredencijale

    static void main(String[] args) {
        // Početni setup, kreiranje objekta, maksimizovanje prozora
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Odlazak na sajt koji testiramo
        driver.navigate().to("https://www.saucedemo.com/");

        // Pronalazimo field username i čistimo ga
        WebElement usernameField = driver.findElement(By.id("user-name"));
        usernameField.clear();

        // Pronalazimo field password i čistimo ga
        WebElement passwordField = driver.findElement(By.id("password"));
        usernameField.clear();

        // Pronalazimo login button
        WebElement loginButton = driver.findElement(By.id("login-button"));

        // Unosimo validne kredencijale i klikćemo na login dugme
        usernameField.sendKeys("standard_user");
        passwordField.sendKeys("secret_sauce");
        loginButton.click();

        // Proveravamo da li smo završili na pravoj url adresi
        String expectedUrl = "https://www.saucedemo.com/inventory.html";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);

        // Proveravamo da li se pojavio cart
        WebElement cart = driver.findElement(By.cssSelector("a[data-test='shopping-cart-link']"));
        Assert.assertTrue(cart.isDisplayed());
    }
}
