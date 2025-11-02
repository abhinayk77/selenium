package Day8;

import Day6.BaseTest;
import org.openqa.selenium.By;

public class checkBoxHandaling extends BaseTest {

        public static void main(String[] args) throws InterruptedException {
            checkBoxHandaling checkBox = new checkBoxHandaling();
            checkBox.setUp("https://rahulshettyacademy.com/AutomationPractice/");

            By checkBox1 = By.xpath("//input[contains(@value,'option1')]");
            By checkBox2 = By.xpath("//input[contains(@value,'option2')]");
            By checkBox3 = By.xpath("//input[contains(@value,'option3')]");

            checkBox.clickFunction(checkBox1);
            System.out.println(checkBox.isElementSelected(checkBox1));
            Thread.sleep(2000);

            checkBox.clickFunction(checkBox2);
            System.out.println(checkBox.isElementSelected(checkBox2));
            Thread.sleep(2000);

            System.out.println(checkBox.isElementSelected(checkBox3));
            Thread.sleep(2000);

            checkBox.tearDown();

        }
    }

