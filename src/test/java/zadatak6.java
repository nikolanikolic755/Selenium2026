import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class zadatak6 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com/");

        WebElement loginButton = driver.findElement(By.linkText("Log in"));
        loginButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        Thread.sleep(5000);
        WebElement  emailField = driver.findElement(By.id("usernameOrEmail"));
        emailField.sendKeys("nikolaspotify755@gmail.com");

        WebElement continueButton = driver.findElement(By.className("login__form-action"));
        continueButton.click();

        WebElement passwordField= driver.findElement(By.id("password"));
        passwordField.sendKeys("NikolaBoot99");

        WebElement loginButton2=driver.findElement(By.className("login__form-action"));
        loginButton2.click();

        Thread.sleep(5000);
        String expectedURL="https://wordpress.com/sites";
        String actualURL=driver.getCurrentUrl();

        WebElement howdy=driver.findElement(By.className("masterbar__item-howdy-howdy"));

        WebElement title=driver.findElement(By.cssSelector(".components-truncate.components-text.dashboard-empty-state__title css-1vsm4gq.e19lxcc00"));
        String expectedmessage="You don’t have any sites yet";



        Assert.assertEquals(actualURL,expectedURL);
        Assert.assertTrue(howdy.isDisplayed());
        Assert.assertEquals(title.getText(),expectedmessage);

    }
}
