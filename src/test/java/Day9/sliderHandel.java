package Day9;
import Day6.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sliderHandel extends BaseTest {
        public static void main(String[] args) throws InterruptedException {
            WebDriver driver = new ChromeDriver();
            sliderHandel slideElement = new sliderHandel();
            slideElement.setUp("https://jqueryui.com/slider/");

            WebElement frameElement = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
            slideElement.switchtoFrameByFrameElement(frameElement);
            Thread.sleep(3000);
            By slide = new By.ByCssSelector(".ui-slider-handle");
            slideElement.slideElement(slide,300);
 slideElement.tearDown();
        }}



