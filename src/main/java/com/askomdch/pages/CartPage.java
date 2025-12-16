package com.askomdch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver;
    private By checkoutButton = By.cssSelector(".checkout-button");
    public CartPage(WebDriver driver){
        this.driver = driver;
    }
    public CheckoutPage goToCheckout(){
        driver.findElement(checkoutButton).click();
        return new CheckoutPage(driver);
    }
}
