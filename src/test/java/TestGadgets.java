import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.CartPage;
import page.CheckoutPage;
import page.LoginPage;
import page.ProductPage;
import utilities.WaitUtils;

import java.time.Duration;
import java.time.Instant;


public class TestGadgets extends BaseTest {

    @Test
    public void buyGadget() {
        LoginPage loginPage = new LoginPage(driver);// Create an instance of the LoginPage class to interact with the login page
        loginPage.login("shazilax@gmail.com", "586424Hh@");
        ProductPage productPage = new ProductPage(driver);// Create an instance of the ProductPage class to interact with the product page
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        WaitUtils wait = new WaitUtils(driver);


        loginPage.goToLearningMaterials();// Navigate to the learning materials section after logging in
        productPage.openWebAutomationAdvance();// Open the "Web Automation Advance" product page
        Assert.assertEquals(productPage.getPageTitle(), "Inventory Form");// Verify that the page title is "Inventory Form"
        productPage.selectDeviceType("Phone");// Select "Phone" as the device type from the dropdown
        productPage.selectBrand("Apple");// Select "Apple" as the brand from the dropdown
        Assert.assertEquals(productPage.getPreviewImageAlt(), "Apple phone");
        productPage.selectStorage("128GB");

        Assert.assertEquals(productPage.getUnitPrice(), "R480.00");
        productPage.selectColor("Blue");
        productPage.enterQuantity("2");
        Assert.assertEquals(productPage.getSubtotal(), "R960.00");
        productPage.enterAddress("123 Main Street");
        Assert.assertEquals(productPage.getEnteredAddress(), "123 Main Street");
        productPage.clickSubmit();
        cartPage.getOrderPreview();
        WebElement orderPreview = driver.findElement(By.id("device-preview-wrapper"));//
        Assert.assertTrue(orderPreview.isDisplayed(), "Order preview is not displayed");
        cartPage.clickShippingOption();//
        Assert.assertEquals(cartPage.getShippingValue(), "R25.00", "Shipping value not added correctly");
        cartPage.getWarrantyValue();
        Assert.assertEquals(cartPage.getWarrantyValue(), "1yr", "Warranty value not added correctly");
        cartPage.enterDiscountCode("SAVE10");
        cartPage.clickApplyDiscount();//
        WebElement discountCodeField = driver.findElement(By.id("discount-code"));
        Assert.assertEquals(discountCodeField.getAttribute("value"), "SAVE10", "Discount code not entered correctly");//
        Assert.assertEquals(cartPage.getDiscountValue(), "- R98.50", "Discount value not applied correctly");
        cartPage.clickConfirmPurchase();
        String toastText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("purchase-success-toast"))
        ).getText();
        //System.out.println("Toast text: '" + toastText + "'");
        Assert.assertTrue(toastText.contains("ORDER SUCCESSFUL! \uD83C\uDF89"));
        checkoutPage.viewInvoice();
        WebElement invoiceHistoryTitle = wait.waitForElementVisible(By.id("invoice-history-title"));
        Assert.assertTrue(invoiceHistoryTitle.isDisplayed(), "Invoice history title is not displayed");

    }
}
