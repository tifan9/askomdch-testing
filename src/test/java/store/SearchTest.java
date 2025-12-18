package store;

import base.BaseTest;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {
    @Test
    public void TestSearch(){
        String searchText = "Jeans";
        homePage.searchProduct().search(searchText);

    }
}
