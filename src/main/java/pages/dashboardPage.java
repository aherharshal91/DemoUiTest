package pages;

import baseAction.browserAction;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class dashboardPage extends browserAction {
    public dashboardPage(){

        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//h6[text()='Dashboard']")
    WebElement DashBoardTitle;
    @FindBy(xpath ="//span[@class='oxd-userdropdown-tab']")
    WebElement UserAccount;
    @FindBy(xpath = "//a[text()='About']")
    WebElement AboutUs;
    @FindBy (xpath = "//a[text()='Logout']")
    WebElement LogoutBtn;
    @FindBy (xpath = "//i[@class='oxd-icon bi-chevron-left']")
    WebElement OpenChevronToClosed;
    @FindBy(xpath = "//i[@class='oxd-icon bi-chevron-right']")
    WebElement ClosedChevronToOpen;
    @FindBy(xpath = "//span[text()='Admin']")
    WebElement AdminBtn;
    @FindBy (xpath = "//span[text()='Admin' or text()='User Management']")
    WebElement AdminLabel;


    public String getDashTitle()
    {
       return isGetTitleOfPage();
    }
    public String getDashPageName()
    {
        return getPageText(DashBoardTitle);
    }
    public void openUserMenu()
    {
        clickOnElement(UserAccount);
    }
    public void openAboutUsPage()
    {
        clickOnElement(AboutUs);
    }
    public void logOutPage()
    {
        clickOnElement(LogoutBtn);
    }
    public void closedChevronPage()
    {
        clickOnElement(OpenChevronToClosed);
    }
    public void openChevronPage()
    {
        clickOnElement(ClosedChevronToOpen);
    }
    public String openAdminPage()
    {
        //clickOnElement(ClosedChevron);
        clickOnElement(AdminBtn);

        return getPageText(AdminLabel);
    }
}


