import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Zadatak5 {
    //Zadatak 5
    //Na linku https://practicetestautomation.com/ otici do login stranice, uradite log in i dodajte asertacije
    static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");
        WebElement link1 = driver.findElement(By.id("menu-item-20"));
        link1.click();
        WebElement link2 = driver.findElement(By.cssSelector("a[href='https://practicetestautomation.com/practice-test-login/'"));
        link2.click();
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
}
