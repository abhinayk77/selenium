package Day8;
import Day6.BaseTest;
import org.openqa.selenium.By;
public class DropDownHandaling extends BaseTest {


        public static void main(String[] args) {
            DropDownHandaling dropDown = new DropDownHandaling();
            dropDown.setUp("https://rahulshettyacademy.com/AutomationPractice/");

            By dropDown1 = By.id("dropdown-class-example");

            dropDown.selectDropdown(dropDown1, 3);
         //  dropDown.selectDropdown(dropDown1,"option");
            dropDown.tearDown();
        }
    }