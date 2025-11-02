package Day8;
import Day6.BaseTest;
import org.openqa.selenium.By;
public class RadioButtonHandel extends BaseTest {
    public static void main(String[] args) throws InterruptedException {

        RadioButtonHandel radioButton = new RadioButtonHandel();
            radioButton.setUp("https://rahulshettyacademy.com/AutomationPractice/");

            By radiobutton1 = By.xpath("//input[@value='radio1']");
            By radiobutton2 = By.xpath("//input[@value='radio2']");
            By radiobutton3 = By.xpath("//input[@value='radio3']");


            radioButton.clickFunction(radiobutton1);
            Thread.sleep(2000);
        System.out.println(radioButton.isElementSelected(radiobutton1));
            radioButton.clickFunction(radiobutton2);
            Thread.sleep(2000);
            radioButton.clickFunction(radiobutton3);
            Thread.sleep(2000);

radioButton.tearDown();
            //radioButton.closeBrowser();


        }
    }

