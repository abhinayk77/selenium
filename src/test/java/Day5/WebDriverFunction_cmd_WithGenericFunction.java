package Day5;


import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;

public class WebDriverFunction_cmd_WithGenericFunction extends BaseTest {
    public static void main(String[] args) throws InterruptedException {

        WebDriverFunction_cmd_WithGenericFunction obj = new WebDriverFunction_cmd_WithGenericFunction();

        By radioButton1 = By.xpath("//input[@value='radio1']");
        By suggestionExample = By.id("autocomplete");
        //Opening Browser
        obj.setUp("https://rahulshettyacademy.com/AutomationPractice/");

     //  Click radio
        obj.clickFunction(radioButton1);

        // entering text on Element
        obj.enteringTextElement(suggestionExample,"Abhinay Kumar is student");
        Thread.sleep(5000);
        //isEnabled
        boolean isEnabled = obj.isElementEnabled(By.id("checkBoxOption1"));
        System.out.println("isDisplayed: "+isEnabled);

        //getText
        String getText = obj.getTextOnElement(By.tagName("legend"));
        System.out.println(getText);

        //getTagname
        String getTagname = obj.getTagnameOfElement(By.id("checkBoxOption1"));
        System.out.println(getTagname);

        //getCssvalue
        String getCssvalue = obj.getCSSValue(By.id("checkBoxOption1"),"background-color");
        System.out.println(getCssvalue);

        //getAttribute
        String getAttribute = obj.getAtrribute(By.id("autocomplete"),"class");
        System.out.println(getAttribute);

        //getSize
        Dimension getSize = obj.getSizeElement(By.id("autocomplete"));
        System.out.println(getSize);

        //getLocation
        Point location = obj.getLocationElement(By.id("autocomplete"));
        System.out.println(location);

        //closing browser
        obj.tearDown();
    }
}
