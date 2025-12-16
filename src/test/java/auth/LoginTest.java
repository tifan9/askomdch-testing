package auth;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class LoginTest extends BaseTest {
    @Test
    public void Login(){
        var loginPage = homePage.clickAccount();
        String username = "sophie";
        String password = "1234";
        String actualResult = loginPage.login(username, password);
        assertEquals(actualResult, "Hello "+username+" (not "+username+"? Log out)", "Something Went Wrong!!!");
    }
}
