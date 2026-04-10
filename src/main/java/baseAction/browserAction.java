package baseAction;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class browserAction {

protected static WebDriver driver;
 static WebDriverWait wait;
    public static void StartPage()
    {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        wait =new WebDriverWait(driver,Duration.ofSeconds(10));

    }
    public static void TearDown(){
        driver.quit();

    }
    public void clickOnElement(WebElement element){
    waitForElement(element).click();
    }
    public void setElement(WebElement element, String text){
        waitForElement(element).sendKeys(text);
    }
    private WebElement waitForElement(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }
    public String isElementDisplayed(WebElement element) {

            return String.valueOf(waitForElement(element).isDisplayed());
        }

        public String isGetTitleOfPage(){
            return driver.getTitle();

        }

        public String getPageText(WebElement element){
            return waitForElement(element).getText();


        }
}
