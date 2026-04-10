package TestScript;

import baseAction.browserAction;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.loginPage;

public class loginTest {

   @BeforeMethod
   public void setup()
   {
      browserAction.StartPage();
   }

    @Test
public void verifyLoginTest()
{
 loginPage  login = new loginPage();
   login.doLogin("Admin", "admin123");
}
@Test
public void verifyTitleTest()
{
   loginPage  login = new loginPage();
   Assert.assertTrue(Boolean.parseBoolean(login.isDisplay()));
}
@Test
public void getTitleOfPageTest(){
    loginPage  login = new loginPage();
   String title = login.isGetTitleOfPage();
   Assert.assertEquals(title, "OrangeHRM");
}
@Test
public void getLoginPageTitle()
{
    loginPage  login = new loginPage();
   String actual= login.getPageText();
   String expect = "Login";
   Assert.assertEquals(actual,expect);
}




   @AfterMethod
   public void endUp()
   {
      browserAction.TearDown();
   }
}
