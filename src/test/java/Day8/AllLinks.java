package Day8;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class AllLinks {

    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver","C:\\Users\\Abhin\\IdeaProjects\\chromedriver.exe");

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        By allLinks= By.tagName("a");
        List<WebElement> alllinksonpage = driver.findElements(allLinks);

        for (WebElement link : alllinksonpage) {
            String text = link.getText();
            System.out.println("Text: " + text);
        }
        driver.quit();
    }
}