
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class FirstProgram {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver","C:\\Users\\Abhin\\IdeaProjects\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        //open
        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("page title: "+ title);
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current Url: "+currentUrl);
        driver.quit();

        }
    }

