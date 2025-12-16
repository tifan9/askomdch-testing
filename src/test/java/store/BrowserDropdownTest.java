package store;

import base.BaseTest;
import org.testng.annotations.Test;

public class BrowserDropdownTest extends BaseTest {
    @Test
    public void MenCategoryTest(){
        var store = homePage.clickStore();
        String value = "Men’s Jeans  (4)";
        store.browserCategory(value);
    }
}
