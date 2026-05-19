import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.Assertion;

public class Zadatak5 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");

        WebElement practiceButton = driver.findElement(By.id("menu-item-20"));
        Thread.sleep(3000);
        practiceButton.click();

        Thread.sleep(3000);
        WebElement testLoginPageButton = driver.findElement(By.linkText("Test Login Page"));
        testLoginPageButton.click();

        WebElement usernameField = driver.findElement(By.id("username"));
        Thread.sleep(1000);
        usernameField.sendKeys("student");

        WebElement passwordField = driver.findElement(By.id("password"));
        Thread.sleep(1000);
        passwordField.sendKeys("Password123");

        Thread.sleep(1000);
        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        String expextedURL="https://practicetestautomation.com/logged-in-successfully/";
        String actualURL=driver.getCurrentUrl();
        Assert.assertEquals(actualURL,expextedURL);


        WebElement logOutButton=driver.findElement(By.linkText("Log out"));
        Assert.assertTrue(logOutButton.isDisplayed());

        WebElement title=driver.findElement(By.className("post-title"));
        Assert.assertEquals(title.getText(), "Logged In Successfully");




    }
}
