package store;

import base.BaseTest;
import org.testng.annotations.Test;

public class SortTest extends BaseTest {
    @Test
    public void sortPopularityTest(){
        var store = homePage.clickStore();
        String sortBy = "popularity";
        store.sortProduct(sortBy);
    }
}
