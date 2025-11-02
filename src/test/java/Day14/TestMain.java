package Day14;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class TestMain {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.instagram.com/");
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        LoginPageUsingpom loginPage = new LoginPageUsingpom(driver);

        loginPage.login("Abhinay", "Test@123");

        driver.quit();
    }


}
