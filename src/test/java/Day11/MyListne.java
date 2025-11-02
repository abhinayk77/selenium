package Day11;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;

public  class MyListne {
    public static class MyListner implements WebDriverListener
    {
        public void beforeClick(WebElement element){
            System.out.println("Before Clicking on:"+element);
        }
        public void afterClick(WebElement element){
            System.out.println("After Clicking on:"+element);
        }
        public void beforeGet(WebDriver driver,String url){
            System.out.println("Before URL on:"+url);
        }
        public void afterGet(WebDriver driver,String url){
            System.out.println("Before URL Hit:"+url);
        }
    }
}
