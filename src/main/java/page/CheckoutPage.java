package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utilities.WaitUtils;

public class CheckoutPage {
     WaitUtils wait;
     By viewInvoiceButton = By.id("view-history-btn");
     By viewInvoiceConfirm = By.xpath("//button[starts-with(@data-testid, 'view-invoice-')]");
     //By invoiceOrderDetails = By.xpath("//div[contains(@class,'thank-you')]");
     By invoiceOrderDetails = By.cssSelector("div.thank-you");



    public CheckoutPage(WebDriver driver) {
        this.wait = new WaitUtils(driver);
    }


    public void viewInvoice() {
        wait.waitForElementClickable(viewInvoiceButton).click();
    }

    public void viewInvoiceConfirm() {

        wait.waitForElementClickable(viewInvoiceConfirm).click();
    }


    }


