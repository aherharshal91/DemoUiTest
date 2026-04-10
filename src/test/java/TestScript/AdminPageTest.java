package TestScript;

import baseAction.browserAction;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.adminPage;

public class AdminPageTest {

    @BeforeMethod
    public void setup()
    {
        browserAction.StartPage();
    }
    @Test
    public void setUsernameTest()
    {
        dashbordtest dTest= new dashbordtest();
        dTest.adminPageOpenTest();
        adminPage aPage= new adminPage();
        aPage.setUsernameTxtBox();

    }

    @Test
    public void setUserRoleTest()
    {
        setUsernameTest();
        adminPage aPage= new adminPage();
        aPage.setUserRoleAsAdmin();
    }




    @AfterMethod
    public void endUp()
    {
        browserAction.TearDown();
    }
}
