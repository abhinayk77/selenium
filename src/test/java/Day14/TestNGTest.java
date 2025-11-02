package Day14;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGTest {
    @Test
    public void testAddition() {
        int a = 5;
        int b = 3;
        int sum = a + b;

        // Assertion to check expected vs actual
        Assert.assertEquals(sum, 8, "Addition result is incorrect!");
}}
