package Day17;

import net.bytebuddy.build.Plugin;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

//import static Day6.BaseTest.driver;

public class TestNgAnnotationDemo {
    @BeforeClass(alwaysRun = true)
    public void setup() {
        System.out.println("Browser Setup Code");
    }

    @Test(description = "Login Test", priority = 1, timeOut = 2000,groups = {"smoke"})
    public void loginTest() throws InterruptedException {
        {
            System.out.println("Login Test Code");
 //Thread.sleep(5000);
        }}

        @Test(description = "Setup Test Verification",priority = 2,dependsOnMethods = {"loginTest"} ,alwaysRun = true,groups = {"regression","smoke"})
        public void dataDriven ()
        {
            System.out.println("DataDriven Test case");
        }
        @Test(description = "Verification of skipped Testcase",enabled = false,groups = {"Skipped"})
    public void skipped()
        {
            System.out.println("This testcase will not run");
        }
    @DataProvider(name = "LoginData")
    public Object[][] returnData() {
        return new Object[][]
                {
                        {"Abhi", "pass123"},
                        {"Ashish", "abc"}

                };
    }
    @Test(description = "use External Data",enabled = false,dataProvider = "LoginData")
    public void externalDataTest(String user,String pass)
    {
        System.out.println("Username"+user);
        System.out.println("Password"+pass);
    }
    
}
