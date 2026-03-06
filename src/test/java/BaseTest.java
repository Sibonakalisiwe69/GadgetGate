import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utilities.BrowserFactory;

public class BaseTest {
     WebDriver driver;

 @BeforeMethod
    public void setUp() {
        driver = BrowserFactory.startBrowser("chrome", "https://ndosisimplifiedautomation.vercel.app/");
        driver.manage().window().maximize();

    }

    @AfterMethod
    public void tearDown() {
        BrowserFactory.closeBrowser();
    }
}