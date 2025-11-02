package Day18;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
public class softAssertion {

    WebDriver driver;
   @BeforeClass
   public void setup() {
       driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
       driver.manage().window().maximize();
    }
    @Parameters({"Title"})
    @Test
    public void verifyTitel(String title)
    {

        SoftAssert softAssert = new SoftAssert();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
       //String expectedTile="Test";
       String actualTitle = driver.getTitle();//Practice Page

        softAssert.assertEquals(actualTitle,title,"Title page mismatch");
        System.out.println("i am print 1st");

        String actualData= driver.findElement(By.xpath("//h1[contains(text(),'Practice Page')]")).getText();
        String expectedData="Practice Page";
       // String expectedUrl="https://www.instagram.com/";
       // String actualUrl= driver.getCurrentUrl();
        softAssert.assertEquals(actualData,expectedData,"Data of page not match");

        System.out.println("verified");
        softAssert.assertAll();
    }
    @AfterClass
    public  void closeBrowser()
    {
        driver.quit();
    }
}
