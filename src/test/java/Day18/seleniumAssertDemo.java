package Day18;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class seleniumAssertDemo
{
    WebDriver driver;
    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
        driver.manage().window().maximize();
    }
    @Test
    public void verifyTitel()
    {
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        String actualTitle = driver.getTitle();
        String expectedTile="Test";
        Assert.assertEquals(actualTitle,expectedTile,"Title page mismatch");

    }
    @AfterClass
    public  void closeBrowser()
    {
        driver.quit();
    }
}
