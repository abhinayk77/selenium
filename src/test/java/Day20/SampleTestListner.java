package Day20;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//Use @listener annotation to attach the listener
@Listeners(TestListener.class)
public class SampleTestListner {
    @Test
    public void testPass()
    {
        System.out.println("Executing testPass()");
        Assert.assertTrue(true);
    }
    @Test
    public void testFail()
    {
        System.out.println("Executing testFail()");
        Assert.assertTrue(false);
    }
}
