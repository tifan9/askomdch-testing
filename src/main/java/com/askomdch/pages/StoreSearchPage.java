package com.askomdch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class StoreSearchPage {
    protected WebDriver driver;
    private By search = By.id("woocommerce-product-search-field-0");
    private By searchButton = By.cssSelector("button[type='submit']");
    public StoreSearchPage(WebDriver driver){
        this.driver = driver;
    }
    public void search(String productName){
        driver.findElement(search).sendKeys(productName);
        driver.findElement(searchButton).click();
    }
}
