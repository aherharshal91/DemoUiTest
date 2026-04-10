package pages;

import baseAction.browserAction;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage extends browserAction {

    public loginPage()
    {
        PageFactory.initElements(driver,this);
    }
        @FindBy(xpath = "//input[@placeholder='username']")
        private WebElement usernameBox;

        @FindBy(xpath = "//input[@placeholder='password']")
         private  WebElement passwordBox;
        @FindBy(xpath = "//button[@type='submit']")
         private WebElement loginBtn;
        @FindBy (xpath = "//h5[@class='oxd-text oxd-text--h5 orangehrm-login-title']")
        private  WebElement loginTitle;

    public void doLogin(String username, String Pwd)
    {
        enterUserName(username);
        enterPassword(Pwd);
        clickOnLoginButton();

    }
    public void enterUserName(String username){
setElement(usernameBox,username);

    }
    public void enterPassword(String password)
    {
setElement(passwordBox,password);
    }
    public void clickOnLoginButton()
    {
clickOnElement(loginBtn);
    }
    public String isDisplay()
    {
       return isElementDisplayed(loginTitle);

    }
    public String getPageText()
    {

        return getPageText(loginTitle);
    }
}
