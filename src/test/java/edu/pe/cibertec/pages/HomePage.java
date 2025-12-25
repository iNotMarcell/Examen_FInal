package edu.pe.cibertec.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;

public class HomePage {

    private AndroidDriver driver;

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
    }

    public boolean isHomeDisplayed() {
        return driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"Home\")"
                )
        ).isDisplayed();
    }

    public boolean isHomePageDisplayed() {
        return isHomeDisplayed();
    }

    public void clickProduct() {
        WebElement firstProduct = driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.TextView\").instance(0)"
                )
        );
        firstProduct.click();
    }



    public void clickCartTab() {
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().descriptionContains(\"Cart\")"
                )
        ).click();
    }
}
