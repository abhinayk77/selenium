package Day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.Set;

public class DemoWindow extends BaseTest {
    public static void main(String[] args) {
        DemoWindow obj = new DemoWindow();
     //   WebDriver driver = new ChromeDriver();

        //Opening Browser
        obj.setUp("https://rahulshettyacademy.com/AutomationPractice/");
        // Here we have find opening window link
        By windowElement = By.id("openwindow");
        //By windowElement = By.id("opentab"); // it use for just open tab on click
        By courses = By.linkText("Courses");
        By radioButton = By.xpath("//input[@value='radio1']");
//  clicking on window opening link
        obj.clickFunction(windowElement);
       // obj.switchToNewWindowByTitle("QA Click Academy| corporate  Training from professionals | Udemy");

        //storing of current window

        String parentWindow = driver.getWindowHandle();
         //storing of all window
        Set<String> allWindows = driver.getWindowHandles();

        obj.switchToNewWindowByIndex(1); //
        //switch to new window comment because we use genearic function by index to switch start
//        for ( String handel : allWindows)
//        {
//            if(!(handel.equals(parentWindow)))
//            {
//                driver.switchTo().window(handel);
//            }
//        }
// end
        //perform action on new window
        obj.clickFunction(courses);
        System.out.println(driver.getTitle());
        driver.close(); //close the current window or tab but quit () closes all windows open
     //   driver.switchTo().window(parentWindow);  //comment because use below code to back parent//Switching back to parent window
        obj.switchToNewWindowByIndex(0);
        //perform action on parent window
        obj.clickFunction(radioButton);
        // iframe
        By browserText = By.xpath("/h1[contains(.,'Browse products')]");
        WebElement iframe = driver.findElement(By.xpath("//iframe[@id='courses-iframe']"));
        //switching to web element
      //  obj.switchtoFrameByFrameElement(iframe);
       driver.switchTo().frame(iframe);

        obj.clickFunction(courses);
        obj.switchToMain();
       // driver.switchTo().defaultContent();
        obj.switchtoFrameByFrameElement(iframe);
        System.out.println(obj.getTextOnElement(browserText));


    }
}
