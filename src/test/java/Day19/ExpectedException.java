package Day19;

import org.testng.annotations.Test;

public class ExpectedException {
    @Test(expectedExceptions = ArithmeticException.class)
    public void testMethod()
    {
        int x =10/0;
    }
}
