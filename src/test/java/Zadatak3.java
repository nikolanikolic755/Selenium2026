import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak3 {
    public static void main(String[] args) throws InterruptedException {


                //Zadatak 3
                //Otici na neki pretrazivac
                //Zatim ukucati "Wikipedia" u polje za pretragu
                //Odraditi pretragu i otvoriti stranicu
                //Na stranici Wikipedia pretraziti "Nikola Tesla"

                WebDriverManager.chromedriver().setup();
                WebDriver driver = new ChromeDriver();
                driver.manage().window().maximize();
                driver.navigate().to("https://www.bing.com");

                Thread.sleep(2000);

                driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form/div[1]/div/textarea")).sendKeys("Wikipedia");

                driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form/div[1]/div/textarea")).sendKeys(Keys.ENTER);

                Thread.sleep(2000);

                driver.findElement(By.xpath("//*[@id=\"b_results\"]/li[1]/div[1]/div[2]/h2/a")).click();


                ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
                driver.switchTo().window(tabs.get(1));

                Thread.sleep(2000);

                driver.findElement(By.name("search")).sendKeys("Nikola Tesla");

                Thread.sleep(1500);

                driver.findElement(By.name("search")).sendKeys(Keys.ENTER);


            }
        }
