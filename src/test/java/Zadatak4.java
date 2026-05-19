import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak4 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com");

        Thread.sleep(3000);
        WebElement searchBox = driver.findElement(By.id("sb_form_q"));
        searchBox.sendKeys("Wikipedia");
        searchBox.sendKeys(Keys.ENTER);

        Thread.sleep(3000);
        WebElement linkWIki = driver.findElement(By.linkText("Wikipedia - Wikipedia"));
        linkWIki.click();

        ArrayList<String> tabsList = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabsList.get(1));

        WebElement wikiSearch = driver.findElement(By.name("search"));
        Thread.sleep(3000);
        wikiSearch.sendKeys("Nikola Tesla");

        Thread.sleep(3000);
        WebElement wikiSearchButton = driver.findElement(By.xpath("/html/body/div[2]/header/div[2]/div/div/div/div/form/div/button"));
        wikiSearchButton.click();


    }
}
