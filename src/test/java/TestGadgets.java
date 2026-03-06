import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.CartPage;
import page.LoginPage;
import page.ProductPage;
import utilities.WaitUtils;

import java.time.Duration;
import java.time.Instant;


public class TestGadgets extends BaseTest {

    @Test
    public void buyGadget() {
        LoginPage loginPage = new LoginPage(driver);//
        loginPage.login("shazilax@gmail.com", "586424Hh@");
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);
        WaitUtils wait = new WaitUtils(driver);

        productPage.openWebAutomationAdvance();
        Assert.assertEquals(productPage.getPageTitle(), "Inventory Form");
        productPage.selectDeviceType("Phone");
        productPage.selectBrand("Apple");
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
        WebElement orderPreview= driver.findElement(By.id("device-preview-wrapper"));//
        Assert.assertTrue(orderPreview.isDisplayed(), "Order preview is not displayed");
        cartPage.clickShippingOption();//
        Assert.assertEquals(cartPage.getShippingValue(), "R25.00", "Shipping value not added correctly");
        cartPage.getWarrantyValue();
        Assert.assertEquals(cartPage.getWarrantyValue(), "1yr", "Warranty value not added correctly");
        cartPage.enterDiscountCode("SAVE10");
        cartPage.clickApplyDiscount();
        WebElement discountCodeField = driver.findElement(By.id("discount-code"));
        Assert.assertEquals(discountCodeField.getAttribute("value"), "SAVE10", "Discount code not entered correctly");//
        Assert.assertEquals(cartPage.getDiscountValue(), "- R98.50", "Discount value not applied correctly");
        cartPage.clickConfirmPurchase();
        /*String orderSuccessText= wait.waitForElementVisible(By.xpath("//div[@id='purchase-success-toast']//h4[contains(text(),'Order Successful')]")).getText();//
        System.out.println("Order success message: " + orderSuccessText);
        Assert.assertTrue(orderSuccessText.contains("ORDER SUCCESSFUL! 🎉"), "Order success message not displayed correctly");*/
    }

}

