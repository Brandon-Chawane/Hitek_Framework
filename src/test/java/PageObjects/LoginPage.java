package PageObjects;

import Test.BaseClass;
import Utils.WebActions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass {
    WebDriver driver;
    WebActions actions = new WebActions(driver);

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    @FindBy(xpath="//input[@id='email']")  private WebElement email;
    @FindBy(xpath="//input[@id='password']")  private WebElement password;
    @FindBy(xpath="//button[normalize-space()='Login']")  private WebElement login;

    @FindBy(xpath = "//button[normalize-space()='Visit Site']")
    private WebElement btnVisitSite;
    @FindBy(name = "email")
    private WebElement txtEmail;
    @FindBy(id = "password")
    private WebElement txtPassword;
    @FindBy(xpath = "//button[normalize-space()='Login']")
    private WebElement btnLogin;


    public void clickVisitButton() {
        try {
            actions.click(btnVisitSite);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void setEmailAddress(String username) {
        try {
            actions.enterValue(txtEmail, username);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void setPassword(String password) {
        try {
            actions.enterValue(txtPassword, password);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void clickLoginButton() {
        try {
            actions.click(btnLogin);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
