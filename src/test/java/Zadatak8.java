import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Zadatak8 {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        // Početni setup, kreiranje driver i wait objekta, maksimizovanje prozora
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // Odlazak na stranicu za testiranje
        driver.navigate().to("https://practicetestautomation.com/");
        // Pronalazak linka za odlazak na Practice
        WebElement link1 = driver.findElement(By.id("menu-item-20"));
        link1.click();
        // Pronalazak linka za odlazak na login stranic
        WebElement link2 = driver.findElement(By.cssSelector("a[href='https://practicetestautomation.com/practice-test-login/'"));
        link2.click();
    }

    @Test
    public void loginWithCorrectCredentials() {
        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.clear();
        WebElement passwordField = driver.findElement(By.id("password"));
        usernameField.clear();
        WebElement submitButton = driver.findElement(By.id("submit"));
        usernameField.sendKeys("student");
        passwordField.sendKeys("Password123");
        submitButton.click();
        String expectedUrl = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
        String expectedPostTitle = "Logged In Successfully";
        WebElement postTitle = driver.findElement(By.cssSelector("h1[class='post-title'"));
        Assert.assertEquals(postTitle.getText(), expectedPostTitle);
        WebElement logOutButton = driver.findElement(By.cssSelector("a[href='https://practicetestautomation.com/practice-test-login/']"));
        Assert.assertTrue(logOutButton.isDisplayed());
    }

    @Test
    public void loginWithInvalidUsername() {
        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.clear();
        WebElement passwordField = driver.findElement(By.id("password"));
        usernameField.clear();
        WebElement submitButton = driver.findElement(By.id("submit"));
        usernameField.sendKeys("Student");
        passwordField.sendKeys("Password1234");
        submitButton.click();
        String expectedUrl = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
        String expectedErrorMessage = "Your username is invalid!";
        WebElement errorMessage = driver.findElement(By.id("error"));
        Assert.assertEquals(errorMessage.getText(), expectedErrorMessage);
    }

    @Test
    public void loginWithNoUsername() {
        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.clear();
        WebElement passwordField = driver.findElement(By.id("password"));
        usernameField.clear();
        WebElement submitButton = driver.findElement(By.id("submit"));
        passwordField.sendKeys("Password123");
        submitButton.click();
        String expectedUrl = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
        String expectedErrorMessage = "Your username is invalid!";
        WebElement errorMessage = driver.findElement(By.id("error"));
        Assert.assertEquals(errorMessage.getText(), expectedErrorMessage);
    }

    @Test
    public void loginWithInvalidPassword() {
        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.clear();
        WebElement passwordField = driver.findElement(By.id("password"));
        usernameField.clear();
        WebElement submitButton = driver.findElement(By.id("submit"));
        usernameField.sendKeys("student");
        passwordField.sendKeys("Password1234");
        submitButton.click();
        String expectedUrl = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
        String expectedErrorMessage = "Your password is invalid!";
        WebElement errorMessage = driver.findElement(By.id("error"));
        Assert.assertEquals(errorMessage.getText(), expectedErrorMessage);
    }

    @Test
    public void loginWithNoPassword() {
        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.clear();
        WebElement passwordField = driver.findElement(By.id("password"));
        usernameField.clear();
        WebElement submitButton = driver.findElement(By.id("submit"));
        usernameField.sendKeys("student");
        submitButton.click();
        String expectedUrl = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
        String expectedErrorMessage = "Your password is invalid!";
        WebElement errorMessage = driver.findElement(By.id("error"));
        Assert.assertEquals(errorMessage.getText(), expectedErrorMessage);
    }

    @Test
    public void loginWithNoCredentials() {
        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.clear();
        WebElement passwordField = driver.findElement(By.id("password"));
        usernameField.clear();
        WebElement submitButton = driver.findElement(By.id("submit"));
        passwordField.sendKeys("Password123");
        submitButton.click();
        String expectedUrl = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
        String expectedErrorMessage = "Your username is invalid!";
        WebElement errorMessage = driver.findElement(By.id("error"));
        Assert.assertEquals(errorMessage.getText(), expectedErrorMessage);
    }

    @Test
    public void logout() {
        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.clear();
        WebElement passwordField = driver.findElement(By.id("password"));
        usernameField.clear();
        WebElement submitButton = driver.findElement(By.id("submit"));
        usernameField.sendKeys("student");
        passwordField.sendKeys("Password123");
        submitButton.click();
        WebElement logOutButton = driver.findElement(By.cssSelector("a[href='https://practicetestautomation.com/practice-test-login/']"));
        logOutButton.click();
        String expectedUrl = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
        WebElement submitButton1 = driver.findElement(By.id("submit"));
        Assert.assertTrue(submitButton1.isDisplayed());
    }
}
