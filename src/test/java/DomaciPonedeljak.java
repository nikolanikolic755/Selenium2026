import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class DomaciPonedeljak {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void pageSetUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.navigate().to("https://practice.expandtesting.com/login");
    }

    @Test(priority = 1)
    public void userCanRegisterAndLogin() throws InterruptedException {

        WebElement here = driver.findElement(By.linkText("here"));
        here.click();

        String username = "bootcamp12" + System.currentTimeMillis();
        String password = "sifra";

        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("register"))));

        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement confirmPasswordField = driver.findElement(By.id("confirmPassword"));
        WebElement registerButton = driver.findElement(By.cssSelector("button[type='submit']"));

        usernameField.clear();
        usernameField.sendKeys(username);
        passwordField.clear();
        passwordField.sendKeys(password);
        confirmPasswordField.clear();
        confirmPasswordField.sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.cssSelector("button[type='submit']"))));
        registerButton.click();

        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("login"))));

        WebElement registeredMessage = driver.findElement(By.id("flash"));

        Assert.assertTrue(registeredMessage.getText().contains("Successfully registered, you can log in now."));

        WebElement usernameFieldLogin = driver.findElement(By.id("username"));
        WebElement passwordFIeldLogin = driver.findElement(By.id("password"));
        WebElement logInButton = driver.findElement(By.id("submit-login"));

        usernameFieldLogin.clear();
        usernameFieldLogin.sendKeys(username);
        passwordFIeldLogin.clear();
        passwordFIeldLogin.sendKeys(password);
        logInButton.click();

        wait.until(ExpectedConditions.urlToBe("https://practice.expandtesting.com/secure"));
        WebElement loginMessage = driver.findElement(By.id("flash"));
        WebElement logOutButton = driver.findElement(By.cssSelector(".icon-2x.icon-signout"));

        Assert.assertTrue(loginMessage.getText().contains("You logged into a secure area!"));
        Assert.assertTrue(logOutButton.isDisplayed());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}



