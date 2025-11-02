package Day5;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverFunction_cmd_withoutgeneric {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
       // driver.get("https://www.instagram.com/");
        // Click function

           WebElement radio1 = driver.findElement(By.xpath("//input[@value='radio1']"));
           radio1.click();

            // Clear

        WebElement textField = driver.findElement(By.id("autocomplete"));
        textField.clear();

        // SendKey
        WebElement textField1 = driver.findElement(By.id("autocomplete"));
        textField1.sendKeys("Abhinay Kumar");
        textField1.clear();

        //IsEnable
       Thread.sleep(3000);
        WebElement radioButton = driver.findElement(By.xpath("//input[@value='radio2']"));
        System.out.println(radioButton.isEnabled());

        //getText : retrive the visible text
        WebElement radioButton2 = driver.findElement(By.xpath("//label[@for='radio1']"));
        String text = radioButton2.getText();
        System.out.println(text);
        //getTagName() // return tag name of element
        WebElement radioButton3 = driver.findElement(By.xpath("//label[@for='radio1']"));
        String textTag = radioButton3.getTagName();
        System.out.println(textTag);

        //getCssValue: return type is string a) Backgroundcolour B)Textcolour c) Font Size d) Text Alligment
        WebElement radioButton4 = driver.findElement(By.xpath("//*[@id='radio-btn-example']/fieldset/legend"));
        System.out.println(radioButton4.getCssValue("background-color"));
        System.out.println(radioButton4.getCssValue("color"));
        System.out.println(radioButton4.getCssValue("font-size"));
        System.out.println(radioButton4.getCssValue("text-align"));


        //getAttribute:
        WebElement radioButton5 = driver.findElement(By.xpath("//input[@value='radio1']"));
        System.out.println(radioButton5.getAttribute("name"));

        // getSize : return type of dimension like getHight(); getWidth();

WebElement linkElement = driver.findElement(By.partialLinkText("Free Access"));
        Dimension Size  = linkElement.getSize();
        System.out.println( Size.getHeight());
        System.out.println(Size.getWidth());

        //getLocation : get location

        WebElement linkElement1 = driver.findElement(By.partialLinkText("Free Access"));
        Point Size1  = linkElement.getLocation();
        System.out.println( Size1.getX());
        System.out.println(Size1.getY());
        driver.quit();
   }
}
