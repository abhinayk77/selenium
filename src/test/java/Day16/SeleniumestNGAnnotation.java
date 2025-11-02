package Day16;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class SeleniumestNGAnnotation {
    WebDriver driver;
    @BeforeTest
    public void setupBrowser()
    {
        System.out.println("Browser Setup code");
        driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @BeforeMethod
    public void navigationURL()
    {
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        System.out.println("Navigation Success");
    }
    @AfterTest
    public void browserClosure()
    {
        driver.quit();
    }
    @AfterMethod
    public void clearSession()
    {
        driver.manage().deleteAllCookies();
    }
    @Test(priority = 1)
    public void login()
    {
        System.out.println("Login code here");
    }
    @Test(priority = 2)
    public void profile()
    {
        System.out.println("Login Profile");
    }

}
