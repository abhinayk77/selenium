package Day15;

import org.testng.TestNG;

import java.util.Collection;
import java.util.Collections;

public class TestRunner {
    public static void main(String[] args) {
        TestNG obj = new TestNG();
        obj.setTestSuites(Collections.singletonList("testng.xml"));
    }
}
