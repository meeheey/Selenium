import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium4 {
    static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://duckduckgo.com/");

        WebElement searchBox = driver.findElement(By.id("searchbox_input"));
        searchBox.sendKeys("Wikipedia");
        WebElement searchBar = driver.findElement(By.cssSelector("button[type='submit']"));
        searchBar.click();
        WebElement wikipediaLink = driver.findElement(By.cssSelector("a[data-testid='result-title-a']"));
        wikipediaLink.click();

        // tag[atribut='vrednostAtributa']
        // css selector od klase: razmaci se zamenjuju tackama!

        // FLAKY testovi - nestabilni

        // Trazenje lokatora
        // ID - najcesce jedinstven
        // Name - posle ID najstabilniji, moze biti jedinstven
        // Class
        // CSS selector
        // Link tekst - taj element mora imati href i tekst zakacen za njega
        // Tag - koristi se kod pretraga elemenata unutar drugih elemenata
        // Relative xpath - skraacena verzija xpatha, dva sleda (//) traze element koji se zavrsava nekom putanjo
        // Absolute xpath - onaj sto smo koristili, najnestabilniji jer vrsi pretragu od pocetka i svaka promena u HTML moze da poremeti

        //WebElement primerKakoNapravitiCssLokator = driver.findElement(By.cssSelector("tag[atribut='vrednostAtributa']"));
    }
}
