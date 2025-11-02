package Day17;

import org.testng.annotations.DataProvider;

public class ExtraLogiData {
    @DataProvider(name = "LoginData")
    public Object[][] returnData() {
        return new Object[][]
                {
                        {"Abhi", "pass123"},
                        {"Ashish", "abc"}

                };
    }

}