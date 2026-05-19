import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class DomaciPonedeljak {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.navigate().to("https://practice.expandtesting.com/login");

    }

    @Test(priority = 1)
    public void userCanRegister() throws InterruptedException {

        WebElement here=driver.findElement(By.linkText("here"));
        here.click();


        WebElement usernameField= driver.findElement(By.className("form-control"));
        WebElement passwordField=driver.findElement(By.id("password"));
        WebElement confirmPasswordField= driver.findElement(By.id("confirmPassword"));
        WebElement registerButton=driver.findElement(By.cssSelector("button[type='submit']"));

        usernameField.clear();
        usernameField.sendKeys("NikolaQA");
        passwordField.clear();
        passwordField.sendKeys("sifranikolaqa");
        confirmPasswordField.clear();
        confirmPasswordField.sendKeys("sifranikolaqa");
        registerButton.click();

        WebElement registeredMessage=driver.findElement(By.id("flash"));
        String expectedMessage="Successfully registered, you can log in now.";

        Assert.assertEquals(registeredMessage.getText(),expectedMessage);




    }

}

