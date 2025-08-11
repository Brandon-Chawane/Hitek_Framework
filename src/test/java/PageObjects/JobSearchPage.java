package PageObjects;

import Utils.WebActions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class JobSearchPage {
    WebDriver driver;
    WebActions wa = new WebActions(driver);
    public JobSearchPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//input[@id='title']") private WebElement txtSearchForJobTitle;
    @FindBy(xpath="//input[@id='location']") private WebElement txtSearchForJobLocation;
    @FindBy(xpath="//button[normalize-space()='Search Job']") private WebElement searchJobButton;
    @FindBy(xpath="//img[@class='img-responsive']") private WebElement home;

    public void setSearchForJobTitle(String title){
        try{
            wa.enterValue(txtSearchForJobTitle, title);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void setSearchForJobLocation(String location){
        try{
            wa.enterValue(txtSearchForJobLocation, location);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void clickSearchButton(){
        try{
            wa.click(searchJobButton);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean validatingBanner(){
        try{
            return home.isDisplayed();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
