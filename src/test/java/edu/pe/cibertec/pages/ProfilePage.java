package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ProfilePage {

    private AppiumDriver driver;

    private By menuButton = By.id("btn_profile_menu");
    private By logoutButton = By.id("btn_logout");
    private By usernameLabel = By.id("txt_username");

    public ProfilePage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void openProfileMenu() {
        driver.findElement(menuButton).click();
    }

    public void clickLogout() {
        driver.findElement(logoutButton).click();
    }

    public boolean isLogoutButtonVisible() {
        return driver.findElement(logoutButton).isDisplayed();
    }

    public String getCurrentUsername() {
        return driver.findElement(usernameLabel).getText();
    }
}
