package pages;

import baseAction.browserAction;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class adminPage extends browserAction {
    public adminPage()
    {
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@class='oxd-input oxd-input--active']")
    WebElement UsernameTxtBox;
//@FindBy(xpath = "//div[@class='oxd-table-filter']//div[@class='oxd-select-text oxd-select-text--active']//div[@class='oxd-select-text--after']")
  @FindBy(xpath = "//div[@class='oxd-select-text-input']")
    WebElement UserRoleDDL;
    @FindBy(xpath="//div[text()='Admin']")
    WebElement AdminOption;

    public void setUsernameTxtBox()
    {
        setElement(UsernameTxtBox,"data");
    }
    public void setUserRoleAsAdmin()
    {
        clickOnElement(UserRoleDDL);
        clickOnElement(AdminOption);
    }
}
