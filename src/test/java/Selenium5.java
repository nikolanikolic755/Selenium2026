import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.ArrayList;

public class Selenium5 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com/");

        Thread.sleep(3000);

        WebElement searchBox = driver.findElement(By.id("sb_form_q"));
        searchBox.sendKeys("Wikipedia");

        WebElement searchButton = driver.findElement(By.id("search_icon"));
        searchButton.click();

        WebElement wikipediaLink = driver.findElement(By.linkText("Wikipedia"));
        wikipediaLink.click();

        ArrayList<String> tabList = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabList.get(1));

        WebElement wikipediaSearchBox = driver.findElement(By.id("searchInput"));
        wikipediaSearchBox.sendKeys("Nikola Tesla");

        WebElement searchButton1 = driver.findElement(By.cssSelector("button[type='submit']"));
        searchButton1.click();

        //--------------------------------

        Thread.sleep(1000);

        String expectedURL = "https://en.wikipedia.org/wiki/Nikola_Tesla";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL);

        WebElement pageTitle = driver.findElement(By.id("firstHeading"));
        Assert.assertEquals(pageTitle.getText(), "Nikola Tesla");

        WebElement pageImage = driver.findElement(By.className("infobox-image"));
        Assert.assertTrue(pageImage.isDisplayed());

        //-------------------------------

        String expectedAltText = "Head-and-shoulder photograph of a slender man with dark hair and moustache, dark suit and white-collar shirt";
        String actualAltText = pageImage.findElement(By.tagName("img")).getAttribute("alt");
        Assert.assertEquals(actualAltText, expectedAltText);
    }
}