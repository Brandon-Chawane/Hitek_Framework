package PageObjects;

import Utils.WebActions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddJobPage {
    WebDriver driver;
    WebActions wa = new WebActions(driver);
    public AddJobPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    @FindBy(xpath="//button[@class='menu-button']//i[@class='fa-solid fa-user']")
    private WebElement btnAccount;
    @FindBy(xpath="//a[@href='/add-job']")
    private WebElement btnAddJob;
    @FindBy(xpath="//input[@id='custom-file-input']")
    private WebElement txtFile;
    @FindBy(xpath="//input[@id='company']")
    private WebElement txtCompany;
    @FindBy(xpath="//input[@id='title']")
    @CacheLookup private WebElement txtTitle;
    @FindBy(xpath="//input[@id='datee']")
    private WebElement txtClosingDate;
    @FindBy(xpath="//input[@id='link']")
    private WebElement link;
    @FindBy(xpath="//input[@id='location']")
    private WebElement txtLocation;
    @FindBy(xpath="//textarea[@id='description']")
    private WebElement txtDescription;
    @FindBy(xpath="//textarea[@id='qualifications']")
    private WebElement txtQualifications;
    @FindBy(xpath="//textarea[@id='responsibilities']")
    private WebElement txtResponsibilities;
    @FindBy(id="appInstructions")
    private WebElement txtApplicationInstructions;
    @FindBy(id="salary")
    private WebElement txtSalary;
    @FindBy(id="type")
    private WebElement dropDownselectAnOption;
    @FindBy(id = "Submit")
    private WebElement btnSubmit;

    public void setBtnAccount(){
        try{
            wa.click(btnAccount);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public  void setBtnAddJob(){
        try{
            wa.click(btnAddJob);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void addJObPath(WebElement element, String path){

        try{
            txtFile.sendKeys(path);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
