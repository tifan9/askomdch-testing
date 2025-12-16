package auth;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class RegisterTest extends BaseTest {
    @Test
    public void Register(){
        var registerPage = homePage.clickAccount();
        String username = "sophie";
        String email = "sophie@mail.com";
        String password = "1234";
        String actualResult = registerPage.register(username,email,password);
        String expectedResult = "Hello "+username+" (not "+username+"? Log out)";
        assertEquals(actualResult, expectedResult);
    }
}
