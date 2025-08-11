package Test;

import PageObjects.AddJobPage;
import PageObjects.LoginPage;
import org.testng.annotations.Test;

public class Spane4AllLoginTest extends BaseClass{

    @Test
    public void Login(){
        LoginPage lp = new LoginPage(driver);
        try {
            lp.clickVisitButton();
            lp.setEmailAddress("Test@hiteknologysolutions.co.za");
            lp.setPassword("Tester@hitek");
            lp.clickLoginButton();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @Test
    public void AddJob(){
        AddJobPage aj = new AddJobPage(driver);
        try{
            aj.setBtnAccount();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
