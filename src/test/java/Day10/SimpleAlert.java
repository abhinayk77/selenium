package Day10;

//import Day6.BaseTest;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//public class SimpleAlert extends BaseTest {
public class SimpleAlert{
    //public static void main(String[] args) throws InterruptedException {
    public static void main(String[] args) throws InterruptedException{
    WebDriver driver = new ChromeDriver();
       // SimpleAlert simpleAlert = new SimpleAlert();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        // Simple Alert
        //driver.findElement(By.id("name")).sendKeys("TestUser");
        driver.findElement(By.id("alertbtn")).click();
        //switch to alert
        Alert obj = driver.switchTo().alert();
        //print the text from Alert
        String alertMessage = obj.getText();
        System.out.println("Message on Alert is : "+ alertMessage);
        Thread.sleep(3000);
        obj.accept();
    }
}
