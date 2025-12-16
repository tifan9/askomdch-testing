package auth;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class LogOutTest extends BaseTest {
    @Test
    public void testLogOut(){
        var logout = homePage.clickAccount();
        String username = "sophie";
        String password = "1234";
        String actualResult = logout.login(username,password);
        String expectedResult = "Hello " +username+ " (not "+username+"? Log out)";
        assertEquals(actualResult, expectedResult,
                "\n Log Out Failed \n");
        boolean isLoggedOut = logout.logout();
        boolean expectedLoggedOut = true;
        System.out.println(isLoggedOut);
        assertEquals(isLoggedOut, expectedLoggedOut,
                "\n User Is Not Logged Out \n");

    }
}
