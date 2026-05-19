import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class DomaciCetvrtak {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");

        Thread.sleep(1000);
        WebElement usernameField = driver.findElement(By.id("user-name"));
        usernameField.sendKeys("standard_user");

        Thread.sleep(1000);
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("secret_sauce");

        Thread.sleep(1000);
        WebElement logInButton = driver.findElement(By.id("login-button"));
        logInButton.click();

        Thread.sleep(3000);
        WebElement menu = driver.findElement(By.id("react-burger-menu-btn"));
        menu.click();

        String expectedURL = "https://www.saucedemo.com/inventory.html";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL);

        WebElement title = driver.findElement(By.className("app_logo"));
        Assert.assertEquals(title.getText(), "Swag Labs");

        Thread.sleep(2000);

        WebElement logoutButton = driver.findElement(By.id("logout_sidebar_link"));
        Assert.assertTrue(logoutButton.isDisplayed());

        logoutButton.click();

        Thread.sleep(2000);
        usernameField = driver.findElement(By.id("user-name"));
        usernameField.sendKeys("standard_user");

        Thread.sleep(1000);
        passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("wrong_password");

        Thread.sleep(1000);
        logInButton = driver.findElement(By.id("login-button"));
        logInButton.click();

        Thread.sleep(2000);
        String expectedURL2 = "https://www.saucedemo.com/";
        String actualURL2 = driver.getCurrentUrl();
        Assert.assertEquals(actualURL2, expectedURL2);

        WebElement errorMessage = driver.findElement(By.cssSelector(".error-message-container.error"));
        Assert.assertEquals(errorMessage.getText(), "Epic sadface: Username and password do not match any user in this service");


    }
}
