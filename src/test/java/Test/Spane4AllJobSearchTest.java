package Test;

import PageObjects.JobSearchPage;
import PageObjects.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Spane4AllJobSearchTest extends BaseClass{

    @Test
    public void jobSearchTest(){
        logger.info("Test Started");
        LoginPage lp = new LoginPage(driver);
        JobSearchPage search = new JobSearchPage(driver);
        //boolean validate = search.validatingBanner();
        try{
            lp.clickVisitButton();
            search.setSearchForJobTitle("Accounting");
            search.setSearchForJobLocation("Johannesburg");
            search.clickSearchButton();

        } catch (Exception e) {
            Assert.fail();
            logger.error("Test failed");
            throw new RuntimeException(e);
        }
        logger.info("Test ended");
    }
}
