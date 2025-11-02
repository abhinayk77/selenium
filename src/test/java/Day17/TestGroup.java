package Day17;

import org.testng.annotations.Test;

import java.sql.SQLOutput;

public class TestGroup {
    @Test(groups = {"setup"})
    public void browserSetup()
    {
        System.out.println("Browser");
    }
    @Test(groups = {"setup"})
    public void DBsetup()
    {
        System.out.println("Data Base");
    }
    @Test(groups = {"setup"})
    public void APISetup()
    {
        System.out.println("Api ");
    }
   @Test(dependsOnMethods ={ "browserSetup","DBsetup","APISetup"})
    public void testcase1()
   {
       System.out.println("Testcase 1");
   }
}
