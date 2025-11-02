package Day16;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BeforeAndAfterTest {
    @BeforeTest
    public void beforeTest()
    {
        System.out.println("before test method");
    }
    @AfterTest
    public void afterTest()
    {
        System.out.println("After test method");
    }
    @Test
    public void Test1()
    {
        System.out.println("This is test case 1");
    }
    @Test
    public void Test2()
    {
        System.out.println("This is test case 2");
    }
    @Test
    public void Test3()
    {
        System.out.println("This is test case 3");
    }
}
