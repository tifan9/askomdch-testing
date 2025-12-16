package navigation;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class NavigationTest extends BaseTest {

    @Test
    public void testNavigation(){
        var navigationTest = homePage.clickNavigation();
        //AskOmDch
        String actualResult = navigationTest.clickAskOmDch();
        String expectedResult = "AskOmDch – Become a Selenium automation expert!";
        assertEquals(actualResult, expectedResult, "Something went wrong!");

        //Home
        String actualResultHome = navigationTest.clickHome();
        String expectedResultHome = "AskOmDch – Become a Selenium automation expert!";
        assertEquals(actualResultHome, expectedResultHome, "Something went wrong!");
        // Store
        String actualResultStore = navigationTest.clickStore();
        String expectedResultStore = "Products – AskOmDch";
        assertEquals(actualResultStore, expectedResultStore, "Something went wrong!");
        //Men
        String actualResultMen = navigationTest.clickMen();
        String expectedResultMen = "Men – AskOmDch";
        assertEquals(actualResultMen, expectedResultMen, "Something went wrong Alicade!");

        //Women
        String actualResultWomen = navigationTest.clickWomen();
        String expectedResultWomen = "Women – AskOmDch";
        assertEquals(actualResultWomen, expectedResultWomen, "Something went wrong Alicade!");

        //Accessories
        String actualResultAccessories = navigationTest.clickAccessories();
        String expectedResultAccessories = "Accessories – AskOmDch";
        assertEquals(actualResultAccessories, expectedResultAccessories, "Something went wrong Alicade!");

        //Account
        String actualResultAccount = navigationTest.clickAccount();
        String expectedResultAccount = "Account – AskOmDch";
        assertEquals(actualResultAccount, expectedResultAccount, "Something went wrong Alicade!");

        //About
        String actualResultAbout = navigationTest.clickAbout();
        String expectedResultAbout = "About – AskOmDch";
        assertEquals(actualResultAbout, expectedResultAbout, "Something went wrong Alicade!");

        //Contact Us
        String actualResultContact_Us = navigationTest.clickContactUs();
        String expectedResultContact_Us = "Contact Us – AskOmDch";
        assertEquals(actualResultContact_Us, expectedResultContact_Us, "Something went wrong Alicade!");

        //Cart
        String actualResultCart = navigationTest.clickCart();
        String expectedResultCart = "Cart – AskOmDch";
        assertEquals(actualResultCart, expectedResultCart, "Something went wrong Alicade!");

    }
}
