package Day6;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.List;

public class BaseTest {
    //  WebDriver driver;
   static WebDriver driver;
    //WebDriver driver1 = new ChromeDriver();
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

    //IsSelected
    public boolean isElementSelected(By locator) {
        return driver.findElement(locator).isSelected();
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

    //
    public void switchToNewWindowByTitle(String expectedTitle) {
        for (String handel : driver.getWindowHandles()) {
            if (driver.getTitle().equals(expectedTitle)) {
                driver.switchTo().window(handel);
            }
        }
    }

    public void switchToNewWindowByIndex(int index) {
        List<String> handels = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(handels.get(index));
    }

    public void selectDropdown(By locator, int index) {
        Select dropdown = new Select(driver.findElement(locator));
        dropdown.selectByIndex(index);
    }

    public void switchtoFrameByFrameName(String frameName) {
        driver.switchTo().frame(frameName);
    }

    public void switchtoFrameByFrameElement(WebElement frameElement) {
        driver.switchTo().frame(frameElement);
    }

    public void switchToMain() {
        driver.switchTo().defaultContent();

    }

    public void dragAndDrop(By sourcelocator, By targetLocator) {
        WebElement source = driver.findElement(sourcelocator);
        WebElement target = driver.findElement(targetLocator);
        Actions actions = new Actions(driver);
        {
            actions.dragAndDrop(source, target).perform();
        }
    }
    public void resizeElement(By handleLocator, int xoffset, int yoffset)

    {
WebElement resizeHandel = driver.findElement(handleLocator);
Actions actions = new Actions(driver);
actions.clickAndHold(resizeHandel)
        .moveByOffset(xoffset,0)
        .release()
        .perform();
    }
    public void slideElement(By handlLocator,int xoffset)
    {
        WebElement slidereHandel = driver.findElement(handlLocator);
        Actions actions = new Actions(driver);
        actions.clickAndHold(slidereHandel)
                .moveByOffset(xoffset,0)
                .release().perform();
    }
    public static String handleAlert(String action, String promptInput){
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        //for prompt alerts ,send input if provided
        if (promptInput!=null && !promptInput.isEmpty()){
            alert.sendKeys(promptInput); //only work on prompt

        }
        //Accept or Dismiss the alert
        if("accept".equalsIgnoreCase(action)){
            alert.accept();
        } else if ("dismiss".equalsIgnoreCase(action)) {
            alert.dismiss();

        }
        else {
            throw new IllegalArgumentException("Action must be 'accept' or 'dismiss'");
        }
        return alertText;
    }
}

