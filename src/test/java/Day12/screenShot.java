package Day12;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
//import sun.reflect.misc.FieldUtil;
//import org.openqa.selenium.io.FileUtils;

import java.io.File;
import java.io.IOException;

public class screenShot {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        try{
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");
            //capture full page screenshot
            File screenShot =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

            FileUtils.copyFile(screenShot,new File("C:\\Users\\Abhin\\IdeaProjects\\Selenium_STAD\\ScreenShot\\FullPage.png"));
            System.out.println("ScreenShot Capture full page Succesfully");
            //Capture ScreenShot for element
            WebElement confirmButton= driver.findElement(By.id("confirmbtn"));
            File screenshotForElement = confirmButton.getScreenshotAs(OutputType.FILE);

            FileUtils.copyFile(screenshotForElement,new File("C:\\Users\\Abhin\\IdeaProjects\\Selenium_STAD\\ScreenShot\\Element.png"));
            System.out.println("ScreenShot Capture specific element of page Succesfully");

        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }

    }
}
