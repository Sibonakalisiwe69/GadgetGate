package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilities.WaitUtils;

public class CartPage {
    WaitUtils wait;
    By orderPreview = By.id("device-preview-wrapper");
    By shippingOption = By.id("shipping-option-express");//
    By shippingValue = By.id("breakdown-shipping-value");
    By warranty = By.id("warranty-1yr");
    By discountCode = By.id("discount-code");
    By discButon = By.id("apply-discount-btn");
    By discValue = By.id("breakdown-discount-value");
    By confirmPurchaseButton = By.id("purchase-device-btn");


    public CartPage(WebDriver driver) {
        this.wait = new WaitUtils(driver);
    }

    public void getOrderPreview() {//
        wait.waitForElementClickable(orderPreview).click();//
    }

    public void clickShippingOption() {
        wait.waitForElementClickable(shippingOption).click();
    }

    public String getShippingValue() { //
        return wait.waitForElementVisible(shippingValue).getText();
    }

    public String getWarrantyValue() {
        return wait.waitForElementVisible(warranty).getAttribute("value");
    }

    public void enterDiscountCode(String code) {
        wait.waitForElementVisible(discountCode).sendKeys(code);//

    }
    public  void clickApplyDiscount() {
        wait.waitForElementClickable(discButon).click();
    }
    public String getDiscountValue() {
        return wait.waitForElementVisible(discValue).getText();
    }

    public void clickConfirmPurchase() {
        wait.waitForElementClickable(confirmPurchaseButton).click();
    }
    /*public void addToCart() {


       WebElement preview = wait.waitForElementVisible(orderPreview);
        assert preview.isDisplayed();
        //system.out.println("Order preview is displayed");
        wait.waitForElementClickable(shippingOption).click();
        String selectedShipping = wait.waitForElementVisible(shippingOption).getAttribute("value");
        assert Objects.equals(selectedShipping, "express");
        String shippingCost = wait.waitForElementVisible(shippingValue).getText();
        assert shippingCost.equals("R50.00");


        String shippingCost = wait.waitForElementVisible(shippingValue).getText().trim();
        assertEquals("Shipping cost is incorrect", "R50.00", shippingCost);
        
        wait.waitForElementClickable(warranty).click();
        String selectedWarranty = wait.waitForElementVisible(warranty).getAttribute("value");
        assert Objects.equals(selectedWarranty, "1yr");*/


}



