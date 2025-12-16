package com.askomdch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ShopPage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    private By addToCart = By.cssSelector("a[class='button product_type_simple add_to_cart_button ajax_add_to_cart']");
    private By cartLink = By.cssSelector("a[class='cart-container']");
    public ShopPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
public CartPage numberOfItemsToCart(int... indexes){
        for(int i : indexes){
            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(addToCart, i));
            driver.findElements(addToCart).get(i).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("a.added_to_cart")));
        }
        wait.until(ExpectedConditions.elementToBeClickable(cartLink));
    WebElement cart = driver.findElement(cartLink);
        cart.click();
        return new CartPage(driver);
}
}
