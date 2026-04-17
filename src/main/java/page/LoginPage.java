package page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.WaitUtils;




public class LoginPage {

   WaitUtils wait;// instance of WaitUtils to handle waits for elements on the login page
    By LOGIN = By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]");
    By USERNAME = By.id("login-email");//
    By PASSWORD = By.id("login-password");
    By LOGIN_BTN = By.id("login-submit");
    By WELCOME_HEADER = By.xpath("//h2[contains(text(),'Welcome')]");
    By ARROW = By.xpath("//span[@class='arrow']");
    By LEARNING_MATERIALS = By.xpath("//span[contains(text(),'Learning Materials')]");

    public LoginPage(WebDriver driver) {// constructor to initialize the WaitUtils with the WebDriver
        this.wait = new WaitUtils(driver);//
    }

    public void login(String username, String password) { // method to perform the login action using the provided username and password
        wait.waitForElementClickable(LOGIN).click();
        wait.waitForElementVisible(USERNAME).sendKeys(username);
        wait.waitForElementVisible(PASSWORD).sendKeys(password);
        wait.waitForElementClickable(LOGIN_BTN).click();
        String welcomeText = wait.waitForElementVisible(WELCOME_HEADER).getText();
        assert welcomeText.contains("Welcome");

    }
        public void goToLearningMaterials() {
            wait.waitForElementVisible(ARROW).click();
            wait.waitForElementVisible(LEARNING_MATERIALS).click();

    }
}