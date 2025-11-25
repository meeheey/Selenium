import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumDomaci1 {
    static void main(String[] args) throws InterruptedException {
        // Radimo setup, kreiramo driver objekat, maksimizujemo prozor
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Odlazimo na stranu pretraživača DuckDuckGo
        driver.navigate().to("https://duckduckgo.com/");
        Thread.sleep(3000);

        // Unosimo pojam za pretragu u polje
        driver.findElement(By.xpath("/html/body/div/div/main/article/div[1]/div[1]/div[2]/div/header/div/section[2]/form/div/div/input")).sendKeys("Youtube Music");
        Thread.sleep(3000);

        // Udaramo enter
        driver.findElement(By.xpath("/html/body/div/div/main/article/div[1]/div[1]/div[2]/div/header/div/section[2]/form/div/div/input")).sendKeys(Keys.ENTER);
        Thread.sleep(3000);

        // Otvaramo prvi link za Youtube Music
        driver.findElement(By.xpath("/html/body/div[2]/div[6]/div[4]/div/div/div/div[2]/section[1]/ol/li[1]/article/div[3]/h2/a/span")).click();
        Thread.sleep(3000);

        // Pošto mi DuckDuckGo ne otvara novi tab, nema menjanja tabova
        // Unosimo pojam za pretragu u polje
        driver.findElement(By.xpath("/html/body/ytmusic-app/ytmusic-app-layout/ytmusic-nav-bar/div[2]/ytmusic-search-box/div/div[1]/input")).sendKeys("Never Gonna Give You Up");
        Thread.sleep(3000);

        // Udaramo enter
        driver.findElement(By.xpath("/html/body/ytmusic-app/ytmusic-app-layout/ytmusic-nav-bar/div[2]/ytmusic-search-box/div/div[1]/input")).sendKeys(Keys.ENTER);
        Thread.sleep(3000);

        // Pritiskamo dugme za puštanje pesme
        driver.findElement(By.xpath("/html/body/ytmusic-app/ytmusic-app-layout/div[4]/ytmusic-search-page/ytmusic-tabbed-search-results-renderer/div[2]/ytmusic-section-list-renderer/div[2]/ytmusic-card-shelf-renderer/div[2]/div[2]/div[1]/div/div[2]/div[2]/yt-button-renderer[1]/yt-button-shape/button/yt-touch-feedback-shape/div[2]")).click();
    }
}
