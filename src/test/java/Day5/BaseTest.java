package Day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {
    WebDriver driver;

    //Launch Browser
    public void setUp(String URL) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Abhin\\IdeaProjects\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.get(URL);
    }

    //Closing the Browser
    public void tearDown() {
        driver.quit();
    }

    // 1)Click Function
    public void clickFunction(By locator) {
        driver.findElement(locator).click();
    }

    // 2 Clear Function
    public void clearElement(By locator) {
        driver.findElement(locator).clear();
    }

    //SendKey Function
    public void enteringTextElement(By locator, String text) {
        driver.findElement(locator).sendKeys(text);
    }

    // Is Enabled
    public boolean isElementEnabled(By locator) {
        return driver.findElement(locator).isEnabled();
    }

    //submit
    public void sub(By locator) {
        driver.findElement(locator).submit();
    }

    //getText
    public String getTextOnElement(By locator) {
        return driver.findElement(locator).getText();
    }

    //TagName
    public String getTagnameOfElement(By locator) {
        return driver.findElement(locator).getTagName();
    }

    //CSS value
    public String getCSSValue(By locator, String cssProperty) {
        return driver.findElement(locator).getCssValue(cssProperty);
    }

    //get attribute
    public String getAtrribute(By locator, String attributeName) {
        return driver.findElement(locator).getAttribute(attributeName);
    }

    //get size
    public org.openqa.selenium.Dimension getSizeElement(By locator) {
        return driver.findElement(locator).getSize();
    }

    //get location
    public org.openqa.selenium.Point getLocationElement(By locator) {
        return driver.findElement(locator).getLocation();
    }
}
