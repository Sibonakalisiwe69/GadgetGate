package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilities.WaitUtils;

public class ProductPage {
    private final WaitUtils wait;

    private final By WebAutoAdvance = By.xpath("//span[contains(text(),'Web Automation Advance')]");
    private final By productTitle = By.id("inventory-title");
    By DeviceType = By.id("deviceType");
    // private final By Phone = By.xpath("//option[contains(text(),'Phone')]");
    By Brand = By.id("brand");
    // private final By Iphone = By.xpath("//option[contains(text(),'Apple')]");
    By previewImage = By.xpath("//img[@alt='Apple phone']");
    By storage = By.id("storage-128GB");
    By unitPrice = By.id("unit-price-value");
    By colorDropdown = By.id("color");
    // private By Blue=By.xpath("//option[contains(text(),'Blue')]");
    //private final By Blue = By.xpath("//option[@value='blue']");//
    By Quantity = By.id("quantity");
    By Subtotal = By.id("subtotal-value");//
    By addressInput = By.id("address");
    By submitButton = By.id("inventory-next-btn");


    public ProductPage(WebDriver driver) {// constructor to initialize the WebDriver and WaitUtils
        this.wait = new WaitUtils(driver);// Initialize the WaitUtils with the WebDriver
    }

    // Page Actions

    public void openWebAutomationAdvance() { //The method does not return anything it's a void method
        wait.waitForElementClickable(WebAutoAdvance).click();
    }

    public String getPageTitle() { //The method returns a String which is the text of the product title element
        return wait.waitForElementVisible(productTitle).getText();
    }

    public void selectDeviceType(String deviceType) {
        wait.waitForElementClickable(DeviceType).click();// Click on the device type dropdown to open it
        wait.waitForElementClickable(
                By.xpath("//option[normalize-space()='" + deviceType + "']")
        ).click();// Click on the option that matches the provided device type (e.g., "Phone")
    }

    public void selectBrand(String brand) {
        wait.waitForElementClickable(Brand).click();// Click on the brand dropdown to open it
        wait.waitForElementClickable(
                By.xpath("//option[normalize-space()='" + brand + "']")
        ).click();// Click on the option that matches the provided brand (e.g., "Apple")
    }

    public String getPreviewImageAlt() {
        return wait.waitForElementVisible(previewImage).getAttribute("alt");
    }

    public void selectStorage(String s) {
        wait.waitForElementClickable(storage).click();
    }

    public String getUnitPrice() {
        return wait.waitForElementVisible(unitPrice).getText();
    }

    public void selectColor(String color) {
        wait.waitForElementClickable(colorDropdown).click();// Click on the color dropdown to open it
        wait.waitForElementClickable(
                By.xpath("//option[@value='" + color.toLowerCase() + "']")
        ).click();// Click on the option that matches the provided color (e.g., "Blue")
    }

    public void enterQuantity(String quantity) {
        WebElement field = wait.waitForElementClickable(Quantity);
        field.clear();
        field.sendKeys(quantity);
    }

    public String getSubtotal() {
        return wait.waitForElementVisible(Subtotal).getText();
    }

    public void enterAddress(String address) {
        wait.waitForElementClickable(addressInput).sendKeys(address);//
       /* WebElement field = wait.waitForElementClickable(addressInput);
        field.clear();
        field.sendKeys(address);*/
    }

    public String getEnteredAddress() {
        return wait.waitForElementVisible(addressInput).getAttribute("value");
    }

    public void clickSubmit() {
        wait.waitForElementClickable(submitButton).click();
    }
}


    /*public void buyGadget() {
        wait.waitForElementClickable(WebAutoAdvance).click();
        String title = wait.waitForElementVisible(productTitle).getText();
        assert title.equals("Inventory Form");
        wait.waitForElementClickable(DeviceType).click();
        wait.waitForElementClickable(Phone).click();
        wait.waitForElementClickable(Brand).click();
        wait.waitForElementClickable(Iphone).click();
        String devicePreview=wait.waitForElementVisible(previewImage).getAttribute("alt");//
        assert Objects.equals(devicePreview, "Apple phone");
        wait.waitForElementClickable(storage).click();
        String price = wait.waitForElementVisible(unitPrice).getText();
        assert price.equals("R480.00");
        wait.waitForElementClickable(color).click();
        wait.waitForElementClickable(Blue).click();
        String selectedColor = wait.waitForElementVisible(Blue).getAttribute("value");
        assert Objects.equals(selectedColor, "blue"); //
        //wait.waitForElementClickable(Quantity).sendKeys("2");
        WebElement quantityField = wait.waitForElementClickable(Quantity);
        quantityField.clear();      // Clear any existing value
        quantityField.sendKeys("2"); // Send only "2"
        String subtotal = wait.waitForElementVisible(Subtotal).getText();
        assert subtotal.equals("R960.00");
        wait.waitForElementClickable(address).sendKeys("123 Main Street");
        assert wait.waitForElementVisible(address).getAttribute("value").equals("123 Main Street");
        wait.waitForElementClickable(Submit).click();




    }

}


/*Null-safe check using Objects.equals
      if (!Objects.equals(devicePreview, "Apple phone")) {// Check if the device preview is not "Apple phone"
        throw new AssertionError(
                    "Expected device to be 'Apple phone' but found: " + devicePreview // Throw an assertion error if the device preview does not match the expected value
);
        }
      */