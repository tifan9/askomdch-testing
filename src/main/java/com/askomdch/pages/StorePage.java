package com.askomdch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class StorePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    private By dropdownSortBy = By.id("product_cat");
    private By sortingField = By.name("orderby");
    private By priceSlider = By.cssSelector(".price_slider");
    private By filterButton = By.cssSelector("button.button");
    private By productPrices = By.cssSelector(".price .woocommerce-Price-amount");
    private By products = By.cssSelector(".products li.product");

    public StorePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // select sort by from dropdown
    public void selectSortBy(String option) {
        driver.findElement(dropdownSortBy).sendKeys(option);
    }

    // sort products
    public void sortProduct(String sort){
        Select select = new Select(driver.findElement(sortingField));
        select.selectByValue(sort);
    }

    // browse category
    public void browserCategory(String category){
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
                driver.findElement(dropdownSortBy));
        Select select = new Select(driver.findElement(dropdownSortBy));
        select.selectByVisibleText(category);
        wait.until(ExpectedConditions.presenceOfElementLocated(products));
    }

    // filter by price - using price slider
    public void filterByPrice(String minPrice, String maxPrice){
        // Scroll to the filter section
        WebElement slider = wait.until(ExpectedConditions.presenceOfElementLocated(priceSlider));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});", slider);

        // Wait a bit for the slider to be ready
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Find and click the filter button
        List<WebElement> buttons = driver.findElements(filterButton);
        for(WebElement btn : buttons){
            if(btn.getText().equalsIgnoreCase("Filter")){
                ((JavascriptExecutor)driver).executeScript("arguments[0].click();", btn);
                break;
            }
        }

        wait.until(ExpectedConditions.presenceOfElementLocated(products));
    }

    // get product count
    public int getProductCount(){
        List<WebElement> productList = driver.findElements(products);
        return productList.size();
    }

    // verify products are sorted by price (low to high)
    public boolean isProductsSorted(){
        List<WebElement> priceElements = driver.findElements(productPrices);
        double previousPrice = 0;
        for(WebElement priceElement : priceElements){
            String priceText = priceElement.getText().replace("$", "").trim();
            double currentPrice = Double.parseDouble(priceText);
            if(currentPrice < previousPrice){
                return false;
            }
            previousPrice = currentPrice;
        }
        return true;
    }
}