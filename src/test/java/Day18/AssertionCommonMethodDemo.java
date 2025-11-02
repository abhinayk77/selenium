package Day18;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionCommonMethodDemo {
    @Test
    public void testAssertEquals()
    {
        String expected ="Abhinay";
        String actual ="Abhinay";
        Assert.assertEquals(actual,expected,"values are not matching");
    }
    @Test
    public void testAssertTrue()
    {
        int a=25;
        int b=20;
        Assert.assertFalse(a>b, "condition is not fullfilled");

    }
    @Test
    public void testAssetNotEquals()
    {
        String expected ="Abhinay";
        String actual ="Abhinay";
        Assert.assertNotEquals(actual,expected,"Data is matching");
    }
}
