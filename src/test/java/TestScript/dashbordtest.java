package TestScript;

import baseAction.browserAction;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.dashboardPage;

public class dashbordtest {
    protected loginTest login;
    protected dashboardPage dpage;
    @BeforeMethod
    public void setup()
    {
        browserAction.StartPage();
    }

    @Test
    public void getDashBordPageTitleTest()
    {
        login =new loginTest();
        login.verifyLoginTest();
      dpage= new dashboardPage();
      String actual= dpage.getDashTitle(); //page url title
      String except ="OrangeHRM";
        Assert.assertEquals(actual,except);
    }

    @Test
    public void getDashPageNameTest()
    {
        login =new loginTest();
        login.verifyLoginTest();
         dpage= new dashboardPage();
        String name=dpage.getDashPageName();
        String Expect = "Dashboard";
        Assert.assertEquals(name,Expect);
    }

    @Test
    public void getUserAccountOptionTest()
    {
        login =new loginTest();
        login.verifyLoginTest();
        dpage= new dashboardPage();
        dpage.openUserMenu();
    }

    @Test
    public void openAboutPage()
    {
        getUserAccountOptionTest();
        dpage.openAboutUsPage();
    }
    @Test
    public void logOutPage()
    {
        getUserAccountOptionTest();
        dpage.logOutPage();
    }
    @Test
    public void closedChevronTest()
    {
        login= new loginTest();
        login.verifyLoginTest();
        dpage=new dashboardPage();
        dpage.closedChevronPage();

    }
    @Test
    public void openChevronTest()
    {
        login= new loginTest();
        login.verifyLoginTest();
        dpage=new dashboardPage();
        dpage.closedChevronPage();
        dpage.openChevronPage();
    }
    @Test
    public void adminPageOpenTest()
    {
        getDashPageNameTest();
        dpage=new dashboardPage();
        String actual= dpage.openAdminPage();
        String expect ="Admin";
        Assert.assertEquals(actual,expect);
    }



    @AfterMethod
    public void endUp()
    {
        browserAction.TearDown();
    }
}
