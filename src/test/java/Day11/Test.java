package Day11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;

public class Test {
    public static void main(String[] args) {

    //Normal WebDriver
        WebDriver driver = new ChromeDriver();
        //Implement Generics using EventFiringDecorator on WebDriver + Your Listner
        EventFiringDecorator<WebDriver> decorator=new EventFiringDecorator<>(new MyListne.MyListner());
        WebDriver decorateWebDriver = decorator.decorate(driver);
        decorateWebDriver.get("https://rahulshettyacademy.com/AutomationPractice/");
        //Radio Button Click
        WebElement radio1 = decorateWebDriver.findElement(By.xpath("//input[@value='radio1']"));
        radio1.click();
    }
}
