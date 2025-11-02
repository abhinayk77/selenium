package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathPositionIndexing {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver","C:\\Users\\Abhin\\IdeaProjects\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        try {
            WebElement element = driver.findElement(By.xpath("//fieldset/label[1]"));
            WebElement element1 = driver.findElement(By.xpath("//fieldset/label[2]"));
            WebElement element2 = driver.findElement(By.xpath("//label[last()]"));

            System.out.println("Web Element exists");
        }
        catch (Exception e)
        {
            System.out.println("Web Element does not exists");
        }
        driver.quit();
    }
}
