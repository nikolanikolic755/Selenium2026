import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class DomaciPetak {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();

        driver.navigate().to("https://www.amazon.com/Selenium-Framework-Design-Data-Driven-Testing/dp/1788473574/ref=sr_1_2?dchild=1&keywords=selenium+test&qid=1631829742&sr=8-2");

        WebElement addToCart = driver.findElement(By.id("add-to-cart-button"));
        addToCart.click();

        WebElement addedToCart = driver.findElement(By.cssSelector("h1[tabindex='-1']"));
        String expectedText = "Added to cart";

        WebElement cartLogo = driver.findElement(By.id("nav-cart-count"));
        String expextedCart = "1";

        Assert.assertEquals(addedToCart.getText(), expectedText);
        Assert.assertEquals(cartLogo.getText(), expextedCart);


        WebElement goToCart = driver.findElement(By.linkText("Go to Cart"));
        goToCart.click();

        WebElement book = driver.findElement(By.className("a-truncate-cut"));
        String bookExpected = "Selenium Framework Design in Data-Driven Testing: Build data-driven test frameworks using Selenium WebDriver, AppiumDriver, Java, and TestNG";

        Assert.assertEquals(book.getText(), bookExpected);

        WebElement cartLogoInCart = driver.findElement(By.id("nav-cart-count-container"));
        String expextedCart2 = "1";

        Assert.assertEquals(cartLogoInCart.getText(), expextedCart2);

        driver.manage().deleteAllCookies();
        driver.navigate().refresh();

        WebElement emptyCartMessage = driver.findElement(By.cssSelector(".a-size-large.a-spacing-top-base.sc-your-amazon-cart-is-empty"));
        String expectedEmptyCartMessage = "Your Amazon Cart is empty";

        Assert.assertEquals(emptyCartMessage.getText(), expectedEmptyCartMessage);


    }
}
