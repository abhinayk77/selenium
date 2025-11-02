package Day16;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class calculatorTest {
    Calculator calculator;
    @BeforeMethod
    public void setup()
    {
        calculator=new Calculator();
    }
    @AfterMethod
    public void closureLine()
    {
        System.out.println("Test case execution done");
    }
    @Test
    public void testAddition()
    {
        System.out.println("Adding 2 values");
        int result = calculator.add(10,20);
        System.out.println("Result is"+result);
    }
    @Test
    public void testSubstraction()
    {
        System.out.println("Subtracting 2 values");
        int result = calculator.sub(10,20);
        System.out.println("Result is"+result);
    }
    @Test
    public void testDivision()
    {
        System.out.println("Division 2 values");
        int result = calculator.div(10,20);
        System.out.println("Result is"+result);
    }
}
