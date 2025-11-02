package Day9;
import Day6.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DragDrop  extends BaseTest {
   // WebDriver driver = new ChromeDriver();

    public static void main(String[] args) {
       WebDriver driver = new ChromeDriver();
        DragDrop dragDrop = new DragDrop();
        dragDrop.setUp("https://jqueryui.com/droppable/");

        WebElement frameElement = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
        dragDrop.switchtoFrameByFrameElement(frameElement);

        By sourceDestination = By.xpath("//div[@id='draggable']");
        By targetDestination = By.xpath("//div[@id='droppable']");
        dragDrop.dragAndDrop(sourceDestination, targetDestination);
        dragDrop.tearDown();

    }
}