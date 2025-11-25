import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zadatak4 {
    //Zadatak 4
    //Otici na neki pretrazivac
    //Zatim ukucati "Wikipedia" u polje za pretragu
    //Odraditi pretragu i otvoriti stranicu
    //Na stranici Wikipedia pretraziti "Nikola Tesla"

    static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://duckduckgo.com/");
        WebElement searchBar = driver.findElement(By.id("searchbox_input"));
        searchBar.sendKeys("Wikipedia");
        searchBar.sendKeys(Keys.ENTER);
        WebElement wikipediaLink = driver.findElement(By.cssSelector("a[data-testid='result-title-a']"));
        wikipediaLink.click();
        WebElement wikipediaSearchBar = driver.findElement(By.id("searchInput"));
        wikipediaSearchBar.sendKeys("Nikola Tesla");
        wikipediaSearchBar.sendKeys(Keys.ENTER);
    }
}
