package store;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FilterTest extends BaseTest {

    @Test
    public void filterByPriceSliderTest(){
        var store = homePage.clickStore();
        int initialCount = store.getProductCount();
        store.filterByPrice("", ""); // Uses default slider position
        int filteredCount = store.getProductCount();
        Assert.assertTrue(filteredCount > 0, "No products found after filtering");
        System.out.println("Initial products: " + initialCount + ", Filtered products: " + filteredCount);
    }

//    @Test
//    public void filterByCategoryTest(){
//        var store = homePage.clickStore();
//        store.browserCategory("Accessories");
//        int productCount = store.getProductCount();
//        Assert.assertTrue(productCount > 0, "No products found in Accessories category");
//        Assert.assertEquals(productCount, 3, "Expected 3 accessories products");
//    }
//
//    @Test
//    public void filterByCategoryMenTest(){
//        var store = homePage.clickStore();
//        store.browserCategory("Men");
//        int productCount = store.getProductCount();
//        Assert.assertTrue(productCount > 0, "No products found in Men category");
//        Assert.assertEquals(productCount, 7, "Expected 7 men products");
//    }
//
//    @Test
//    public void filterAndSortTest(){
//        var store = homePage.clickStore();
//        store.browserCategory("Women");
//        store.sortProduct("price");
//        int productCount = store.getProductCount();
//        Assert.assertTrue(productCount > 0, "No products found in Women category");
//        Assert.assertTrue(store.isProductsSorted(), "Products are not sorted by price");
//    }
}