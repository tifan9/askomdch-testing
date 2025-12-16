package com.askomdch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    protected WebDriver driver;
    public HomePage(WebDriver driver){
        this.driver = driver;
    }
    // click method ✅
    private void clickElement(String element){
        driver.findElement(By.partialLinkText(element)).click();
    }
    //click on askomdch logo ✅
    public HomeNavigationPage clickNavigation(){
        clickElement("AskOmDch");
        return new HomeNavigationPage(driver);
    }
    //click on store ✅
    public StorePage clickStore(){
        clickElement("Store");
        return new StorePage(driver);
    }
    // click on shop now
    public ShopPage clickShopNow(){
        clickElement("Store");
        return new ShopPage(driver);
    }
    // click on account ✅
    public AccountPage clickAccount(){
        clickElement("Account");
        return new AccountPage(driver);
    }

}
