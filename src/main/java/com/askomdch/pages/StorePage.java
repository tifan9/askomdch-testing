package com.askomdch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StorePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    private By dropdownSortBy = By.id("product_cat");
    private By sortingField = By.name("orderby");
    public StorePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    // select sort by from dropdown
    public void selectSortBy(String option) {
        driver.findElement(dropdownSortBy).sendKeys(option);
    }
    // get selected sort by option
    public void sortProduct(String sort){
        Select select = new Select(driver.findElement(sortingField));
        select.selectByValue(sort);
    }
    // browser category
    public void browserCategory(String category){
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});", driver.findElement(dropdownSortBy));
        Select select = new Select(driver.findElement(dropdownSortBy));
        select.selectByContainsVisibleText(category);
    }
}
