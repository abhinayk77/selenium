package Day18;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionTest {
    @Test
    public void softAssertion(){
    SoftAssert softAssert = new SoftAssert();
    // Fail - but test continues
        softAssert.assertEquals("Hello", "Hi", "Soft Assertion 1 failed!");

    // Pass
        softAssert.assertTrue(10 > 5, "Soft Assertion 2 passed!");

    // Fail - but still continues
        softAssert.assertFalse(20 < 10, "Soft Assertion 3 failed!");

        System.out.println("Test execution continued even after failures...");

    // Report all collected results
        softAssert.assertAll();

        System.out.println("This will not execute if assertAll() has failures.");
}
}
