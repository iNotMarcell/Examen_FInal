package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class CatalogPage {

    private AppiumDriver driver;

    private By searchInput = By.id("search_input");
    private By categoryFilter = By.id("category_filter");
    private By productList = By.id("product_list");

    public CatalogPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void searchProduct(String productName) {
        driver.findElement(searchInput).sendKeys(productName);
    }

    public void filterByCategory(String category) {
        driver.findElement(categoryFilter).click();
        driver.findElement(By.xpath("//android.widget.TextView[@text='" + category + "']")).click();
    }

    public boolean isProductListDisplayed() {
        return driver.findElement(productList).isDisplayed();
    }

    public boolean areProductsFromCategory(String category) {
        return driver.findElements(
                By.xpath("//android.widget.TextView[contains(@text,'" + category + "')]")
        ).size() > 0;
    }
}