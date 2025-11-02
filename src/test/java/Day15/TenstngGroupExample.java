package Day15;

import org.testng.annotations.Test;

public class TenstngGroupExample {
    @Test(groups = {"smoke"})
    public void Login()
    {
        System.out.println("Login Test executed");
    }
    @Test(groups = {"smoke","regression","sanity"})
    public void Logout()
    {
        System.out.println("Logout Test executed");
    }
    @Test(groups = {"sanity"})
    public void Register()
    {
        System.out.println("Register Test executed");
    }
}
