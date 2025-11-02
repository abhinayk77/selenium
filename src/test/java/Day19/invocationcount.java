package Day19;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class invocationcount {
    WebDriver driver;
    @Test(invocationCount = 4)
    public void testMethod()
    {
        driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        System.out.println("Print Title:"+driver.getTitle());
        driver.quit();
    }
}
