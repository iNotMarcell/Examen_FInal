package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class CheckoutPage {

    private AppiumDriver driver;

    private By checkoutButton = By.id("btn_checkout");
    private By emptyCartMessage = By.id("txt_empty_cart");

    public CheckoutPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void proceedToCheckout() {
        driver.findElement(checkoutButton).click();
    }

    public boolean isEmptyCartMessageDisplayed() {
        return driver.findElement(emptyCartMessage).isDisplayed();
    }
}
