package Day9;

import Day6.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class resize extends BaseTest {
    public static void main(String[] args)  throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        resize resizeElement = new resize();
        resizeElement.setUp("https://jqueryui.com/resizable/");

        WebElement frameElement = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
        resizeElement.switchtoFrameByFrameElement(frameElement);
resizeElement.switchtoFrameByFrameElement(frameElement);
Thread.sleep(3000);
        By resize = By.cssSelector(".ui-resizable-se");
       resizeElement.resizeElement(resize,150,200);

    }
}