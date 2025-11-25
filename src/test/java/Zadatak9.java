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
import java.util.ArrayList;

public class Zadatak9 {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        // Početni setup, kreiranje driver i wait objekta, maksimizovanje prozora
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Odlazak na stranicu
        driver.navigate().to("https://demoqa.com/");

        // Kreiranje liste svih kartica
        ArrayList<WebElement> cards = new ArrayList<>(driver.findElements(By.className("card-body")));

        // Traženje kartice s određenim natpisom
        for (WebElement card : cards) {
            if (card.getText().equals("Elements")) {
                card.click();
                break;
            }

        }

        WebElement webTablesButton = driver.findElement(By.id("item-3"));
        webTablesButton.click();
    }

    @Test
    public void test1() {
        addRow("Dragan", "Jovanović", "jovanovicd@gmail.com", "20", "20000", "QA");
        ArrayList<WebElement> rows = new ArrayList<>(driver.findElements(By.cssSelector("div[role='row']")));
        Assert.assertEquals(rows.size(), 11);
    }

    @Test
    public void test2() {
        addRow("Radan", "Jovanović", "jovanovicr@gmail.com", "60", "50000", "CEO");
        addRow("Bosiljka", "Jovanović Puž", "jovanovicb@gmail.com", "25", "10000", "HR");
        addRow("Siniša", "Puž", "sinke98@gmail.com", "28", "20000", "QA");
        ArrayList<WebElement> rows = new ArrayList<>(driver.findElements(By.cssSelector("div[role='row']")));
        System.out.println(rows.size());
        Assert.assertEquals(rows.size(), 13);
    }

    public void addRow(String firstName, String lastName, String email, String age, String salary, String department) {
        WebElement addButton = driver.findElement(By.id("addNewRecordButton"));
        addButton.click();
        WebElement firstNameField = driver.findElement(By.id("firstName"));
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
        WebElement lastNameField = driver.findElement(By.id("lastName"));
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
        WebElement emailField = driver.findElement(By.id("userEmail"));
        emailField.clear();
        emailField.sendKeys(email);
        WebElement ageField = driver.findElement(By.id("age"));
        ageField.clear();
        ageField.sendKeys(age);
        WebElement salaryField = driver.findElement(By.id("salary"));
        salaryField.clear();
        salaryField.sendKeys(salary);
        WebElement departmentField = driver.findElement(By.id("department"));
        departmentField.clear();
        departmentField.sendKeys(department);
        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();
    }
}