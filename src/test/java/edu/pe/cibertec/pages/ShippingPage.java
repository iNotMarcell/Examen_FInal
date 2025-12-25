package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ShippingPage {

    private AppiumDriver driver;

    private By addressInput = By.id("input_address");
    private By confirmButton = By.id("btn_confirm");
    private By successMessage = By.id("txt_success");

    public ShippingPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void enterAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void confirmPurchase() {
        driver.findElement(confirmButton).click();
    }

    public boolean isSuccessMessageDisplayed() {
        return driver.findElement(successMessage).isDisplayed();
    }
}
